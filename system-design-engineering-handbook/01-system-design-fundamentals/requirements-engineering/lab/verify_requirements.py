"""Check traceability and run one explicit request-SLO calculation on fixtures."""
from __future__ import annotations

import argparse
import json
import re
import sys
from pathlib import Path

REQUIREMENT_ID = re.compile(r"[FQCA]-[0-9]{2}")
CASE_ID = re.compile(r"T-[0-9]{2}")
KNOWN_KINDS = {"F": "functional", "Q": "quality", "C": "constraint", "A": "assumption"}


def _rows(document: dict, field: str) -> list:
    value = document.get(field)
    if type(value) is not list:
        raise ValueError(f"{field} must be a list")
    return value


def _id(record: object, pattern: re.Pattern) -> str:
    if type(record) is not dict or type(record.get("id")) is not str or not pattern.fullmatch(record["id"]):
        raise ValueError("record has invalid identity")
    return record["id"]


def _nonempty_fields(record: dict, key: str, fields: tuple[str, ...]) -> None:
    for field in fields:
        if type(record.get(field)) is not str or not record[field].strip():
            raise ValueError(f"{key}: missing {field}")


def _measure(rule: object, key: str) -> None:
    if type(rule) is not dict:
        raise ValueError(f"{key}: measure must be an object")
    _nonempty_fields(rule, key, ("eligible_population",))
    for field in ("window_days", "good_ms", "target_per_thousand"):
        if type(rule.get(field)) is not int or rule[field] <= 0:
            raise ValueError(f"{key}: invalid {field}")
    if rule["target_per_thousand"] > 1_000:
        raise ValueError(f"{key}: target exceeds 1000 per thousand")


def verify_trace(document: object) -> dict[str, tuple[str, ...]]:
    if type(document) is not dict:
        raise ValueError("requirements document must be an object")
    requirements = {}
    for rule in _rows(document, "requirements"):
        key = _id(rule, REQUIREMENT_ID)
        if key in requirements:
            raise ValueError(f"duplicate requirement {key}")
        if rule.get("kind") != KNOWN_KINDS[key[0]] or rule.get("priority") not in ("must", "should", "could"):
            raise ValueError(f"{key}: invalid kind or priority")
        _nonempty_fields(rule, key, ("owner", "statement"))
        if "measure" in rule:
            if rule["kind"] != "quality":
                raise ValueError(f"{key}: measure is only allowed for quality requirements")
            _measure(rule["measure"], key)
        requirements[key] = rule
    if not requirements:
        raise ValueError("at least one requirement is required")
    cases = set()
    trace = {key: [] for key in requirements}
    for case in _rows(document, "cases"):
        case_id = _id(case, CASE_ID)
        if case_id in cases:
            raise ValueError(f"duplicate case {case_id}")
        cases.add(case_id)
        _nonempty_fields(case, case_id, ("given", "when", "then"))
        covered = _rows(case, "covers")
        if not covered or any(type(key) is not str or key not in trace for key in covered):
            raise ValueError(f"{case_id}: invalid linked requirement")
        if len(set(covered)) != len(covered):
            raise ValueError(f"{case_id}: duplicate trace link")
        for key in covered:
            trace[key].append(case_id)
    for key, rule in requirements.items():
        if rule["priority"] == "must" and not trace[key]:
            raise ValueError(f"{key}: missing acceptance case")
    return {key: tuple(sorted(cases)) for key, cases in sorted(trace.items())}


def score_window(rule: dict, attempts: list[tuple[bool, str, int | None]]) -> dict:
    """Score an already selected window; upstream code owns its dates and eligibility."""
    _measure(rule, "SLO")
    good = eligible = 0
    for include, outcome, duration in attempts:
        if (type(include) is not bool or outcome not in ("success", "timeout", "failure")
                or (duration is not None and (type(duration) is not int or duration < 0))
                or (outcome == "success" and duration is None)):
            raise ValueError("invalid attempt observation")
        if include:
            eligible += 1
            if outcome == "success" and duration <= rule["good_ms"]:
                good += 1
    passes = None if eligible == 0 else 1_000 * good >= rule["target_per_thousand"] * eligible
    return {"eligible": eligible, "good": good, "bad": eligible - good, "passes": passes}


def demo_attempts() -> list[tuple[bool, str, int | None]]:
    return [(True, "success", 250)] * 999 + [(True, "timeout", None), (False, "failure", 1)]


def main(argv=None) -> int:
    parser = argparse.ArgumentParser(description=__doc__)
    parser.add_argument("document", type=Path)
    parser.add_argument("--demo-slo", action="store_true")
    args = parser.parse_args(argv)
    try:
        document = json.loads(args.document.read_text(encoding="utf-8"))
        result = {"trace": verify_trace(document)}
        if args.demo_slo:
            rule = next(rule["measure"] for rule in document["requirements"] if rule["id"] == "Q-01")
            result["fixture_slo"] = score_window(rule, demo_attempts())
    except (OSError, ValueError, KeyError, StopIteration) as failure:
        print(f"Requirements check failed: {failure}", file=sys.stderr)
        return 1
    print(json.dumps(result, indent=2))
    return 0


if __name__ == "__main__":
    raise SystemExit(main())

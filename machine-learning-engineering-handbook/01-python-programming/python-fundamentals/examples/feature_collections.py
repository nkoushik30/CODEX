"""Validated immutable feature rows and deterministic collection transforms."""
from __future__ import annotations

import json
import re
from collections.abc import Iterable
from copy import deepcopy
from dataclasses import asdict, dataclass

ID = re.compile(r"[A-Z][A-Z0-9_-]{0,23}")
LABEL = re.compile(r"[a-z][a-z0-9_-]{0,31}")


@dataclass(frozen=True)
class Row:
    sample_id: str
    label: str
    features: tuple[float, ...]


def freeze_row(raw: object, /) -> Row:
    if type(raw) is not dict or raw.keys() != {"id", "label", "features"}:
        raise ValueError("invalid row fields")
    sample_id, label, source = raw["id"], raw["label"], raw["features"]
    if type(sample_id) is not str or ID.fullmatch(sample_id) is None:
        raise ValueError("invalid sample id")
    if type(label) is not str or LABEL.fullmatch(label) is None:
        raise ValueError("invalid label")
    if type(source) not in (list, tuple) or not 1 <= len(source) <= 64:
        raise ValueError("invalid feature length")
    if any(type(x) not in (int, float) or not -1_000_000 <= x <= 1_000_000 for x in source):
        raise ValueError("invalid feature value")
    return Row(sample_id, label, tuple(float(x) for x in source))


def deduplicate(raw_rows: Iterable[object], /) -> tuple[Row, ...]:
    by_id: dict[str, Row] = {}
    for raw in raw_rows:
        row = freeze_row(raw)
        if by_id.setdefault(row.sample_id, row) != row:
            raise ValueError("conflicting sample id")
    return tuple(by_id.values())


def vocabulary(rows: Iterable[Row], /) -> dict[str, int]:
    return {label: column for column, label in enumerate(sorted({row.label for row in rows}))}


def label_counts(rows: Iterable[Row], /) -> dict[str, int]:
    counts: dict[str, int] = {}
    for row in rows:
        counts[row.label] = counts.get(row.label, 0) + 1
    return {label: counts[label] for label in sorted(counts)}


def project(row: Row, selection: slice, /) -> Row:
    selected = row.features[selection]
    if not selected:
        raise ValueError("projection selects no features")
    return Row(row.sample_id, row.label, selected)


def named_features(names: Iterable[str], features: Iterable[float], /) -> dict[str, float]:
    pairs: dict[str, float] = {}
    for name, value in zip(names, features, strict=True):
        if type(name) is not str or LABEL.fullmatch(name) is None or name in pairs:
            raise ValueError("invalid or duplicate feature name")
        pairs[name] = value
    return pairs


def copy_demo() -> dict[str, object]:
    shared = ["speed"]
    state = {"selected": shared, "approved": shared}
    shallow = state.copy()
    detached = deepcopy(state)
    shared.append("traction")
    return {"shallow_selected": shallow["selected"], "copied_selected": detached["selected"],
            "deep_preserves_shared_alias": detached["selected"] is detached["approved"],
            "deep_shares_source": detached["selected"] is shared}


def demo() -> None:
    raw = [
        {"id": "B-1", "label": "walk", "features": [3, 0, 2]},
        {"id": "A-1", "label": "rest", "features": [0, 1, 0]},
        {"id": "B-1", "label": "walk", "features": [3, 0, 2]},
    ]
    rows = deduplicate(iter(raw))
    print(json.dumps({"counts": label_counts(rows), "ids": [row.sample_id for row in rows],
                      "vocabulary": vocabulary(rows), "step_two": asdict(project(rows[0], slice(0, None, 2))),
                      "copies": copy_demo()}, indent=2, allow_nan=False))


if __name__ == "__main__":
    demo()

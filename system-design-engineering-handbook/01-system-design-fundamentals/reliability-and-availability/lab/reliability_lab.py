"""Exact synthetic availability and recovery accounting. No production telemetry."""
from __future__ import annotations

import json
from fractions import Fraction


def _nat(value: int, name: str) -> None:
    if type(value) is not int or value < 0:
        raise ValueError(f"{name} must be a nonnegative integer")


def _prob(value: Fraction, name: str) -> None:
    if not isinstance(value, Fraction) or not 0 <= value <= 1:
        raise ValueError(f"{name} must be a fraction between zero and one")


def request_budget(*, eligible: int, bad: int, target: Fraction) -> dict:
    _nat(eligible, "eligible")
    _nat(bad, "bad")
    _prob(target, "target")
    if bad > eligible:
        raise ValueError("bad requests exceed eligible requests")
    allowance = eligible * (1 - target)
    allowed_whole = allowance.numerator // allowance.denominator
    observed = Fraction(eligible - bad, eligible) if eligible else None
    return {"observed": observed, "max_bad": allowed_whole, "remaining_bad": allowed_whole - bad,
            "met": observed >= target if observed is not None else None,
            "burn": Fraction(bad, eligible) / (1 - target) if eligible and target < 1 else None}


def time_availability(window: tuple[int, int], outages: list[tuple[int, int]]) -> dict:
    start, end = window
    _nat(start, "window start")
    _nat(end, "window end")
    if end <= start:
        raise ValueError("window must be positive")
    intervals = []
    for failure, recovery in outages:
        _nat(failure, "failure")
        _nat(recovery, "recovery")
        if recovery < failure:
            raise ValueError("recovery precedes failure")
        left, right = max(start, failure), min(end, recovery)
        if left < right:
            intervals.append((left, right))
    merged: list[tuple[int, int]] = []
    for left, right in sorted(intervals):
        if merged and left <= merged[-1][1]:
            old_left, old_right = merged.pop()
            merged.append((old_left, max(old_right, right)))
        else:
            merged.append((left, right))
    down = sum(right - left for left, right in merged)
    total = end - start
    return {"downtime": down, "window": total, "availability": Fraction(total - down, total), "merged": merged}


def replica_path(*, count: int, replica_available_given_shared_up: Fraction, shared_available: Fraction) -> Fraction:
    _nat(count, "replica count")
    if count == 0:
        raise ValueError("replica count must be at least one")
    _prob(replica_available_given_shared_up, "replica availability")
    _prob(shared_available, "shared availability")
    # Assumes independent replica failures within the shared-path-up condition.
    return shared_available * (1 - (1 - replica_available_given_shared_up) ** count)


def recovery(*, incident: int, usable: int, restored_state: int, rto: int, rpo: int) -> dict:
    for value, name in ((incident, "incident"), (usable, "usable"), (restored_state, "restored state"),
                        (rto, "RTO"), (rpo, "RPO")):
        _nat(value, name)
    if not restored_state <= incident <= usable:
        raise ValueError("recovery timeline must be ordered")
    elapsed = usable - incident
    state_gap = incident - restored_state
    return {"elapsed": elapsed, "state_gap": state_gap, "rto_met": elapsed <= rto, "rpo_met": state_gap <= rpo}


def demo() -> None:
    observed = {
        "requests": request_budget(eligible=10_000, bad=20, target=Fraction(999, 1000)),
        "time": time_availability((0, 1000), [(50, 75), (60, 85)]),
        "two_replicas_shared_path": replica_path(count=2, replica_available_given_shared_up=Fraction(99, 100),
                                                  shared_available=Fraction(98, 100)),
        "recovery": recovery(incident=30, usable=45, restored_state=24, rto=15, rpo=5),
    }
    print(json.dumps(observed, default=str, indent=2))


if __name__ == "__main__":
    demo()

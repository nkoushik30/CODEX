"""Deterministic planning exercises. These are models, not measured results."""
from __future__ import annotations

import json
from dataclasses import asdict, dataclass
from fractions import Fraction


def _integer(value: int, minimum: int, label: str) -> int:
    if type(value) is not int or value < minimum:
        raise ValueError(f"{label} must be an integer at least {minimum}")
    return value


def amdahl(serial_fraction: Fraction, workers: int) -> Fraction:
    _integer(workers, 1, "workers")
    if not isinstance(serial_fraction, Fraction) or not 0 <= serial_fraction <= 1:
        raise ValueError("serial fraction must be a Fraction between zero and one")
    return 1 / (serial_fraction + (1 - serial_fraction) / workers)


def path_limit(*, replicas: int, per_replica: int, database_ops: int, ops_per_request: int) -> dict[str, int]:
    """Upper bound for an idealized synchronous path, in whole requests/s."""
    app_limit = _integer(replicas, 1, "replicas") * _integer(per_replica, 1, "per replica")
    database_limit = _integer(database_ops, 1, "database ops") // _integer(ops_per_request, 1, "ops per request")
    return {"app": app_limit, "db": database_limit, "combined": min(app_limit, database_limit)}


def partition_limit(capacities: list[int], traffic_shares: list[Fraction]) -> Fraction:
    """Find the first member to saturate under a stated routing distribution."""
    if not capacities or len(capacities) != len(traffic_shares):
        raise ValueError("capacity and share lists must be nonempty and equally sized")
    if any(not isinstance(share, Fraction) or share < 0 for share in traffic_shares) or sum(traffic_shares) != 1:
        raise ValueError("traffic shares must be nonnegative fractions summing to one")
    for capacity in capacities:
        _integer(capacity, 1, "partition capacity")
    return min(capacity / share for capacity, share in zip(capacities, traffic_shares) if share)


@dataclass(frozen=True)
class Tick:
    second: int
    ready: int
    starting: int
    arrivals: int
    completed: int
    backlog: int
    shed: int


def scale_out(arrivals: list[int], *, initial: int, per_replica: int, maximum: int,
              startup_seconds: int, queue_limit: int) -> list[Tick]:
    """Discrete one-second accounting. Scale out only, driven by current ingress."""
    ready = _integer(initial, 1, "initial replicas")
    per_replica = _integer(per_replica, 1, "per replica")
    maximum = _integer(maximum, ready, "maximum replicas")
    startup_seconds = _integer(startup_seconds, 1, "startup seconds")
    queue_limit = _integer(queue_limit, 0, "queue limit")
    scheduled: dict[int, int] = {}
    starting = backlog = 0
    history: list[Tick] = []
    for second, incoming in enumerate(arrivals):
        incoming = _integer(incoming, 0, "arrivals")
        launched = scheduled.pop(second, 0)
        ready += launched
        starting -= launched
        desired = min(maximum, (incoming + per_replica - 1) // per_replica)
        added = max(0, desired - ready - starting)
        if added:
            scheduled[second + startup_seconds] = added
            starting += added
        demand = backlog + incoming
        complete = min(demand, ready * per_replica)
        waiting = demand - complete
        backlog = min(queue_limit, waiting)
        history.append(Tick(second, ready, starting, incoming, complete, backlog, waiting - backlog))
    return history


def demo() -> None:
    trace = scale_out([50, 150, 150, 150, 50, 50], initial=1, per_replica=50, maximum=3,
                      startup_seconds=2, queue_limit=120)
    print(json.dumps({
        "amdahl_speedup": str(amdahl(Fraction(1, 5), 8)),
        "path_limit": path_limit(replicas=6, per_replica=55, database_ops=240, ops_per_request=2),
        "partition_limit": str(partition_limit([60, 60, 60], [Fraction(3, 4), Fraction(1, 8), Fraction(1, 8)])),
        "trace": [asdict(tick) for tick in trace],
    }, indent=2))


if __name__ == "__main__":
    demo()

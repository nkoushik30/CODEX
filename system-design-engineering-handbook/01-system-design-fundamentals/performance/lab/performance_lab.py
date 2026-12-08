"""Deterministic observations and a single-worker model, not a benchmark."""
from __future__ import annotations

import json
from dataclasses import dataclass
from fractions import Fraction

US_PER_SECOND = 1_000_000


def _nat(value: int, name: str) -> None:
    if type(value) is not int or value < 0:
        raise ValueError(f"{name} must be a nonnegative integer")


@dataclass(frozen=True)
class Request:
    arrival: int
    start: int
    work_end: int
    received: int
    outcome: str = "success"
    queries: int = 0
    transactions: int = 0
    payload_bytes: int = 0

    def __post_init__(self) -> None:
        for field in ("arrival", "start", "work_end", "received", "queries", "transactions", "payload_bytes"):
            _nat(getattr(self, field), field)
        if not self.arrival <= self.start <= self.work_end <= self.received:
            raise ValueError("timestamps must be monotonic within a request")
        if self.outcome not in ("success", "failed", "timeout"):
            raise ValueError("invalid request outcome")

    @property
    def response(self) -> int:
        return self.received - self.arrival

    @property
    def queue(self) -> int:
        return self.start - self.arrival

    @property
    def processing(self) -> int:
        return self.work_end - self.start

    @property
    def after_work(self) -> int:
        return self.received - self.work_end


def nearest_rank(values: list[int], percentile: int) -> int:
    if not values or type(percentile) is not int or not 1 <= percentile <= 100:
        raise ValueError("need observations and an integer percentile in [1,100]")
    for value in values:
        _nat(value, "observation")
    rank = (percentile * len(values) + 99) // 100
    return sorted(values)[rank - 1]


def fcfs(arrivals: list[int], service: list[int], after: list[int]) -> list[Request]:
    """One worker, no rejection, with a post-processor interval outside worker time."""
    available = 0
    last_arrival = 0
    trace = []
    for arrival, work, extra in zip(arrivals, service, after, strict=True):
        for value, name in ((arrival, "arrival"), (work, "service"), (extra, "after")):
            _nat(value, name)
        if arrival < last_arrival:
            raise ValueError("arrivals must be ordered")
        start = max(arrival, available)
        available = start + work
        trace.append(Request(arrival, start, available, available + extra, queries=2, transactions=1, payload_bytes=1000))
        last_arrival = arrival
    return trace


def profile(trace: list[Request], start: int, end: int) -> dict:
    """Half-open window rates by event time, with exact occupied-time arithmetic."""
    _nat(start, "window start")
    _nat(end, "window end")
    if end <= start:
        raise ValueError("window must be positive")
    elapsed = end - start
    offered = sum(start <= request.arrival < end for request in trace)
    finished = [request for request in trace if start <= request.received < end]
    successful = [request for request in finished if request.outcome == "success"]
    active_time = sum(max(0, min(end, item.received) - max(start, item.arrival)) for item in trace)
    latencies = [request.response for request in successful]

    def per_second(count: int) -> Fraction:
        return Fraction(count * US_PER_SECOND, elapsed)

    return {
        "offered_rps": per_second(offered),
        "finished_rps": per_second(len(finished)),
        "success_rps": per_second(len(successful)),
        "failed_completions": len(finished) - len(successful),
        "attributed_qps": per_second(sum(item.queries for item in finished)),
        "attributed_tps": per_second(sum(item.transactions for item in finished)),
        "attributed_payload_bits_per_second": per_second(8 * sum(item.payload_bytes for item in finished)),
        "success_p50_us": nearest_rank(latencies, 50) if latencies else None,
        "success_p95_us": nearest_rank(latencies, 95) if latencies else None,
        "success_p99_us": nearest_rank(latencies, 99) if latencies else None,
        "success_mean_us": Fraction(sum(latencies), len(latencies)) if latencies else None,
        "mean_in_flight": Fraction(active_time, elapsed),
    }


def demo() -> None:
    trace = fcfs([0, 1_000, 1_000, 6_000], [2_000, 4_000, 2_000, 1_000], [200, 500, 200, 100])
    stats = profile(trace, 0, 10_000)
    print(json.dumps({key: str(value) if isinstance(value, Fraction) else value for key, value in stats.items()}, indent=2))
    print("queue/processing/after-work totals (us):",
          sum(item.queue for item in trace), sum(item.processing for item in trace), sum(item.after_work for item in trace))


if __name__ == "__main__":
    demo()

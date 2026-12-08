"""Deterministic full-jitter retry ceiling calculation for a teaching example."""


def retry_delay(attempt: int, *, base_seconds: float, cap_seconds: float, jitter_fraction: float) -> float:
    if attempt < 0 or base_seconds <= 0 or cap_seconds <= 0 or not 0 <= jitter_fraction <= 1:
        raise ValueError("attempt and retry parameters are outside supported range")
    ceiling = min(cap_seconds, base_seconds)
    for _ in range(attempt):
        if ceiling >= cap_seconds / 2:
            ceiling = cap_seconds
            break
        ceiling *= 2
    return ceiling * jitter_fraction

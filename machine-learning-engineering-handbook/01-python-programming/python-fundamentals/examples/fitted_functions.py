"""A fitted transform and a counter demonstrating Python function binding."""
from __future__ import annotations

import math
from collections.abc import Callable, Iterable
from dataclasses import dataclass
from typing import Any


@dataclass(frozen=True)
class Fit:
    count: int
    mean: float
    scale: float


def _finite(value: object) -> float:
    if type(value) not in (int, float) or not -1_000_000 <= value <= 1_000_000:
        raise ValueError("expected a finite built-in number within [-1000000, 1000000]")
    return float(value)


def fit_standardizer(samples: Iterable[float], /, *, minimum_scale: float = 1e-12) -> tuple[Fit, Callable[[float], float]]:
    """Fit on training values and return an immutable summary plus a bound transform."""
    minimum = _finite(minimum_scale)
    if minimum < 1e-12:
        raise ValueError("minimum scale must be at least 1e-12")
    values = tuple(_finite(value) for value in samples)
    if not values:
        raise ValueError("training cannot be empty")
    count = len(values)
    mean = math.fsum(values) / count
    variance = math.fsum((value - mean) ** 2 for value in values) / count
    standard_deviation = math.sqrt(variance)
    fit = Fit(count, mean, standard_deviation if standard_deviation >= minimum else 1.0)

    def transform(value: float, /) -> float:
        return (_finite(value) - fit.mean) / fit.scale

    return fit, transform


def apply_samples(transform: Callable[..., float], /, *values: float, **options: Any) -> list[float]:
    """Forward explicitly supplied options to a trusted local callable."""
    return [transform(value, **options) for value in values]


def clip(value: float, /, *, limit: float = 1.0) -> float:
    upper = _finite(limit)
    if upper <= 0:
        raise ValueError("limit must be positive")
    return min(upper, max(-upper, _finite(value)))


def make_batch_counter() -> Callable[[int], tuple[int, int]]:
    """Count batches and rows for one local diagnostic session."""
    batches = rows = 0

    def record(size: int, /) -> tuple[int, int]:
        if type(size) is not int or size < 0:
            raise ValueError("expected nonnegative row count")
        nonlocal batches, rows
        batches += 1
        rows += size
        return batches, rows

    return record


def demo() -> None:
    fit, transform = fit_standardizer(iter([1., 3.]))
    print(f"fit count={fit.count} mean={fit.mean} scale={fit.scale}")
    print(f"transformed={apply_samples(transform, 1., 3., 9.)}")
    print(f"clipped={apply_samples(clip, -8., 0., 8., limit=2.)}")
    record = make_batch_counter()
    print(f"count states={record(3)}, {record(2)}")


if __name__ == "__main__":
    demo()

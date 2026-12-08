"""Small descriptive statistics helpers with explicit sample assumptions."""

import math
from collections.abc import Sequence


def mean(values: Sequence[float]) -> float:
    if not values or any(not math.isfinite(x) for x in values):
        raise ValueError("values must be non-empty and finite")
    return sum(values) / len(values)


def sample_variance(values: Sequence[float]) -> float:
    if len(values) < 2:
        raise ValueError("at least two observations are required")
    center = mean(values)
    return sum((x - center) ** 2 for x in values) / (len(values) - 1)


def z_interval_mean(values: Sequence[float], *, z: float = 1.96) -> tuple[float, float]:
    """Normal-approximation interval; assumes independent observations and suitable sampling behavior."""
    if not math.isfinite(z) or z <= 0:
        raise ValueError("z must be positive and finite")
    center = mean(values)
    standard_error = math.sqrt(sample_variance(values) / len(values))
    return center - z * standard_error, center + z * standard_error

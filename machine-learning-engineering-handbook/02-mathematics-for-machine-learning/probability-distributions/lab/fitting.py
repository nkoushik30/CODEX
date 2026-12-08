"""Sample-based Gaussian fitting and descriptive goodness-of-fit diagnostics."""
import math
from collections.abc import Sequence


def fit_normal(samples: Sequence[float]) -> tuple[float, float]:
    if len(samples) < 2 or any(not math.isfinite(value) for value in samples):
        raise ValueError("at least two finite observations are required")
    mean = sum(samples) / len(samples)
    # Maximum-likelihood estimate for a normal model (population divisor n).
    variance = sum((value - mean) ** 2 for value in samples) / len(samples)
    if variance == 0:
        raise ValueError("normal scale must be positive")
    return mean, math.sqrt(variance)


def normal_log_likelihood(samples: Sequence[float], mean: float, standard_deviation: float) -> float:
    if not samples or not math.isfinite(mean) or not math.isfinite(standard_deviation) or standard_deviation <= 0:
        raise ValueError("nonempty samples and finite positive scale required")
    if any(not math.isfinite(value) for value in samples):
        raise ValueError("samples must be finite")
    n = len(samples)
    squared = sum((value - mean) ** 2 for value in samples)
    return -n * (math.log(standard_deviation) + 0.5 * math.log(2 * math.pi)) - squared / (2 * standard_deviation**2)


def normal_ks_distance(samples: Sequence[float], mean: float, standard_deviation: float) -> float:
    """Return the two-sided empirical-CDF distance; no calibrated p-value is implied."""
    if not samples or not math.isfinite(mean) or not math.isfinite(standard_deviation) or standard_deviation <= 0:
        raise ValueError("nonempty samples and finite positive scale required")
    if any(not math.isfinite(value) for value in samples):
        raise ValueError("samples must be finite")
    ordered = sorted(samples)
    n = len(ordered)
    distance = 0.0
    for index, value in enumerate(ordered):
        cdf = 0.5 * (1.0 + math.erf((value - mean) / (standard_deviation * math.sqrt(2.0))))
        distance = max(distance, abs((index + 1) / n - cdf), abs(index / n - cdf))
    return distance

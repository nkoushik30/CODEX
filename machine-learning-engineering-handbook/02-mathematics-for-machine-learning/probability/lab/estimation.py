"""Sample estimates and reproducible percentile bootstrap for teaching."""
import math
import random
from collections.abc import Sequence


def sample_moments(values: Sequence[float]) -> tuple[float, float]:
    if len(values) < 2 or any(not math.isfinite(value) for value in values):
        raise ValueError("at least two finite observations are required")
    mean = sum(values) / len(values)
    variance = sum((value - mean) ** 2 for value in values) / (len(values) - 1)
    return mean, variance


def covariance(left: Sequence[float], right: Sequence[float]) -> float:
    if len(left) != len(right) or len(left) < 2:
        raise ValueError("paired samples must have equal length of at least two")
    if any(not math.isfinite(value) for value in (*left, *right)):
        raise ValueError("observations must be finite")
    mean_left, mean_right = sum(left) / len(left), sum(right) / len(right)
    return sum((x - mean_left) * (y - mean_right) for x, y in zip(left, right, strict=True)) / (len(left) - 1)


def wilson_interval(successes: int, trials: int, z: float = 1.96) -> tuple[float, float]:
    if not isinstance(successes, int) or not isinstance(trials, int) or trials <= 0 or not 0 <= successes <= trials:
        raise ValueError("require integer counts with 0 <= successes <= trials and trials > 0")
    if not math.isfinite(z) or z <= 0:
        raise ValueError("z must be finite and positive")
    p = successes / trials
    z2 = z * z
    denom = 1 + z2 / trials
    center = (p + z2 / (2 * trials)) / denom
    radius = z * math.sqrt(p * (1 - p) / trials + z2 / (4 * trials**2)) / denom
    return max(0.0, center - radius), min(1.0, center + radius)


def bootstrap_mean_interval(values: Sequence[float], *, resamples: int = 1000, alpha: float = 0.05, seed: int = 0) -> tuple[float, float]:
    if not values or any(not math.isfinite(value) for value in values):
        raise ValueError("observations must be a nonempty finite sample")
    if not isinstance(resamples, int) or resamples < 100:
        raise ValueError("use at least 100 resamples")
    if not math.isfinite(alpha) or not 0 < alpha < 1:
        raise ValueError("alpha must be between zero and one")
    rng = random.Random(seed)
    n = len(values)
    estimates = sorted(sum(rng.choice(values) for _ in range(n)) / n for _ in range(resamples))
    low = estimates[max(0, math.floor(alpha / 2 * resamples))]
    high = estimates[min(resamples - 1, math.ceil((1 - alpha / 2) * resamples) - 1)]
    return low, high

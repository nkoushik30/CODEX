"""Scalar probability distribution examples using only the standard library."""

import math


def _probability(p: float) -> None:
    if not math.isfinite(p) or not 0.0 <= p <= 1.0:
        raise ValueError("p must be finite and in [0, 1]")


def binomial_pmf(n: int, k: int, p: float) -> float:
    _probability(p)
    if n < 0 or k < 0 or k > n:
        raise ValueError("require n >= 0 and 0 <= k <= n")
    return math.comb(n, k) * p**k * (1.0 - p) ** (n - k)


def normal_pdf(x: float, *, mean: float = 0.0, standard_deviation: float = 1.0) -> float:
    if not all(math.isfinite(value) for value in (x, mean, standard_deviation)) or standard_deviation <= 0:
        raise ValueError("inputs must be finite and standard deviation positive")
    z = (x - mean) / standard_deviation
    return math.exp(-0.5 * z * z) / (standard_deviation * math.sqrt(2.0 * math.pi))

"""Information quantities for finite discrete distributions, in nats."""

import math
from collections.abc import Sequence


def _distribution(values: Sequence[float]) -> None:
    if not values or any(not math.isfinite(p) or p < 0 for p in values):
        raise ValueError("distribution must be non-empty with finite non-negative mass")
    if not math.isclose(sum(values), 1.0, rel_tol=0.0, abs_tol=1e-12):
        raise ValueError("distribution must sum to one")


def entropy(p: Sequence[float]) -> float:
    _distribution(p)
    return -sum(value * math.log(value) for value in p if value > 0)


def cross_entropy(p: Sequence[float], q: Sequence[float]) -> float:
    _distribution(p)
    _distribution(q)
    if len(p) != len(q):
        raise ValueError("distributions must have equal length")
    if any(pi > 0 and qi == 0 for pi, qi in zip(p, q, strict=True)):
        return math.inf
    return -sum(pi * math.log(qi) for pi, qi in zip(p, q, strict=True) if pi > 0)


def kl_divergence(p: Sequence[float], q: Sequence[float]) -> float:
    return cross_entropy(p, q) - entropy(p)


def mutual_information(joint: Sequence[Sequence[float]]) -> float:
    if not joint or not joint[0] or any(len(row) != len(joint[0]) for row in joint):
        raise ValueError("joint distribution must be non-empty and rectangular")
    flat = [value for row in joint for value in row]
    _distribution(flat)
    px = [sum(row) for row in joint]
    py = [sum(joint[i][j] for i in range(len(joint))) for j in range(len(joint[0]))]
    return sum(value * math.log(value / (px[i] * py[j]))
               for i, row in enumerate(joint) for j, value in enumerate(row) if value > 0)

"""Finite discrete probability helpers for teaching examples."""
from __future__ import annotations

import math
from collections.abc import Sequence


def _validate(values: Sequence[float], probabilities: Sequence[float]) -> None:
    if len(values) != len(probabilities) or not values:
        raise ValueError("values and probabilities must have equal non-empty length")
    if any(not math.isfinite(p) or p < 0 for p in probabilities):
        raise ValueError("probabilities must be finite and non-negative")
    if not math.isclose(sum(probabilities), 1.0, rel_tol=0.0, abs_tol=1e-12):
        raise ValueError("probabilities must sum to one")


def expectation(values: Sequence[float], probabilities: Sequence[float]) -> float:
    _validate(values, probabilities)
    return sum(x * p for x, p in zip(values, probabilities, strict=True))


def variance(values: Sequence[float], probabilities: Sequence[float]) -> float:
    mean = expectation(values, probabilities)
    return sum(p * (x - mean) ** 2 for x, p in zip(values, probabilities, strict=True))


def entropy(probabilities: Sequence[float]) -> float:
    _validate(list(range(len(probabilities))), probabilities)
    return -sum(p * math.log2(p) for p in probabilities if p > 0)


def bayes_posterior(prior: float, likelihood: float, marginal_likelihood: float) -> float:
    if not 0 <= prior <= 1 or not 0 <= likelihood <= 1 or not 0 < marginal_likelihood <= 1:
        raise ValueError("probabilities must be in range and evidence probability positive")
    posterior = likelihood * prior / marginal_likelihood
    if posterior > 1 + 1e-12:
        raise ValueError("inputs are inconsistent with a probability model")
    return min(posterior, 1.0)

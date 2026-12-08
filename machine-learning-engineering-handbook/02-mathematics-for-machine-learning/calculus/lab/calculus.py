"""Small dependency-free derivatives and gradient-descent fixture."""
from __future__ import annotations

from collections.abc import Callable, Sequence


def quadratic_loss(weights: Sequence[float], target: Sequence[float]) -> float:
    if len(weights) != len(target):
        raise ValueError("weights and target must have equal length")
    return 0.5 * sum((w - t) ** 2 for w, t in zip(weights, target, strict=True))


def quadratic_gradient(weights: Sequence[float], target: Sequence[float]) -> list[float]:
    if len(weights) != len(target):
        raise ValueError("weights and target must have equal length")
    return [w - t for w, t in zip(weights, target, strict=True)]


def central_difference(function: Callable[[float], float], x: float, step: float = 1e-5) -> float:
    if step <= 0:
        raise ValueError("step must be positive")
    return (function(x + step) - function(x - step)) / (2 * step)


def gradient_descent(target: Sequence[float], *, rate: float, steps: int) -> list[float]:
    if rate <= 0 or steps < 0:
        raise ValueError("rate must be positive and steps non-negative")
    weights = [0.0] * len(target)
    for _ in range(steps):
        weights = [w - rate * g for w, g in zip(weights, quadratic_gradient(weights, target), strict=True)]
    return weights

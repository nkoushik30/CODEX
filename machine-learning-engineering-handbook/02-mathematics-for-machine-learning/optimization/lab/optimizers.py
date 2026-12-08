"""Tiny optimizer updates for a unit-curvature quadratic objective."""


def gradient_descent(target: float, *, rate: float, steps: int) -> float:
    if rate <= 0 or steps < 0:
        raise ValueError("rate must be positive and steps non-negative")
    weight = 0.0
    for _ in range(steps):
        weight -= rate * (weight - target)
    return weight


def momentum(target: float, *, rate: float, beta: float, steps: int) -> float:
    if rate <= 0 or not 0 <= beta < 1 or steps < 0:
        raise ValueError("require rate > 0, beta in [0,1), and non-negative steps")
    weight = 0.0
    velocity = 0.0
    for _ in range(steps):
        velocity = beta * velocity + (weight - target)
        weight -= rate * velocity
    return weight

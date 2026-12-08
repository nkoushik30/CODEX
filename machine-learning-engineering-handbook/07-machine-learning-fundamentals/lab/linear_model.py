"""One-dimensional batch gradient descent for a pedagogical known target."""
import numpy as np


def fit_line(x, y, *, learning_rate=0.05, steps=2000):
    x = np.asarray(x, dtype=float); y = np.asarray(y, dtype=float)
    if x.ndim != 1 or y.shape != x.shape or x.size == 0 or not np.isfinite(x).all() or not np.isfinite(y).all():
        raise ValueError("x and y must be aligned finite non-empty vectors")
    if learning_rate <= 0 or steps < 1: raise ValueError("learning_rate and steps must be positive")
    w, b = 0.0, 0.0
    for _ in range(steps):
        error = w * x + b - y
        w -= learning_rate * float(np.mean(error * x))
        b -= learning_rate * float(np.mean(error))
    return w, b

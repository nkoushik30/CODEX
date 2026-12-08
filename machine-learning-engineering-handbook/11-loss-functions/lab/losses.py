import numpy as np


def binary_cross_entropy_logits(logits, targets):
    z, y = np.asarray(logits, dtype=float), np.asarray(targets, dtype=float)
    if z.shape != y.shape or not np.isfinite(z).all() or not np.isin(y, [0, 1]).all():
        raise ValueError('matching finite logits and binary targets required')
    return np.maximum(z, 0) - z*y + np.log1p(np.exp(-np.abs(z)))


def huber(predictions, targets, *, delta=1.0):
    p, y = np.asarray(predictions, dtype=float), np.asarray(targets, dtype=float)
    if p.shape != y.shape or delta <= 0 or not np.isfinite(p).all() or not np.isfinite(y).all():
        raise ValueError('matching finite arrays and positive delta required')
    error = np.abs(p-y)
    return np.where(error <= delta, 0.5*error**2, delta*(error-0.5*delta))

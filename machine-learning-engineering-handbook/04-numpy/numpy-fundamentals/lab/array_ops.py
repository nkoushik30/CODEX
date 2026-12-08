"""Shape-explicit NumPy helpers for small ML fixtures."""

import numpy as np


def center_features(batch: np.ndarray) -> tuple[np.ndarray, np.ndarray]:
    if batch.ndim != 2 or batch.shape[0] == 0 or not np.isfinite(batch).all():
        raise ValueError("batch must be a non-empty finite (examples, features) matrix")
    mean = batch.mean(axis=0, keepdims=True)
    return batch - mean, mean


def row_norms(batch: np.ndarray) -> np.ndarray:
    if batch.ndim != 2:
        raise ValueError("expected a two-dimensional batch")
    return np.linalg.norm(batch, axis=1)

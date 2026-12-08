"""Small regression comparison and metrics helper."""
import numpy as np
from sklearn.linear_model import LinearRegression, Ridge
from sklearn.pipeline import make_pipeline
from sklearn.preprocessing import StandardScaler


def regression_models(alpha=1.0):
    if alpha < 0: raise ValueError("alpha must be non-negative")
    return {"ols": make_pipeline(StandardScaler(), LinearRegression()), "ridge": make_pipeline(StandardScaler(), Ridge(alpha=alpha))}


def regression_metrics(actual, predicted):
    y = np.asarray(actual, dtype=float); p = np.asarray(predicted, dtype=float)
    if y.ndim != 1 or p.shape != y.shape or y.size == 0 or not np.isfinite(y).all() or not np.isfinite(p).all():
        raise ValueError("aligned finite non-empty vectors required")
    err = y - p
    return {"mae": float(np.mean(np.abs(err))), "rmse": float(np.sqrt(np.mean(err**2)))}

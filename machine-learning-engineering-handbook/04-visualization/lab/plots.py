"""Reproducible small diagnostic plotting helper."""

import matplotlib.pyplot as plt
import numpy as np


def feature_histogram(values, *, feature_name: str, bins: int = 10, ax=None):
    data = np.asarray(values, dtype=float)
    if data.ndim != 1 or data.size == 0 or not np.isfinite(data).all() or bins < 1:
        raise ValueError("finite non-empty vector and positive bin count required")
    if ax is None:
        _, ax = plt.subplots()
    ax.hist(data, bins=bins)
    ax.set_title(f"Distribution of {feature_name}")
    ax.set_xlabel(feature_name)
    ax.set_ylabel("Count")
    return ax

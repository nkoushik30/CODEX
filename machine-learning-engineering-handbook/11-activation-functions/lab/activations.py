import math
import numpy as np


def sigmoid(x):
    x = np.asarray(x, dtype=float)
    return np.where(x >= 0, 1 / (1 + np.exp(-x)), np.exp(x) / (1 + np.exp(x)))


def tanh(x): return np.tanh(np.asarray(x, dtype=float))
def relu(x): return np.maximum(np.asarray(x, dtype=float), 0)


def softmax(logits, axis=-1):
    values = np.asarray(logits, dtype=float)
    if values.size == 0 or not np.all(np.isfinite(values)):
        raise ValueError('logits must be nonempty and finite')
    shifted = values - np.max(values, axis=axis, keepdims=True)
    exp_values = np.exp(shifted)
    return exp_values / exp_values.sum(axis=axis, keepdims=True)

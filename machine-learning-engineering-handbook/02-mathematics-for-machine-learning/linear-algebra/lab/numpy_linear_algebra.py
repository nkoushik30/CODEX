"""NumPy fixtures for shape-aware numerical linear algebra."""
import numpy as np


def solve_system(matrix, target):
    matrix = np.asarray(matrix, dtype=np.float64)
    target = np.asarray(target, dtype=np.float64)
    if matrix.ndim != 2 or matrix.shape[0] != matrix.shape[1]:
        raise ValueError("matrix must be square")
    if target.shape != (matrix.shape[0],):
        raise ValueError("target shape must match matrix")
    return np.linalg.solve(matrix, target)


def cosine_similarity(left, right):
    left, right = np.asarray(left, dtype=np.float64), np.asarray(right, dtype=np.float64)
    if left.ndim != 1 or left.shape != right.shape or left.size == 0:
        raise ValueError("vectors must have equal nonempty one-dimensional shape")
    denom = np.linalg.norm(left) * np.linalg.norm(right)
    if denom == 0:
        raise ValueError("cosine similarity is undefined for a zero vector")
    return float(left @ right / denom)


def low_rank_reconstruction(matrix, rank):
    matrix = np.asarray(matrix, dtype=np.float64)
    if matrix.ndim != 2 or not 1 <= rank <= min(matrix.shape):
        raise ValueError("rank must be within matrix dimensions")
    left, singular, right = np.linalg.svd(matrix, full_matrices=False)
    return (left[:, :rank] * singular[:rank]) @ right[:rank, :]


def batch_linear(batch, weights, bias):
    batch, weights, bias = (np.asarray(x, dtype=np.float64) for x in (batch, weights, bias))
    if batch.ndim != 2 or weights.ndim != 2 or bias.ndim != 1:
        raise ValueError("expected batch/matrix/vector ranks 2/2/1")
    if batch.shape[1] != weights.shape[0] or weights.shape[1] != bias.shape[0]:
        raise ValueError("feature and output dimensions do not align")
    return batch @ weights + bias

"""Small dependency-free vector operations for shape and edge-case practice."""
from __future__ import annotations

from math import sqrt

Vector = list[float]


def _same_size(a: Vector, b: Vector) -> None:
    if len(a) != len(b):
        raise ValueError(f"vector sizes differ: {len(a)} != {len(b)}")


def dot(a: Vector, b: Vector) -> float:
    _same_size(a, b)
    return sum(x * y for x, y in zip(a, b))


def l2_norm(a: Vector) -> float:
    return sqrt(sum(x * x for x in a))


def cosine_similarity(a: Vector, b: Vector) -> float:
    _same_size(a, b)
    denominator = l2_norm(a) * l2_norm(b)
    if denominator == 0:
        raise ValueError("cosine similarity is undefined for a zero vector")
    return dot(a, b) / denominator


if __name__ == "__main__":
    print(f"dot={dot([1.0, 2.0], [3.0, 4.0]):.1f}")
    print(f"cosine={cosine_similarity([1.0, 0.0], [1.0, 1.0]):.3f}")

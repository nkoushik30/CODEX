"""Small pure-Python vector and matrix examples for ML foundations."""
from __future__ import annotations

def dot(left: tuple[float, ...], right: tuple[float, ...]) -> float:
    if len(left) != len(right) or not left:
        raise ValueError("vectors must have equal nonzero length")
    return sum(a * b for a, b in zip(left, right, strict=True))

def matvec(matrix: tuple[tuple[float, ...], ...], vector: tuple[float, ...]) -> tuple[float, ...]:
    if not matrix or any(len(row) != len(vector) for row in matrix):
        raise ValueError("matrix shape does not match vector")
    return tuple(dot(row, vector) for row in matrix)

def transpose(matrix: tuple[tuple[float, ...], ...]) -> tuple[tuple[float, ...], ...]:
    if not matrix or not matrix[0] or any(len(row) != len(matrix[0]) for row in matrix):
        raise ValueError("matrix must be nonempty and rectangular")
    return tuple(tuple(row[col] for row in matrix) for col in range(len(matrix[0])))

if __name__ == "__main__":
    x = (2.0, -1.0)
    w = ((1.0, 3.0), (2.0, -2.0))
    print({"dot": dot((1.0, 2.0), (3.0, 4.0)), "Wx": matvec(w, x), "transpose": transpose(w)})

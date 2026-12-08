"""Plug-in discrete entropy and mutual-information estimates from samples."""
import math
from collections import Counter
from collections.abc import Sequence


def empirical_entropy(samples: Sequence[str], *, pseudocount: float = 0.0) -> float:
    if not samples or any(not isinstance(value, str) or not value for value in samples):
        raise ValueError("samples must be nonempty category labels")
    if not math.isfinite(pseudocount) or pseudocount < 0:
        raise ValueError("pseudocount must be finite and non-negative")
    counts = Counter(samples)
    categories = sorted(counts)
    total = len(samples) + pseudocount * len(categories)
    return -sum(((counts[key] + pseudocount) / total) * math.log((counts[key] + pseudocount) / total)
                for key in categories if counts[key] + pseudocount > 0)


def empirical_mutual_information(left: Sequence[str], right: Sequence[str], *, pseudocount: float = 0.0) -> float:
    if len(left) != len(right) or not left:
        raise ValueError("paired nonempty samples must have equal length")
    if any(not isinstance(value, str) or not value for value in (*left, *right)):
        raise ValueError("samples must be category labels")
    if not math.isfinite(pseudocount) or pseudocount < 0:
        raise ValueError("pseudocount must be finite and non-negative")
    joint = Counter(zip(left, right, strict=True))
    x_values, y_values = sorted(set(left)), sorted(set(right))
    cell_count = len(x_values) * len(y_values)
    total = len(left) + pseudocount * cell_count
    px = {x: sum(joint[(x, y)] + pseudocount for y in y_values) / total for x in x_values}
    py = {y: sum(joint[(x, y)] + pseudocount for x in x_values) / total for y in y_values}
    result = 0.0
    for x in x_values:
        for y in y_values:
            mass = (joint[(x, y)] + pseudocount) / total
            if mass:
                result += mass * math.log(mass / (px[x] * py[y]))
    return max(0.0, result)

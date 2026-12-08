"""Single-pass cost comparison for Python sorting and NumPy argsort."""
import json
import random
import sys
import time
from algorithms import merge_sort
import numpy as np


def deep_size(sequence):
    return sys.getsizeof(sequence) + sum(sys.getsizeof(value) for value in sequence)


def run(size=100_000):
    if not isinstance(size, int) or size < 1_000:
        raise ValueError("size must be an integer >= 1000")
    rng = random.Random(2026)
    values = [rng.randrange(-1_000_000, 1_000_000) for _ in range(size)]
    array = np.asarray(values, dtype=np.int64)
    results = {"size": size, "numpy_version": np.__version__, "python_int_list_bytes_approx": deep_size(values), "numpy_input_bytes": int(array.nbytes)}
    methods = {
        "python_builtin_sorted": lambda: sorted(values),
        "python_merge_sort_teaching": lambda: merge_sort(values),
        "numpy_argsort_stable": lambda: array[np.argsort(array, kind="stable")].tolist(),
    }
    reference = None
    for name, method in methods.items():
        start = time.perf_counter()
        output = method()
        elapsed = time.perf_counter() - start
        if reference is None:
            reference = output
        results[name] = {"seconds_single_run": elapsed, "matches_reference": output == reference, "result_container_bytes_approx": deep_size(output)}
    return results


if __name__ == "__main__":
    print(json.dumps(run(), indent=2, sort_keys=True))

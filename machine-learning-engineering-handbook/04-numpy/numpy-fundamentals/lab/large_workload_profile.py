"""One-pass synthetic grouped aggregation and resident-array footprint comparison."""
import json
import time
import numpy as np


def run(rows=200_000):
    if not isinstance(rows, int) or rows < 1_000:
        raise ValueError("rows must be an integer >= 1000")
    rng = np.random.default_rng(2026)
    groups = rng.integers(0, 128, size=rows, dtype=np.int32)
    values = rng.normal(size=(rows, 4)).astype(np.float64)
    results = {"rows": rows, "groups": 128, "value_columns": 4, "numpy_version": np.__version__}
    results["numpy_input_bytes"] = int(groups.nbytes + values.nbytes)
    start = time.perf_counter()
    numpy_result = np.stack([np.bincount(groups, weights=values[:, column], minlength=128) for column in range(4)], axis=1)
    results["numpy_group_sum_seconds"] = time.perf_counter() - start
    results["numpy_result_bytes"] = int(numpy_result.nbytes)

    try:
        import pandas as pd
        start = time.perf_counter()
        frame = pd.DataFrame({"group": groups, **{f"v{i}": values[:, i] for i in range(values.shape[1])}})
        built = time.perf_counter() - start
        start = time.perf_counter()
        pandas_result = frame.groupby("group", sort=True)[[f"v{i}" for i in range(4)]].sum().reindex(range(128), fill_value=0).to_numpy()
        elapsed = time.perf_counter() - start
        results.update({"pandas_version": pd.__version__, "pandas_frame_bytes": int(frame.memory_usage(index=True, deep=True).sum()), "pandas_build_seconds": built, "pandas_group_sum_seconds": elapsed, "pandas_matches_numpy": bool(np.allclose(pandas_result, numpy_result, atol=1e-9))})
    except ImportError:
        results["pandas"] = "unavailable"

    try:
        import polars as pl
        start = time.perf_counter()
        frame = pl.DataFrame({"group": groups, **{f"v{i}": values[:, i] for i in range(values.shape[1])}})
        built = time.perf_counter() - start
        start = time.perf_counter()
        result_frame = frame.group_by("group").agg([pl.col(f"v{i}").sum() for i in range(4)]).sort("group")
        polars_result = result_frame.select([f"v{i}" for i in range(4)]).to_numpy()
        elapsed = time.perf_counter() - start
        results.update({"polars_version": pl.__version__, "polars_frame_bytes": int(frame.estimated_size()), "polars_build_seconds": built, "polars_group_sum_seconds": elapsed, "polars_matches_numpy": bool(np.allclose(polars_result, numpy_result, atol=1e-9))})
    except ImportError:
        results["polars"] = "unavailable"
    return results


if __name__ == "__main__":
    print(json.dumps(run(), indent=2, sort_keys=True))

"""Compact quality diagnostics for a pandas fixture."""

import pandas as pd


def profile(frame: pd.DataFrame, *, key: str) -> dict:
    if key not in frame.columns:
        raise ValueError("key column is required")
    numeric = frame.select_dtypes(include="number")
    ranges = {column: (float(numeric[column].min()), float(numeric[column].max()))
              for column in numeric.columns if numeric[column].notna().any()}
    return {
        "rows": int(len(frame)),
        "duplicate_keys": int(frame[key].duplicated().sum()),
        "missing": {column: int(count) for column, count in frame.isna().sum().items()},
        "numeric_ranges": ranges,
    }

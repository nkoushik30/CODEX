"""Polars lazy tabular pipeline; requires the course-pinned Polars dependency."""

import polars as pl


def totals_by_user(frame: pl.DataFrame) -> pl.DataFrame:
    required = {"event_id", "user_id", "amount"}
    missing = required - set(frame.columns)
    if missing:
        raise ValueError(f"missing columns: {sorted(missing)}")
    if frame.get_column("event_id").n_unique() != frame.height:
        raise ValueError("event_id must be unique")
    plan = (
        frame.lazy()
        .select("event_id", "user_id", "amount")
        .filter(pl.col("amount").is_not_null() & (pl.col("amount") >= 0))
        .group_by("user_id")
        .agg(pl.col("amount").sum().alias("total_amount"))
        .sort("user_id")
    )
    return plan.collect()

"""Schema and alignment helpers for small tabular ML examples."""

import pandas as pd


def validate_events(frame: pd.DataFrame) -> pd.DataFrame:
    required = {"event_id", "user_id", "amount"}
    missing = required - set(frame.columns)
    if missing:
        raise ValueError(f"missing columns: {sorted(missing)}")
    if frame["event_id"].isna().any() or frame["event_id"].duplicated().any():
        raise ValueError("event_id must be present and unique")
    if frame["amount"].isna().any() or (frame["amount"] < 0).any():
        raise ValueError("amount must be present and non-negative")
    return frame.loc[:, ["event_id", "user_id", "amount"]].copy()


def user_totals(frame: pd.DataFrame) -> pd.DataFrame:
    clean = validate_events(frame)
    return clean.groupby("user_id", dropna=False, as_index=False)["amount"].sum()


def attach_segments(events: pd.DataFrame, users: pd.DataFrame) -> pd.DataFrame:
    if users["user_id"].isna().any() or users["user_id"].duplicated().any():
        raise ValueError("users.user_id must be present and unique")
    return validate_events(events).merge(users, on="user_id", how="left", validate="many_to_one")

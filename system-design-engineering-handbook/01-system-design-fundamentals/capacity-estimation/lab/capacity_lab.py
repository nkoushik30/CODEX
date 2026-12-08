"""A deterministic first-pass capacity envelope for a synthetic service."""
from __future__ import annotations

import json
from fractions import Fraction
from math import ceil

DAY_SECONDS = 86_400


def usage(*, mau: int, dau: int, sessions_per_user: int, session_seconds: int,
          requests_per_session: int, peak_multiplier: Fraction, read_share: Fraction) -> dict:
    if not 0 <= dau <= mau:
        raise ValueError("DAU must be between zero and MAU")
    if min(sessions_per_user, session_seconds, requests_per_session) < 0:
        raise ValueError("session assumptions must be nonnegative")
    if peak_multiplier < 1 or not 0 <= read_share <= 1:
        raise ValueError("invalid peak multiplier or read share")

    sessions_per_day = dau * sessions_per_user
    requests_per_day = sessions_per_day * requests_per_session
    average_rps = Fraction(requests_per_day, DAY_SECONDS)
    peak_rps = average_rps * peak_multiplier
    return {
        "sessions_per_day": sessions_per_day,
        "requests_per_day": requests_per_day,
        "average_concurrent_sessions": Fraction(sessions_per_day * session_seconds, DAY_SECONDS),
        "average_rps": average_rps,
        "average_write_rps": average_rps * (1 - read_share),
        "peak_rps": peak_rps,
        "peak_read_rps": peak_rps * read_share,
        "peak_write_rps": peak_rps * (1 - read_share),
    }


def retention(*, append_per_second: Fraction, bytes_per_append: int, days: int,
              index_fraction: Fraction, copies: int) -> dict:
    if append_per_second < 0 or bytes_per_append < 0 or days < 0 or index_fraction < 0 or copies < 1:
        raise ValueError("invalid retention inputs")
    records = append_per_second * DAY_SECONDS * days
    logical = records * bytes_per_append
    return {
        "records": records,
        "logical_bytes": logical,
        "indexed_replica_bytes": ceil(logical * (1 + index_fraction) * copies),
    }


def capacity_units(*, demand: Fraction, reference_rate_per_unit: Fraction,
                   target_utilization: Fraction, unavailable_units: int = 0) -> int:
    if demand < 0 or reference_rate_per_unit <= 0 or not 0 < target_utilization <= 1 or unavailable_units < 0:
        raise ValueError("invalid capacity assumptions")
    return ceil(demand / (reference_rate_per_unit * target_utilization)) + unavailable_units


def demo() -> dict:
    traffic = usage(mau=120_000, dau=36_000, sessions_per_user=2, session_seconds=360,
                    requests_per_session=12, peak_multiplier=Fraction(5), read_share=Fraction(4, 5))
    storage = retention(append_per_second=traffic["average_write_rps"], bytes_per_append=1000,
                        days=30, index_fraction=Fraction(1, 4), copies=3)
    lookup_hit = Fraction(3, 4)
    origin_peak = traffic["peak_write_rps"] + traffic["peak_read_rps"] * (1 - lookup_hit)
    forecast_origin_peak = origin_peak * Fraction(6, 5) ** 2
    usable_units = capacity_units(demand=forecast_origin_peak, reference_rate_per_unit=Fraction(12),
                                  target_utilization=Fraction(7, 10))
    configured_units = usable_units + 1
    return {
        "traffic": traffic,
        "storage": storage,
        "network": {
            "peak_ingress_bytes_per_second": traffic["peak_rps"] * 500,
            "peak_egress_bytes_per_second": traffic["peak_rps"] * 2000,
        },
        "cache": {
            "bytes_before_headroom": 60_000 * (512 + 128),
            "origin_peak_rps": origin_peak,
        },
        "compute": {
            "forecast_origin_peak_rps": forecast_origin_peak,
            "usable_units": usable_units,
            "configured_units_for_one_unavailable": configured_units,
        },
        "connections": {
            "modeled_mean_in_use_at_projected_peak": forecast_origin_peak * Fraction(8, 100),
            "max_configured_pools": configured_units * 3,
        },
    }


if __name__ == "__main__":
    print(json.dumps(demo(), default=str, indent=2))

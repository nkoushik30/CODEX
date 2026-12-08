"""Teaching example for strict numeric conversion and branching on row kind."""
from __future__ import annotations

import json
import math
import re
from collections.abc import Iterable
from dataclasses import asdict, dataclass
from decimal import Decimal

MAX_MAGNITUDE = 1_000_000
DECIMAL_TEXT = re.compile(r"[+-]?[0-9]{1,7}(?:\.[0-9]{1,4})?")


class InvalidValue(ValueError):
    """A value does not match the documented input contract."""


def numeric_feature(value: object) -> float:
    """Accept built-in numbers or bounded plain ASCII decimal strings."""
    if type(value) is str:
        if len(value) > 13 or DECIMAL_TEXT.fullmatch(value) is None:
            raise InvalidValue("invalid_decimal_text")
        exact = Decimal(value)
        if abs(exact) > MAX_MAGNITUDE:
            raise InvalidValue("out_of_range")
        return float(exact)
    if type(value) is int:
        if abs(value) > MAX_MAGNITUDE:
            raise InvalidValue("out_of_range")
        return float(value)
    if type(value) is float:
        if not math.isfinite(value):
            raise InvalidValue("not_finite")
        if abs(value) > MAX_MAGNITUDE:
            raise InvalidValue("out_of_range")
        return value
    raise InvalidValue("invalid_type")


@dataclass(frozen=True)
class Rejection:
    row: int
    code: str


@dataclass(frozen=True)
class Batch:
    samples: tuple[float, ...]
    skipped_heartbeats: int
    rejected: tuple[Rejection, ...]


def classify(records: Iterable[object]) -> Batch:
    samples: list[float] = []
    skipped = 0
    rejected: list[Rejection] = []
    for row, record in enumerate(records, start=1):
        if type(record) is not dict:
            rejected.append(Rejection(row, "invalid_row"))
            continue
        kind = record.get("kind")
        if type(kind) is not str:
            rejected.append(Rejection(row, "unsupported_kind"))
            continue
        match kind:
            case "heartbeat" if set(record) == {"kind"}:
                skipped += 1
            case "measurement" if set(record) == {"kind", "value"}:
                try:
                    samples.append(numeric_feature(record["value"]))
                except InvalidValue as failure:
                    rejected.append(Rejection(row, str(failure)))
            case "heartbeat" | "measurement":
                rejected.append(Rejection(row, "invalid_fields"))
            case _:
                rejected.append(Rejection(row, "unsupported_kind"))
    return Batch(tuple(samples), skipped, tuple(rejected))


def demo() -> Batch:
    return classify([
        {"kind": "measurement", "value": "12.50"},
        {"kind": "heartbeat"},
        {"kind": "measurement", "value": 0},
        {"kind": "measurement", "value": False},
        {"kind": "measurement", "value": float("nan")},
    ])


if __name__ == "__main__":
    print(json.dumps(asdict(demo()), allow_nan=False, sort_keys=True))

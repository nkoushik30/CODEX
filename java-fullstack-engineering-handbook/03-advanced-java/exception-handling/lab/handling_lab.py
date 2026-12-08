"""Exception translation and resource cleanup with synthetic records."""
from __future__ import annotations

from dataclasses import dataclass


class RowError(ValueError):
    def __init__(self, row: int, reason: str) -> None:
        super().__init__(f"row {row}: {reason}")
        self.row = row
        self.reason = reason


def parse_row(text: str, row: int) -> tuple[str, int]:
    try:
        label, raw = text.split("=", maxsplit=1)
        value = int(raw)
    except (ValueError, TypeError) as failure:
        raise RowError(row, "expected label=integer") from failure
    if not label.isidentifier() or not 0 <= value <= 1_000_000:
        raise RowError(row, "outside accepted row contract")
    return label, value


def total_rows(lines: list[str]) -> int:
    total = 0
    for number, line in enumerate(lines, start=1):
        label, value = parse_row(line, number)
        total += value
    return total


@dataclass(frozen=True)
class ImportOutcome:
    accepted: int
    total: int
    status: int
    message: str


def run(lines: list[str]) -> ImportOutcome:
    try:
        return ImportOutcome(len(lines), total_rows(lines), 0, "accepted")
    except RowError as failure:
        return ImportOutcome(failure.row - 1, 0, 2, str(failure))


if __name__ == "__main__":
    print(run(["temperature=18", "humidity=50"]))

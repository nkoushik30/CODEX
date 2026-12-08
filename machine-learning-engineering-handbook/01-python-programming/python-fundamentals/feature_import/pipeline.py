"""Read validated UTF-8 JSON Lines and publish a complete output file."""
from __future__ import annotations

import json
import os
import re
from pathlib import Path
from tempfile import NamedTemporaryFile
from typing import TextIO

from .errors import RecordError

MAX_LINE = 4_096
MAX_RECORDS = 10_000
SAMPLE_ID = re.compile(r"[A-Z][A-Z0-9_-]{0,23}")


class _DuplicateKey(ValueError):
    pass


def _unique_fields(pairs: list[tuple[str, object]]) -> dict[str, object]:
    table: dict[str, object] = {}
    for key, value in pairs:
        if key in table:
            raise _DuplicateKey
        table[key] = value
    return table


def _decode_row(line: str, row: int) -> dict[str, object]:
    try:
        record = json.loads(line, object_pairs_hook=_unique_fields)
    except _DuplicateKey as failure:
        raise RecordError(row, "duplicate_field") from failure
    except (ValueError, RecursionError) as failure:
        raise RecordError(row, "invalid_json") from failure
    if type(record) is not dict or record.keys() != {"id", "value"}:
        raise RecordError(row, "invalid_fields")
    sample_id, value = record["id"], record["value"]
    if type(sample_id) is not str or not SAMPLE_ID.fullmatch(sample_id):
        raise RecordError(row, "invalid_id")
    if type(value) not in (int, float) or not -1_000_000 <= value <= 1_000_000:
        raise RecordError(row, "invalid_value")
    return {"id": sample_id, "value": float(value)}


def _copy_valid_rows(source: TextIO, output: TextIO) -> int:
    count = 0
    while line := source.readline(MAX_LINE + 2):
        row = count + 1
        if row > MAX_RECORDS:
            raise RecordError(row, "record_limit")
        if len(line.removesuffix("\n")) > MAX_LINE:
            raise RecordError(row, "line_limit")
        record = _decode_row(line, row)
        output.write(json.dumps(record, allow_nan=False, separators=(",", ":")) + "\n")
        count += 1
    return count


def publish(source: Path, destination: Path) -> int:
    """Publish after complete validation. Both paths are controlled by the local caller."""
    if source.resolve() == destination.resolve() or (destination.exists() and source.samefile(destination)):
        raise ValueError("input and output must be distinct files")
    temporary: Path | None = None
    try:
        with source.open("r", encoding="utf-8", errors="strict", newline=None) as input_file:
            with NamedTemporaryFile(mode="w", encoding="utf-8", newline="\n", dir=destination.parent,
                                    prefix=".features-", suffix=".tmp", delete=False) as output_file:
                temporary = Path(output_file.name)
                count = _copy_valid_rows(input_file, output_file)
        os.replace(temporary, destination)
        temporary = None
        return count
    finally:
        if temporary is not None:
            temporary.unlink(missing_ok=True)

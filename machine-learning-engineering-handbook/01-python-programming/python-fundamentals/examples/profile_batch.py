"""Profile a local, synthetic JSON Lines sensor batch with bounded memory."""

import argparse
import json
import sys
from collections.abc import Iterable, Iterator
from dataclasses import asdict, dataclass
from pathlib import Path

MAX_LINE_BYTES = 16_384
MAX_LATENCY_MS = 1_000_000


class BatchFormatError(ValueError):
    """A record violates the documented batch contract."""


@dataclass(frozen=True)
class Profile:
    count: int
    minimum_ms: int | None
    maximum_ms: int | None
    mean_ms: float | None


def unique_object(pairs: list[tuple[str, object]]) -> dict[str, object]:
    fields: dict[str, object] = {}
    for key, value in pairs:
        if key in fields:
            raise ValueError("duplicate object key")
        fields[key] = value
    return fields


def read_latencies(path: Path) -> Iterator[int]:
    with path.open("rb") as source:
        line_number = 0
        while line := source.readline(MAX_LINE_BYTES + 1):
            line_number += 1
            if len(line) > MAX_LINE_BYTES:
                raise BatchFormatError(f"line {line_number}: record exceeds byte limit")
            if not line.strip():
                continue
            try:
                record = json.loads(line.decode("utf-8"), object_pairs_hook=unique_object)
            except (UnicodeDecodeError, ValueError, RecursionError) as exc:
                raise BatchFormatError(f"line {line_number}: invalid UTF-8 or JSON") from exc
            if not isinstance(record, dict) or record.keys() != {"latency_ms"}:
                raise BatchFormatError(f"line {line_number}: expected exactly latency_ms")
            latency = record["latency_ms"]
            if type(latency) is not int or not 0 <= latency <= MAX_LATENCY_MS:
                raise BatchFormatError(f"line {line_number}: latency_ms must be an integer in range")
            yield latency


def profile_values(values: Iterable[int]) -> Profile:
    count = total = 0
    minimum = maximum = None
    for value in values:
        count += 1
        total += value
        minimum = value if minimum is None else min(minimum, value)
        maximum = value if maximum is None else max(maximum, value)
    return Profile(count, minimum, maximum, total / count if count else None)


def main(argv: list[str] | None = None) -> int:
    parser = argparse.ArgumentParser(description=__doc__)
    parser.add_argument("path", type=Path, help="local UTF-8 JSON Lines input")
    args = parser.parse_args(argv)
    try:
        profile = profile_values(read_latencies(args.path))
    except BatchFormatError as exc:
        print(f"Invalid batch: {exc}", file=sys.stderr)
        return 1
    except OSError:
        print("Could not read batch file", file=sys.stderr)
        return 1
    print(json.dumps(asdict(profile), sort_keys=True))
    return 0


if __name__ == "__main__":
    raise SystemExit(main())

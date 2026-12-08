"""Read and validate JSON Lines records for a local learning exercise."""
from __future__ import annotations

import argparse
import json
from pathlib import Path
from typing import Iterator, TypedDict


class Record(TypedDict):
    id: str
    text: str


def read_records(path: Path, *, max_line_chars: int = 1_000_000) -> Iterator[Record]:
    """Yield validated {id, text} objects; reject malformed or oversized input."""
    with path.open("r", encoding="utf-8") as stream:
        for line_number, line in enumerate(stream, start=1):
            if len(line) > max_line_chars:
                raise ValueError(f"line {line_number}: line exceeds configured limit")
            if not line.strip():
                continue
            try:
                item = json.loads(line)
            except json.JSONDecodeError as exc:
                raise ValueError(f"line {line_number}: invalid JSON") from exc
            if not isinstance(item, dict):
                raise ValueError(f"line {line_number}: expected an object")
            record_id, text = item.get("id"), item.get("text")
            if not isinstance(record_id, str) or not record_id:
                raise ValueError(f"line {line_number}: id must be a non-empty string")
            if not isinstance(text, str):
                raise ValueError(f"line {line_number}: text must be a string")
            yield {"id": record_id, "text": text}


def main() -> int:
    parser = argparse.ArgumentParser(description=__doc__)
    parser.add_argument("path", type=Path, help="UTF-8 JSON Lines input")
    args = parser.parse_args()
    try:
        for record in read_records(args.path):
            print(json.dumps(record, ensure_ascii=False))
    except (OSError, ValueError) as exc:
        parser.error(str(exc))
    return 0


if __name__ == "__main__":
    raise SystemExit(main())

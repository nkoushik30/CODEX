"""Usage: python -m feature_import SOURCE.jsonl DESTINATION.jsonl"""

import sys
from pathlib import Path
from typing import TextIO

from .errors import RecordError
from .pipeline import publish


def run(args: list[str], out: TextIO, err: TextIO) -> int:
    if len(args) != 2:
        print("Usage: python -m feature_import SOURCE.jsonl DESTINATION.jsonl", file=err)
        return 2
    try:
        count = publish(Path(args[0]), Path(args[1]))
    except RecordError as failure:
        print(failure, file=err)
        return 2
    except UnicodeDecodeError:
        print("Unable to decode source as UTF-8", file=err)
        return 1
    except OSError:
        print("Unable to read or publish file", file=err)
        return 1
    except ValueError:
        print("Invalid input or output path", file=err)
        return 2
    print(f"published={count}", file=out)
    return 0


if __name__ == "__main__":
    raise SystemExit(run(sys.argv[1:], sys.stdout, sys.stderr))

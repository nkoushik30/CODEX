"""Show line-level differences between two text configuration snapshots."""
import difflib
from pathlib import Path

before = Path("baseline.conf").read_text(encoding="utf-8").splitlines()
after = Path("current.conf").read_text(encoding="utf-8").splitlines()
for line in difflib.unified_diff(before, after, fromfile="baseline", tofile="current", lineterm=""):
    print(line)

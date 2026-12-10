"""Flag broadly writable files in a chosen, owned training directory (POSIX)."""
import os
import stat
from pathlib import Path

root = Path("./sample-evidence").resolve()
if not root.is_dir():
    raise SystemExit("Choose an existing lab directory first")
for path in root.rglob("*"):
    try:
        mode = path.stat(follow_symlinks=False).st_mode
    except OSError as exc:
        print(f"Could not inspect {path.relative_to(root)}: {exc}")
        continue
    if stat.S_ISREG(mode) and mode & (stat.S_IWGRP | stat.S_IWOTH):
        print(f"Review broad write permission: {path.relative_to(root)}")

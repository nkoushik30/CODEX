"""Create a SHA-256 inventory of regular files under an explicitly chosen lab folder."""
import hashlib
from pathlib import Path

root = Path("./sample-evidence").resolve()
if not root.is_dir():
    raise SystemExit("Choose an existing lab evidence directory first")
for path in sorted(p for p in root.rglob("*") if p.is_file()):
    digest = hashlib.sha256()
    with path.open("rb") as source:
        for block in iter(lambda: source.read(1024 * 1024), b""):
            digest.update(block)
    print(f"{digest.hexdigest()}  {path.relative_to(root)}")

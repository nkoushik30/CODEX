#!/usr/bin/env bash
set -euo pipefail
cd "$(dirname "${BASH_SOURCE[0]}")"
python - <<'PY'
from pathlib import Path
s=Path('application-prod.yml').read_text()
for required in ('shutdown: graceful','${DB_URL}','${DB_PASSWORD}','health,info,metrics','probes:'):
    assert required in s, required
assert 'password: secret' not in s
print('Spring Boot configuration checks passed: 5')
PY

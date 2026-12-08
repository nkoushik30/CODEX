#!/usr/bin/env bash
set -euo pipefail
cd "$(dirname "${BASH_SOURCE[0]}")"
python - <<'PY'
from pathlib import Path
import xml.etree.ElementTree as ET
root = ET.parse('web.xml').getroot()
assert root.attrib['version'] == '6.0'
assert 'http-only>true' in Path('web.xml').read_text()
jsp = Path('profile.jsp').read_text()
assert '<c:out value="${profile.displayName}" />' in jsp
assert '<%= ' not in jsp
print('servlet/JSP static checks passed: 3')
PY

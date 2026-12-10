#!/usr/bin/env python3
"""Render per-topic progress without promoting catalog rows to completed lessons."""
from pathlib import Path
from collections import Counter
import json
root=Path(__file__).resolve().parents[1]
rows=json.loads((root/'coverage.json').read_text())['coverage']
text=['# Topic Coverage Matrix','', 'Every row traces a minimum topic in [the original brief](ORIGINAL_BRIEF.md). `Catalogued` is only a recorded requirement. Linked content may have historical passing checks or explicitly skipped validation. The user waived all further execution on2026-12-10; new lesson-and-code-present-validation-skipped rows record generation without claiming a pass. No row is marked fully complete merely because a chapter folder or code file exists.','', '## Chapters','', '| Chapter | Required topic entries | Linked lesson entries | Fully complete |','|---|---:|---:|---:|']
for chapter in range(27):
 subset=[r for r in rows if r['chapter']==chapter];path=subset[0]['chapter_path'];name=path.split('/')[0]
 text.append(f"| [{name}]({path}) | {len(subset)} | {sum(bool(r['lesson']) for r in subset)} | {sum(r['status']=='complete' for r in subset)} |")
text+=['','## Per-topic ledger','','| Topic ID | Requirement | Current instruction | Evidence state / remaining work |','|---|---|---|---|']
for row in rows:
 lesson=f"[Lesson]({row['lesson']})" if row['lesson'] else f"[Chapter catalog]({row['chapter_path']})"
 gaps='; '.join(row['gaps'])
 text.append(f"| {row['topic_id']} | {row['topic']} | {lesson} | {row['status']}; {gaps} |")
text+=['',f"Total: {len(rows)} distinct required topic entries. Machine-readable source: [coverage.json](coverage.json). Generate this view with `python3 DSA/scripts/update_coverage_matrix.py`. The [validation report](VALIDATION_REPORT.md) records actual commands/results."]
(root/'TOPIC_COVERAGE_MATRIX.md').write_text('\n'.join(text)+'\n')
print(dict(Counter(r['status'] for r in rows)))

#!/usr/bin/env python3
"""Check files, anchors and curriculum data. Counts do not prove educational completeness."""
from collections import Counter
from pathlib import Path
from urllib.parse import unquote, urlsplit
import json
import re
import sys
root=Path(__file__).resolve().parents[1]
markdown=list(root.rglob('*.md'))
errors=[];links=0;anchors_checked=0
content={p:re.sub(r'```.*?```','',p.read_text(),flags=re.S) for p in markdown}
heading_ids={}
for path,text in content.items():
    seen=Counter();ids=set()
    for heading in re.findall(r'^#{1,6}\s+(.+?)\s*#*$',text,re.M):
        # Approximate GitHub heading slugs for the plain headings used here.
        name=re.sub(r'[^\w\- ]','',heading.lower()).replace(' ','-')
        slug=name if seen[name]==0 else name+'-'+str(seen[name]);seen[name]+=1;ids.add(slug)
    heading_ids[path]=ids
external=set()
for file,text in content.items():
    if file.name=='ORIGINAL_BRIEF.md':continue
    for raw in re.findall(r'!?\[[^\]]*\]\(([^)]+)\)',text):
        target=raw.strip().split(' "',1)[0].strip('<>');parts=urlsplit(target)
        if parts.scheme:
            if parts.scheme in ('http','https'):external.add(target)
            continue
        resolved=(file.parent/unquote(parts.path)).resolve() if parts.path else file
        links+=1
        if not resolved.exists():errors.append(f'{file.relative_to(root)} -> {target}');continue
        if parts.fragment and resolved.suffix=='.md':
            anchors_checked+=1
            if unquote(parts.fragment) not in heading_ids.get(resolved,set()):errors.append(f'missing heading: {file.relative_to(root)} -> {target}')
chapters=sorted(p for p in root.iterdir() if p.is_dir() and re.match(r'^\d\d-',p.name))
if [int(p.name[:2]) for p in chapters]!=list(range(27)):errors.append('chapter sequence must be 00 through 26')
problems=json.loads((root/'problems.json').read_text())['problems'];ids=[p['id'] for p in problems]
if len(ids)!=len(set(ids)):errors.append('duplicate problem IDs')
for problem in problems:
    if problem['difficulty'] not in ('Easy','Medium','Hard'):errors.append('invalid difficulty '+str(problem['id']))
    if not problem['url'].startswith('https://leetcode.com/problems/'):errors.append('invalid canonical URL '+str(problem['id']))
    for field in ('lesson','solution'):
        if problem.get(field) and not (root/problem[field]).is_file():errors.append(f"problem {problem['id']} missing {field}")
    if not 1<=problem['study_day']<=120:errors.append('invalid study day '+str(problem['id']))
    if problem.get('verified') and not problem.get('official_verification_receipt'):errors.append('official verification claim lacks receipt '+str(problem['id']))
coverage=json.loads((root/'coverage.json').read_text())['coverage']
if len(coverage)!=677 or len({x['topic_id'] for x in coverage})!=677:errors.append('expected 677 distinct required entries')
for entry in coverage:
    if entry.get('lesson') and not (root/entry['lesson']).exists():errors.append('missing coverage lesson '+entry['topic_id'])
schedule=(root/'STUDY_SCHEDULE.md').read_text()
if [int(x) for x in re.findall(r'^## Day (\d+) —',schedule,re.M)]!=list(range(1,121)):errors.append('expected all 120 daily schedule headings')
for duration in (30,60,90):
    plan=root/'schedules'/f'{duration}-days.md'
    if not plan.exists():errors.append(f'missing {duration}-day schedule');continue
    heading_numbers=[int(x) for x in re.findall(r'^## Day (\d+) —',plan.read_text(),re.M)]
    if heading_numbers!=list(range(1,duration+1)):errors.append(f'incomplete {duration}-day schedule headings')
report={'chapters':len(chapters),'readmes':sum(p.name=='README.md' for p in markdown),
 'java_sources_including_tests_wrappers':len(list(root.rglob('*.java'))),
 'mermaid_blocks':sum(p.read_text().count('```mermaid') for p in markdown if p.name!='ORIGINAL_BRIEF.md'),
 'unique_problems':len(set(ids)), 'reported_difficulty_counts':dict(Counter(p['difficulty'] for p in problems)),
 'officially_verified_problems':sum(bool(p.get('verified')) for p in problems),
 'relative_targets_checked':links,'heading_fragments_checked':anchors_checked,'external_markdown_urls_not_live_verified_by_this_script':len(external),
 'required_topics':len(coverage),'coverage_status_counts':dict(Counter(c['status'] for c in coverage)),
 'errors':len(errors)}
print(json.dumps(report,indent=2))
for error in errors:print(error,file=sys.stderr)
sys.exit(bool(errors))

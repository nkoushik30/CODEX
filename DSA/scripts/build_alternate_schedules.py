#!/usr/bin/env python3
"""Generate honest shorter schedules from the existing candidate problem index."""
from pathlib import Path
from math import ceil
import json
root=Path(__file__).resolve().parents[1]
problems=json.loads((root/'problems.json').read_text())['problems']
chapters={int(p.name[:2]):p for p in root.iterdir() if p.is_dir() and p.name[:2].isdigit()}
coverage=json.loads((root/'coverage.json').read_text())['coverage']
blocks=[(1,10,[0,1,2]),(11,20,[3,4,5,6]),(21,30,[7,8]),(31,40,[9,10,11,12]),(41,55,[13,14,15]),(56,65,[16,17]),(66,80,[18]),(81,100,[19]),(101,110,[20,21,22]),(111,115,[23,24]),(116,120,[25,26])]
for length,target,name in [(30,100,'crash course'),(60,200,'intensive preparation'),(90,300,'balanced preparation')]:
    selected=sorted(problems,key=lambda p:p['curation_rank'])[:target]
    days={d:[] for d in range(1,length+1)}
    for row in sorted(selected,key=lambda r:(r['chapter'],r['curation_rank'])):
        first,last,_=next(b for b in blocks if row['chapter'] in b[2]);start=max(1,ceil(first*length/120));end=max(start,ceil(last*length/120))
        options=[d for d in range(start,end+1) if len(days[d])<4]
        if not options:options=[d for d in days if len(days[d])<4]
        day=min(options,key=lambda d:(len(days[d]),abs(d-(start+end)/2),d));days[day].append(row)
    output=[f'# {length}-Day {name.title()}','',f'This plan selects **{target} unique candidates** from the [same central index](../PROBLEM_INDEX.md), reusing existing lessons and code. It is a shorter selection, not a claim that all advanced material can be mastered in {length} days. The reported problem metadata comes from pinned secondary sources; official title/difficulty/access checks remain pending. A currently uncompleted lesson stays uncompleted regardless of its calendar entry.','',
    'Budget 3–4 hours daily: 45 minutes theory, 20 minutes trace, 40 minutes implementation, 90 minutes attempts/reattempts, 15 minutes revision. Treat linked problems as a 2–4 item queue; for a hard item, one deep attempt plus a review may consume the practice block. Carry unfinished items into the weekly catch-up block. Do not automatically mark learner progress.','']
    for day in days:
        approximate=max(1,min(120,round(day*120/length)))
        _,_,phase=next(b for b in blocks if b[0]<=approximate<=b[1])
        assignments=days[day].copy()
        if len(assignments)<2:
            candidates=[r for d,rs in days.items() if d<day for r in rs]
            for candidate in candidates:
                if candidate not in assignments:assignments.append(candidate)
                if len(assignments)>=2:break
        if len(assignments)<2:
            for candidate in selected:
                if candidate not in assignments:assignments.append(candidate)
                if len(assignments)>=2:break
        assert 2<=len(assignments)<=4
        actual=sorted(set(phase+[r['chapter'] for r in assignments]))
        lessons=', '.join(f'[{chapters[n].name[3:].replace("-"," ")}]({"../"+chapters[n].name}/README.md)' for n in actual)
        topic_pool=[r for r in coverage if r['chapter'] in phase]
        topic=topic_pool[(day-1)%len(topic_pool)]
        output += [f'## Day {day} — '+lessons,'',f"Understand **{topic['topic']}**; read the linked chapter, draw its changing state, and implement the relevant operation with a normal and boundary test. Explain the invariant and derive time/auxiliary-space cost. Use [the coverage ledger](../TOPIC_COVERAGE_MATRIX.md) to find the exact lesson or its outstanding authoring status.",'',
        '| Candidate problem | Reported difficulty* | Topic signals | Attempt state |','|---|---|---|---|']
        for row in assignments:output.append(f"| [{row['id']}. {row['title']}]({row['url']}) | {row['difficulty']} | {', '.join(row['topics'])} | Not Started |")
        due=[day-gap for gap in (1,3,7,14,30) if day>gap]
        output+=['','Revision: '+(', '.join(f'day {d} notes/problems' for d in due) if due else 'write initial expectations and mistake journal')+'. First-attempt assignment is distinct from a review link: repeated review does not increase unique counts.','',
        'Expected outcome and completion: reproduce one correct method and trace without notes, explain an edge case, attempt the queue within available time, and set your own progress state honestly. Estimated time: 3–4 hours.']
        if day%7==0:output+=['','Weekly assessment: use 45 minutes of the practice block for a timed mixed problem, reattempt two earlier errors, list the weakest pattern and use the implementation block for catch-up. Measure independent versus hinted solves; schedule the next revision before moving on.']
        output+=['']
    assigned_ids=[r['id'] for rows in days.values() for r in rows]
    assert len(assigned_ids)==len(set(assigned_ids))==target
    output+=['## Optional extension','','After the core selection, use Chapters23–24 for specialized competitive-programming topics. Add separate learning time for each advanced algorithm’s proof, implementation and tests; do not compress that work into a promise of entry-level interview mastery. [Full 120-day plan](../STUDY_SCHEDULE.md).']
    (root/'schedules').mkdir(exist_ok=True)
    (root/'schedules'/f'{length}-days.md').write_text('\n'.join(output)+'\n')
    print(f'{length} days: {target} unique first attempts; each day has 2–4 attempt/review links')

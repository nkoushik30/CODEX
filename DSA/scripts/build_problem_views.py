#!/usr/bin/env python3
"""Build a reproducible 400-problem provisional curriculum from attributed metadata.
No external source is promoted to officially verified by this script.
"""
from pathlib import Path
from collections import Counter
import json
root=Path(__file__).resolve().parents[1]
pool=json.loads((root/'research/secondary-problem-pool.json').read_text())['records']
# Interview-priority seed, then deterministic breadth and difficulty fill.
seed=[1,20,21,121,125,226,242,704,733,235,206,169,70,110,338,141,104,53,57,56,15,11,3,424,76,49,238,128,33,153,74,981,150,155,739,84,22,46,78,39,40,79,131,51,2,19,143,23,146,138,144,94,145,102,199,98,230,105,124,236,297,208,211,212,215,347,295,621,973,200,133,207,210,994,127,417,130,684,743,787,1631,1584,1192,547,416,322,300,1143,139,198,213,91,62,64,72,115,97,10,44,312,309,188,518,494,152,5,647,221,279,239,283,26,27,35,34,48,54,59,73,75,88,189,42,560,525,724,303,304,307,315,327,162,875,1011,410,4,31,45,55,134,135,406,435,452,763,90,47,77,216,37,17,140,93,113,437,543,572,101,100,112,116,117,114,129,654,450,173,108,109,99,225,232,394,496,503,901,862,460,203,160,142,148,25,61,234,328,287,202,136,137,260,190,191,268,371,201,231,50,204,172,168,171,89,96,95,120,123,174,354,368,377,403,464,486,375,330,329,332,399,721,778,834,847,943,847]
byid={x['id']:x for x in pool}
selected=[]
for i in seed:
 if i in byid and i not in selected:selected.append(i)
quota={'Easy':100,'Medium':220,'Hard':80}
# Reserve exact distribution while preserving early seed order.
chosen=[];counts=Counter()
for i in selected+sorted(byid):
 x=byid[i]
 if i not in chosen and counts[x['difficulty']]<quota[x['difficulty']]:chosen.append(i);counts[x['difficulty']]+=1
# Keep specific algorithm variants required by authored lessons without changing the quota.
must_keep={96,118,172,204,292,307,29,89,136,137,190,191,201,231,260,268,338,371,421,208,211,212,139,1268,421,312,486,300,673,121,122,123,188,309,714,1143,72,115,44,10,516,132,416,494,322,518,377,509,70,403,62,63,64,120,931,1192,733,200,785,207,210,547,684,743,55,45,134,135,435,78,90,46,47,77,39,40,216,22,131,51,52,37,79,215,347,295,703,253,1167,700,701,450,98,230,938,235,99,108,173,105,106,297,337,834,100,101,112,113,437,572,226,114,236,863,2385,1483,103,199,662,987,111,110,104,543,124,225,232,622,641,542,20,155,496,739,84,85,735,394,150,901,503,206,92,876,141,142,160,21,23,19,25,234,61,143,430,138,148,146,460,707,203,78,344,509,231,90,491,912,147,148,493,164,1122,179,315,215,75,56,448,41,268,704,35,34,33,81,153,154,162,69,74,240,875,1011,410,1552,852,367,303,724,1480,1310,1109,1094,304,560,253,56,238,1314,1292,2536,643,1456,209,992,904,3,567,438,76,713,239,1438,862,560,11,15,18,26,42,80,88,125,141,142,167,287,876,1,15,49,128,146,217,219,380,381,454,525,560,705,706,974,3,5,8,14,20,28,49,76,125,151,187,214,242,344,392,424,443,459,541,647,796,1044,27,75,189,215,217,268,283,48,54,74,240,304,31,41,448,229,986,144,105,114,297,94,98,230,173,99,145,104,543,124,102,107,199,103,787,743,1334,1462,1368,2290,1824,1584,1489,684,198,213,337,740,416,494,322,208,211,212,1268}
for item in sorted(must_keep):
    if item in chosen: continue
    assert item in byid, item
    replace=next(old for old in reversed(chosen) if old not in must_keep and byid[old]['difficulty']==byid[item]['difficulty'])
    chosen[chosen.index(replace)]=item
assert len(chosen)==400,counts
chapters={int(p.name[:2]):p for p in root.iterdir() if p.is_dir() and p.name[:2].isdigit()}
tag_chapters={'Binary Indexed Tree':23,'Segment Tree':23,'Union Find':18,'Graph':18,'Topological Sort':18,'Shortest Path':18,'Minimum Spanning Tree':18,'Trie':20,'Binary Search Tree':14,'Binary Tree':13,'Tree':13,'Linked List':10,'Monotonic Stack':11,'Stack':11,'Monotonic Queue':12,'Queue':12,'Heap (Priority Queue)':15,'Backtracking':16,'Dynamic Programming':19,'Bit Manipulation':21,'Math':22,'Number Theory':22,'Geometry':24,'Sliding Window':5,'Two Pointers':4,'Prefix Sum':6,'Binary Search':7,'Sorting':8,'Greedy':17,'Hash Table':3,'String':2,'Array':1}
# Dedicated instruction is linked only where an authored lesson actually exists.
authored_groups={
 '02-strings/01-java-text/README.md':[344,541],
 '02-strings/02-frequency-order/README.md':[49,125,242],
 '02-strings/03-sequences-transformations/README.md':[14,151,392,796],
 '02-strings/04-parsing-framing/README.md':[8,20,443],
 '02-strings/05-sliding-windows/README.md':[3,76,424],
 '02-strings/06-prefix-kmp/README.md':[28,214,459],
 '02-strings/08-hashing-rabin-karp/README.md':[187,1044],
 '02-strings/09-palindrome-radii/README.md':[5,647],
}
authored_groups.update({
 '03-hashing/01-tables-chaining/README.md':[217,705,706],
 '03-hashing/03-java-keys-order/README.md':[219],
 '03-hashing/04-frequency-complements/README.md':[1,15,454],
 '03-hashing/05-prefix-relations/README.md':[525,560,974],
 '03-hashing/06-anagram-groups/README.md':[49],
 '03-hashing/07-consecutive-runs/README.md':[128],
 '03-hashing/08-hash-designs/README.md':[146,380,381],
})
authored_groups.update({
 '04-two-pointers/01-sorted-sums/README.md':[18,167],
 '04-two-pointers/02-compaction-partition/README.md':[26,80],
 '04-two-pointers/03-palindromes-water/README.md':[11],
 '04-two-pointers/04-sorted-merging/README.md':[88],
 '04-two-pointers/05-fast-slow/README.md':[141,142,876,287],
})
authored_groups.update({
 '05-sliding-window/01-fixed-variable/README.md':[643,209,1456],
 '05-sliding-window/02-distinct-counts/README.md':[992,904],
 '05-sliding-window/03-frequency-windows/README.md':[567,438],
 '05-sliding-window/04-positive-products/README.md':[713],
 '05-sliding-window/05-monotonic-deque/README.md':[239,1438],
 '05-sliding-window/06-failure-signed/README.md':[862],
})
authored_groups.update({
 '06-prefix-range/01-prefix-relations/README.md':[303,724,1480,1310],
 '06-prefix-range/03-difference-updates/README.md':[1109,2536],
 '06-prefix-range/04-two-dimensional-prefix/README.md':[1314,1292],
 '06-prefix-range/06-sweep-line/README.md':[253,1094],
})
authored_groups.update({
 '07-searching/01-bounds-invariants/README.md':[704,35,34],
 '07-searching/02-rotated-arrays/README.md':[33,81,153,154],
 '07-searching/03-peaks-ternary/README.md':[162,852],
 '07-searching/04-answer-greedy/README.md':[1011,1552,875,410],
 '07-searching/05-sqrt-exponential/README.md':[69,367],
})
authored_groups.update({
 '08-sorting/01-elementary-shell/README.md':[147],
 '08-sorting/02-merge-stability/README.md':[148],
 '08-sorting/04-heap-sort/README.md':[912],
 '08-sorting/05-distribution-sorts/README.md':[164,1122],
 '08-sorting/06-order-pair-counts/README.md':[493,315],
 '08-sorting/07-java-selection/README.md':[179],
})
authored_groups.update({
 '09-recursion-divide-conquer/03-arrays-strings/README.md':[344],
 '09-recursion-divide-conquer/04-pick-not-pick/README.md':[78],
})
authored_groups.update({
 '10-linked-lists/01-node-structures/README.md':[707,203],
 '10-linked-lists/02-reversal-cycles/README.md':[206,160],
 '10-linked-lists/03-sorted-merges/README.md':[21,23,148],
 '10-linked-lists/04-rearrangements/README.md':[19,25,234,61,143,92],
 '10-linked-lists/05-topology-copies/README.md':[138,430],
 '10-linked-lists/06-lru/README.md':[146],
 '10-linked-lists/07-lfu/README.md':[460],
})
authored_groups.update({
 '11-stacks/01-stack-contracts/README.md':[],
 '11-stacks/02-delimiters-minimum/README.md':[20,155],
 '11-stacks/03-expressions/README.md':[150],
 '11-stacks/04-monotonic-neighbors/README.md':[496,739,901],
 '11-stacks/05-rectangles/README.md':[84,85],
 '11-stacks/06-simulations-decoding/README.md':[735,394],
})
authored_groups.update({
 '12-queues-deques/01-fifo-representations/README.md':[622],
 '12-queues-deques/02-deques-adapters/README.md':[641,232,225],
 '12-queues-deques/05-breadth-first-frontiers/README.md':[542],
})
authored_groups.update({
 '13-trees/07-bottom-up-metrics/README.md':[104,111,110,543,124],
})
authored_groups.update({
 '13-trees/09-tree-views/README.md':[103,199,987],
 '13-trees/10-positional-width/README.md':[662],
})
authored_groups.update({
 '13-trees/11-tree-paths/README.md':[112,113,437],
 '13-trees/12-tree-relations/README.md':[100,101,572],
 '13-trees/13-tree-transformations/README.md':[226,114],
 '13-trees/14-ancestor-distance-index/README.md':[236,863,2385],
 '13-trees/15-euler-binary-lifting/README.md':[1483],
})
authored_groups.update({
 '13-trees/16-serialization-codec/README.md':[297],
 '13-trees/17-traversal-reconstruction/README.md':[105,106],
 '13-trees/18-tree-dynamic-programming/README.md':[337],
 '13-trees/19-rerooting-distance-sums/README.md':[834],
})
authored_groups.update({
 '14-binary-search-trees/01-search-update/README.md':[700,701,450],
 '14-binary-search-trees/02-order-queries/README.md':[98,230,938,235,173],
 '14-binary-search-trees/03-recovery-balanced-build/README.md':[99,108],
})
authored_groups.update({
 '15-heaps/03-top-k/README.md':[215,347,703],
 '15-heaps/05-two-heap-medians/README.md':[295],
 '15-heaps/06-scheduling-greedy-lazy/README.md':[253,1167],
})
authored_groups.update({
 '16-backtracking/02-subsets-permutations/README.md':[78,90,46,47],
 '16-backtracking/03-combinations-sums/README.md':[77,39,40,216],
 '16-backtracking/04-n-queens/README.md':[51,52],
 '16-backtracking/05-sudoku-csp/README.md':[37],
 '16-backtracking/06-maze-word-search/README.md':[79],
 '16-backtracking/07-string-constructions/README.md':[131,22],
})
authored_groups.update({
 '17-greedy/02-interval-resources/README.md':[435],
 '17-greedy/05-jump-frontiers/README.md':[55,45],
 '17-greedy/06-gas-candy/README.md':[134,135],
})
authored_groups.update({
 '18-graphs/07-components-cycles-coloring/README.md':[547,785],
 '18-graphs/08-topological-order/README.md':[207,210],
 '18-graphs/09-exact-weighted-paths/README.md':[743],
 '18-graphs/10-grid-graphs/README.md':[733,200],
 '18-graphs/12-dsu/README.md':[684],
})
authored_groups.update({'18-graphs/14-bridges-articulation/README.md':[1192]})
authored_groups.update({
 '19-dynamic-programming/04-memo-tabulation/README.md':[509],
 '19-dynamic-programming/05-rolling-stairs/README.md':[70],
 '19-dynamic-programming/06-frog-states/README.md':[403],
 '19-dynamic-programming/07-grid-path-counts/README.md':[62,63],
 '19-dynamic-programming/08-grid-minimum-cost/README.md':[64],
 '19-dynamic-programming/09-triangle-falling/README.md':[120,931],
})
authored_groups.update({
 '19-dynamic-programming/10-subset-partition/README.md':[416],
 '19-dynamic-programming/11-target-sign-counts/README.md':[494],
 '19-dynamic-programming/13-coin-variants/README.md':[322,518,377],
})
authored_groups.update({
 '19-dynamic-programming/15-lcs-substring/README.md':[1143],
 '19-dynamic-programming/16-edit-subsequence-counts/README.md':[72,115],
 '19-dynamic-programming/17-pattern-grammars/README.md':[44,10],
 '19-dynamic-programming/18-palindrome-dp/README.md':[516,132],
})
authored_groups.update({
 '19-dynamic-programming/20-patience-tails/README.md':[300],
 '19-dynamic-programming/21-lis-counts/README.md':[673],
 '19-dynamic-programming/23-stock-transaction-limits/README.md':[121,122,123,188],
 '19-dynamic-programming/24-stock-fee-cooldown/README.md':[309,714],
})
authored_groups.update({
 '19-dynamic-programming/26-burst-balloons/README.md':[312],
 '19-dynamic-programming/30-game-dp/README.md':[486],
})
authored_groups.update({'20-tries/01-counting-trie/README.md': [208, 211], '20-tries/02-map-dictionary-memory/README.md': [1268], '20-tries/03-prefix-word-dp/README.md': [139], '20-tries/04-board-backtracking/README.md': [212], '20-tries/05-binary-xor-ranges/README.md': [421]})
authored_groups.update({'21-bit-manipulation/01-java-word-model/README.md': [190], '21-bit-manipulation/02-set-bit-counts/README.md': [231, 191, 338], '21-bit-manipulation/03-xor-occurrences/README.md': [136, 137, 260, 268], '21-bit-manipulation/05-bitwise-arithmetic/README.md': [371, 29], '21-bit-manipulation/06-prefix-maximum-xor/README.md': [421], '21-bit-manipulation/07-gray-code/README.md': [89], '21-bit-manipulation/08-word-tricks/README.md': [201]})
authored_groups.update({'22-mathematics/02-primes-sieves-factors/README.md': [204], '22-mathematics/05-exact-combinatorics/README.md': [172, 96, 118], '22-mathematics/08-probability-nim-grundy/README.md': [292], '23-advanced-data-structures/02-segment-lazy/README.md': [307]})
authored_lessons={number:path for path,numbers in authored_groups.items() for number in numbers}
records=[]
for rank,i in enumerate(chosen,1):
 row=byid[i].copy();tags=set(row['topics']);chapter=next((n for t,n in tag_chapters.items() if t in tags),1)
 row.update({'curation_rank':rank,'chapter':chapter,'lesson':str(chapters[chapter].relative_to(root))+'/README.md','pattern':', '.join(row['topics']),
 'priority':'Must Do' if rank<=150 else ('Advanced' if row['difficulty']=='Hard' else 'Recommended'),
 'prerequisites':'Chapter 00; '+str(chapters[chapter].relative_to(root)),'solution':None,'study_day':None,'learner_status':'Not Started'})
 if i in authored_lessons:
  row['lesson']=authored_lessons[i]
  # Authored instruction is the canonical curriculum location, even if source tags suggest another chapter.
  folder=authored_lessons[i].split('/')[0]
  row['chapter']=int(folder[:2]);row['prerequisites']='Chapter 00; '+folder
 solution_names=('Solution','Trie','WordDictionary','NumMatrix','NumArray','LRUCache','LFUCache','MyLinkedList','RandomizedSet','MinStack','MyQueue','MyStack','MyCircularQueue','MyCircularDeque','Codec','BSTIterator','MedianFinder','KthLargest')
 solution_candidates=[path for name in solution_names for path in root.glob(f'*/leetcode-solutions/{i}/{name}.java')]
 if solution_candidates:
  canonical_folder=row['lesson'].split('/')[0]
  solution_candidates.sort(key=lambda path:(path.relative_to(root).parts[0]!=canonical_folder,str(path)))
  row['solution']=str(solution_candidates[0].relative_to(root))
 records.append(row)
# Build the requested phase allocation; assign each first attempt near its chapter block.
blocks=[(1,10,[0,1,2]),(11,20,[3,4,5,6]),(21,30,[7,8]),(31,40,[9,10,11,12]),(41,55,[13,14,15]),(56,65,[16,17]),(66,80,[18]),(81,100,[19]),(101,110,[20,21,22]),(111,115,[23,24]),(116,120,[25,26])]
days={d:[] for d in range(1,121)}
for row in sorted(records,key=lambda r:(r['chapter'],r['curation_rank'])):
 start,end,_=next((b for b in blocks if row['chapter'] in b[2]),blocks[0])
 preferred=list(range(start,end+1))
 available=[d for d in preferred if len(days[d])<4]
 if not available:available=[d for d in range(1,121) if len(days[d])<4]
 d=min(available,key=lambda d:(len(days[d]),abs(d-(start+end)//2),d));days[d].append(row);row['study_day']=d
(root/'problems.json').write_text(json.dumps({'schema_version':1,'metadata_source':'Pinned doocs/leetcode secondary snapshot; official verification pending','problems':records},indent=2)+'\n')
def link(row,prefix=''):
 return f"[{row['id']}. {row['title']}]({row['url']})"
def table(rows,prefix=''):
 result=['| ID and title | Reported difficulty* | Pattern | Priority | First day | Lesson | Solution | Status |','|---|---|---|---|---:|---|---|---|']
 for row in rows:
  solution=f"[Java]({prefix}{row['solution']})" if row['solution'] else 'Guided practice; no standalone adapter'
  result.append(f"| {link(row)} | {row['difficulty']} | {row['pattern']} | {row['priority']} | {row['study_day']} | [Lesson]({prefix}{row['lesson']}) | {solution} | Not Started |")
 return '\n'.join(result)
notice='''*All titles, IDs, difficulty labels, URLs and tags below were extracted from a pinned **secondary reference**, not verified against the current official LeetCode page. Official access/premium status is unknown. Do not assume every item is freely accessible. The direct official endpoint was blocked by the environment proxy; use the recorded canonical link to check access. None is counted as officially verified. Study priority is our editorial choice, not an official ranking.*'''
index=['# Central Problem Index','',notice,'',f"Curated unique records: **{len(records)}**. Reported distribution: **100 Easy / 220 Medium / 80 Hard**. Officially verified records: **0**.",'','[Machine-readable data](problems.json) includes per-record provenance, source revision, checked date, topic tags, lesson, prerequisites, day assignment and available solution paths. Rebuild derived views with `python3 DSA/scripts/build_problem_views.py`. Learner statuses remain untouched: this generator initializes authored curriculum records, not a learner progress database.','', '## Collections','', '[Top 50](collections/TOP_50.md) · [Top 100](collections/TOP_100.md) · [Top 150](collections/TOP_150.md) · [Easy](collections/EASY.md) · [Medium](collections/MEDIUM.md) · [Hard](collections/HARD.md) · [Mixed](collections/MIXED.md) · [Final revision](collections/FINAL_REVISION.md)','', 'These are original curated lists; they are not official LeetCode 75 or Top Interview 150 study plans.','',table(records)]
(root/'PROBLEM_INDEX.md').write_text('\n'.join(index)+'\n')
collections=root/'collections';collections.mkdir(exist_ok=True)
views={'TOP_50':records[:50],'TOP_100':records[:100],'TOP_150':records[:150],'EASY':[r for r in records if r['difficulty']=='Easy'],'MEDIUM':[r for r in records if r['difficulty']=='Medium'],'HARD':[r for r in records if r['difficulty']=='Hard'],'MIXED':sorted(records[:100],key=lambda r:(r['id']*37)%101),'FINAL_REVISION':records[:50]}
for name,rows in views.items():(collections/(name+'.md')).write_text('# '+name.replace('_',' ').title()+'\n\n'+notice+'\n\nOriginal curated selection; '+str(len(rows))+' unique candidate problems.\n\n'+table(rows,'../')+'\n')
for chapter,path in chapters.items():
 rows=[r for r in records if r['chapter']==chapter]
 (path/'PROBLEMS.md').write_text('# Chapter problem collection\n\n'+notice+'\n\n'+table(rows,'../')+'\n\n[Master index](../PROBLEM_INDEX.md) · [Separate solutions](SOLUTIONS.md)\n')
coverage=json.loads((root/'coverage.json').read_text())['coverage']
schedule=['# 120-Day Study Schedule','',notice,'','Daily baseline: 45 minutes theory, 20 minutes visual trace, 40 minutes implementation, 90 minutes practice, 15 minutes revision: **210 minutes (3.5 hours)**. Hard-problem days may use a guided second attempt within four hours; defer unfinished work to the weekly catch-up session. Four hundred unique first attempts are assigned below; extra links are spaced reattempts, not extra unique-count claims. Optional advanced material can require an extension beyond 120 days.','']
for day in range(1,121):
 a,b,chapter_ids=next(block for block in blocks if block[0]<=day<=block[1])
 pooltopics=[c for c in coverage if c['chapter'] in chapter_ids]
 topic=pooltopics[(day-a)*2%len(pooltopics)]
 topic2=pooltopics[((day-a)*2+1)%len(pooltopics)]
 assigned=days[day].copy()
 if len(assigned)<2:
  for row in records:
   if row['study_day']<day and row not in assigned:assigned.append(row)
   if len(assigned)>=2:break
 # Early days are populated with at least two first attempts, so reviews can fill late empty days.
 schedule += [f'## Day {day} — '+', '.join(f'[{chapters[n].name[3:].replace("-"," ")}]({chapters[n].name}/README.md)' for n in chapter_ids),'',f"Study **{topic['topic']}** and **{topic2['topic']}**. Explain the invariant or recurrence; implement the associated operation with one ordinary and one boundary test. Sketch a trace before coding. Use the dedicated lesson and its linked implementation; the coverage ledger distinguishes historical execution from newly generated unexecuted examples.",'','Practice (2–4 assigned/review problems): '+ '; '.join(link(r) for r in assigned)+'.','', 'Revisions due: '+(', '.join(f'day {day-gap}' for gap in (1,3,7,14,30) if day>gap) or 'start a mistake journal')+'. Record the incorrect assumption, failed method, corrected invariant and next review date.', '', 'Completion criteria: explain the chosen approach and complexity without notes, implement and test it, attempt the listed problems, and update your own tracker. Expected outcome: reproduce today’s state updates and explain an edge case. Time: 3–4 hours.']
 if day%7==0:schedule+=['','Weekly checkpoint: reattempt two prior mistakes, run one 45-minute mixed timed session inside the 90-minute practice block, review incomplete theory/code, measure independent solves versus hinted solves, and use the implementation block for catch-up if needed.']
 schedule+=['']
schedule+=['## Alternate durations','','Use the complete [30-day](schedules/30-days.md), [60-day](schedules/60-days.md) and [90-day](schedules/90-days.md) variants. They reuse this index and the same chapter files; regenerate them with `python3 DSA/scripts/build_alternate_schedules.py`.']
(root/'STUDY_SCHEDULE.md').write_text('\n'.join(schedule)+'\n')
print('Generated',len(records),'records, distribution',dict(Counter(r['difficulty'] for r in records)),'collections',len(views))

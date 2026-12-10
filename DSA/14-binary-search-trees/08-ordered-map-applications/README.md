# Ordered sets/maps: comparator order, interval booking and counted windows

## A — Purpose and contract

TreeMap/TreeSet expose sorted keys under natural/comparator order. Comparator equality defines key equivalence;keep it consistent with equals when the Map contract requires it. Calendar books nonempty half-open long intervals without overlap,touching allowed;cancel removes by exact start,nextAtOrAfter finds the next START at/after a time. windowFloors returns the greatest present value≤query in every full window,with OptionalInt absence and duplicate counts. Inputs are nonnull;window width1..n.

## B — Invariant and correctness

Nonoverlapping intervals sorted by start need only two checks for a proposed[start,end):the previous start's end must not exceed start,and the next start must not be below end. All earlier intervals end before the predecessor's start;all later start after the successor,so these nearest checks cover every possible conflict. Counted windows maintain exact multiplicity of active values;floorKey chooses the greatest eligible live key. Eviction removes a key only when its count reaches zero.

## C — Model

```text
calendar: [10,20),[20,30) allowed;[15,25) rejected
TreeMap: start -> end, predecessor/successor resolve conflicts
window [2,2,5,1],width2,query3 -> floors[2,2,1]
```

## D — Steps

Calendar validates start<end,queries floorEntry(start)/ceilingEntry(start),rejects overlap before put. Never subtract long endpoints. Cancel removes one start;observations return immutable Interval records. Window loop increments incoming count,evicts outgoing when needed,deletes zero counts,and emits floorKey once full. Range views in Java maps are backed views;this API instead returns independent immutable snapshots.

## E — Complete Java

[OrderedApplications.java](../examples/OrderedApplications.java):Calendar,windowFloors. [OrderedApplicationChecks.java](../tests/OrderedApplicationChecks.java) scans every approved interval independently,compares all window widths with direct floor rescans,and tests long/int extremes. [BalancedSets](../examples/BalancedSets.java)/[RedBlackSet](../examples/RedBlackSet.java)provide rank/select ordered-set applications alongside library maps.

## F — Normal and boundary dry runs

Calendar normal book10/20true,20/30true,touching accepted;book15/25falsebecause predecessorend20>15. Cancel10removes its interval;nextAtOrAfter10thenreturns[20,30). Boundary [MIN,0)and[0,MAX)both book without endpoint subtraction;[-1,1)rejects. Empty/reversed intervals throw before edits;cancel absentfalse;empty next absent.

Window normal[2,2]hascount2=2,floor2;shiftto[2,5]decrements2onlyto1,floorstill2;shiftto[5,1]removeslast2,floor1. Boundarywidth1gives each eligible element orabsence;width=n produces one floor. Withvalues[MIN,MAX],width1,queryMINreturns[MIN,absent]. Invalid widths reject;negative data and every int are valid.

## G — Approaches

Hash maps offer expected constant membership but no sorted predecessor/range navigation. Arrays with sorting are good static baselines but expensive dynamic updates. Balanced ordered trees maintain navigation in logarithmic time. Interval overlap rescanning is O(n)per booking and supplies the independent oracle. A set without counts is insufficient for duplicate window eviction.

## H — Complexity

Calendar book/cancel/next O(log n)with TreeMap;fullsnapshotO(n)time/output. WindowO(nlog w)time,O(w)distinct-count storage plusO(n−w+1)output;active map may briefly include an incoming value before eviction. Comparator work is fixed-width numeric. Library TreeMap uses red-black balancing;actual implementation details differ from the teaching LLRB class.

## I — Recognition

Predecessor/successor and sorted range navigation suggest an ordered map. For time intervals,declare half-open/closed endpoints before overlap tests. For sliding multiset queries,store multiplicities. Cached subtree sizes support dynamic key ranks/selection when library navigable maps alone do not expose rank directly.

## J — Common mistakes

Do not use subtraction comparators that overflow,confuse next start with an interval containing time,use a plain set for duplicates,delete all copies on one eviction,or return backed map entries/views while promising immutable snapshots. Calendar assumes existing intervals are nonoverlapping;the predecessor proof depends on that invariant.

## K — Practice

Original Must Do:calendar model,all-width counted-window floors and AVL/red-black rank/select models. Recommended[729.My Calendar I](https://leetcode.com/problems/my-calendar-i/),reportedMedium,35minutes;the current Calendar is an original long-endpoint API rather than a conventional729adapter. Metadata/access unverified;Not Started.

## L — Worked task

The second window[2,5]must still answer2after one copy leaves[2,2]. A plain set would remove2entirely and return absence,demonstrating why counts matter. Booking[20,30)after[10,20)usesstrictprevious.end>start,not≥,because the shared endpoint is not covered twice.

## M — Exercises

1. Prove nearest-neighbor conflict checks from the nonoverlap invariant and test touching/extreme endpoints.
2. Compare counted-window floors with rescans,including duplicate eviction and full int absence semantics. [Answers](../SOLUTIONS.md#8-ordered-maps-and-applications).

## N — Interview checks

Why TreeMap instead of HashMap? Ordered navigation is required. Does floorEntry(time)always contain time? No,its end must also be checked. Why immutable records? Observations cannot alter stored intervals. Does TreeSet offer rank directly? No;the augmented teaching sets explicitly maintain sizes.

## O — Revision and references

Actual Java17 OrderedApplicationChecks passed86,102assertions. Pinned OpenJDK TreeMap source/docs were previously retrieved/read;[receipts](../../research/source-checks.json). Examples/proofs/oracles are original. No online acceptance is claimed.

[Chapter](../README.md) · [Exercises](../EXERCISES.md) · [Separate answers](../SOLUTIONS.md)

<!-- generated-navigation -->

## Related practice and hints

Exact canonical lesson mappings appear first; remaining entries are **chapter extension practice**, whose output/state requirements may need adaptations. Reported difficulty/tags are secondary metadata; official verification/access unknown.

| Problem | Reported difficulty | Pattern tags | Priority | Estimate | Hints | Learner status |
|---|---|---|---|---|---|---|
| [235. Lowest Common Ancestor of a Binary Search Tree](https://leetcode.com/problems/lowest-common-ancestor-of-a-binary-search-tree/) | Medium | Tree, Depth-First Search, Binary Search Tree, Binary Tree, Lowest Common Ancestor, Binary Lifting | Must Do | 40 min | [Three prompts](../../PRACTICE_HINTS.md#235) | Not Started |
| [98. Validate Binary Search Tree](https://leetcode.com/problems/validate-binary-search-tree/) | Medium | Tree, Depth-First Search, Binary Search Tree, Binary Tree | Must Do | 40 min | [Three prompts](../../PRACTICE_HINTS.md#98) | Not Started |
| [230. Kth Smallest Element in a BST](https://leetcode.com/problems/kth-smallest-element-in-a-bst/) | Medium | Tree, Depth-First Search, Binary Search Tree, Binary Tree | Must Do | 40 min | [Three prompts](../../PRACTICE_HINTS.md#230) | Not Started |

[Previous lesson](../07-treaps/README.md) · [Next lesson](../../15-heaps/01-array-heap-mechanics/README.md) · [Chapter](../README.md) · [Chapter problems](../PROBLEMS.md) · [Main handbook](../../README.md)

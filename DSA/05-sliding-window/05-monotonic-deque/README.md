# Monotonic deque for fixed-window minimum and maximum

## A — Keep only undominated candidates

A maximum window does not need every value: an earlier value≤a newer one can never win in a future window containing the newer one, because the newer is at least as large and expires later. Store candidate indices in increasing position and decreasing value order. For minimum reverse the value inequalities. Indices make expiry explicit, including duplicates.

Width must satisfy1≤width≤n; invalid/empty combinations reject. Inputs may be arbitrary ints and are unmodified. The API returns extreme values, not their positions. On equal values discard the older index, choosing the later representative without changing extreme-value output.

## B — Invariants and proof

Candidate indices increase, all lie in the current window, and max-candidate values strictly decrease. Remove expired front indices≤right−width. Remove dominated tails whose values≤incoming, then append right. Any removed tail is dominated for its remaining lifetime by incoming, so no possible future maximum is lost. The first remaining index has the greatest undominated value and thus the current maximum. Symmetric reasoning proves minima with≥tail removal.

Each index is appended once and removed at most once from one end. The nested tail loop therefore performs O(n) total removals, giving amortized linear work rather than O(n*width).

## C — Model

```text
incoming5; candidates indices [1,2,3], values [3,-1,-3]
all older values <=5 are dominated -> pop3,2,1 -> append4
new max candidate [4] with value5 and later expiry
```

## D — Steps

For each right: expire front, remove dominated tails, append right, and once a full width exists output value at front. Use ArrayDeque<Integer>, not repeated ArrayList front deletion. General extrema helper accepts max/min mode; public methods expose clear names windowMax/windowMin.

## E — Java

[WindowApplications.java](../examples/WindowApplications.java): windowMax/windowMin/extrema. [WindowChecks.java](../tests/WindowChecks.java) directly rescans every window for extrema, across every width of generated arrays. It also tests invalid bounds. [CP minimum-queue reference](../../research/source-checks.json), retrieved2026-12-09, supports the candidate-removal idea; this original Java version uses explicit indices and discards equal older candidates.

## F — Two dry runs per orientation

Maximum normal[1,3,-1,-3,5,3,6,7],width3:

| right | Deque indices after update | Output if full |
|---:|---|---:|
| 0 | [0] | — |
| 1 | [1] | — |
| 2 | [1,2] | 3 |
| 3 | [1,2,3] | 3 |
| 4 | [4] | 5 |
| 5 | [4,5] | 5 |
| 6 | [6] | 6 |
| 7 | [7] | 7 |

Tricky[4,4,4],width2 keeps only the newest equal index: [0]→[1]→[2], outputs[4,4]. Width1 outputs the original values; width n outputs one maximum.

Minimum normal[3,1,2],width2: r0 deque[0]; r1 incoming1 removes0→[1], output1; r2 keeps1 then2→[1,2], output1. Tricky[1,2,3],width2: r0[0],r1[0,1] output1; r2 expires0 then[1,2] output2. No tail domination occurs, showing why front expiry is independently necessary. Equal-minimum ties use the same newer-index policy.

## G — Approaches

Direct rescanning O(nw)/O(1) workspace. A multiset/tree supports O(n log w) updates with duplicate counts. A heap with lazy deletion may retain O(n) stale items unless managed. Deque gives O(n) total work/O(w) candidates for this moving-window extreme problem. It does not support arbitrary interior deletions or arbitrary range queries unchanged.

## H — Complexity

O(n) amortized time/O(width) auxiliary candidates plus O(n−width+1) output. ArrayDeque resizing is amortized; no hash assumptions are required. A single incoming value can pop O(width) tails, so an individual update is not worst-case constant even though the sequence is linear. Output copying/allocation is included.

## I — Recognition

“All fixed-window maxima/minima” and moving bounds with future-dominance order suggest a monotonic deque. A monotonic stack handles a different one-sided lifetime problem. Prove both better value and later expiry before discarding an older candidate.

## J — Mistakes

Values alone make expiry ambiguous with duplicates unless extra counts are maintained. Do not output before the first full window, expire at the wrong boundary, reverse front/back roles, or call a nested pop loop quadratic without amortized accounting. A deque of candidates does not retain every original queue element.

## K — Practice

[239. Sliding Window Maximum](https://leetcode.com/problems/sliding-window-maximum/) (reported Hard), [1438. Longest Continuous Subarray With Absolute Diff Less Than or Equal to Limit](https://leetcode.com/problems/longest-continuous-subarray-with-absolute-diff-less-than-or-equal-to-limit/) (Medium), [862. Shortest Subarray with Sum at Least K](https://leetcode.com/problems/shortest-subarray-with-sum-at-least-k/) (Hard). Official metadata/access unverified. Must Do239, Recommended1438, Advanced862;45/40/50 minutes; Not Started.1438 uses both min/max deques;862 uses prefix-value dominance, taught separately next.

## L — Worked task

Local239 summary is the normal maximum trace, giving[3,3,5,5,6,7]. At incoming5, all prior candidate values3,−1,−3 become irrelevant for future maxima because5 is larger and newer. At repeated equal values, discarding older preserves future options longer. This is a dominance proof, not merely a convenient sorted container.

## M — Exercises

1. Implement both extreme orientations and compare all widths with direct rescans; include equal/increasing/decreasing sequences.
2. Explain front expiry versus tail dominance separately and bound total removals. State the equal-value representative policy.

[Answers](../SOLUTIONS.md).

## N — Interview checks

**Why indices?** Lifetime/expiry and duplicates. **Why can a tail disappear?** Newer is better and lasts longer. **Why amortized O(1) updates?** Every candidate enters/leaves once. **Does one update always take O(1)?** No, it may remove many tails.

## O — Revision and source

Trace increasing, decreasing and repeated values, then prove dominance. CP minimum-stack/queue source at pinned revision9392ad98aabadd2bc2feab65b91881918dfe560e retrieved2026-12-09; [receipt](../../research/source-checks.json). Java/trace tables are original.

[Chapter](../README.md) · [Exercises](../EXERCISES.md) · [Solutions](../SOLUTIONS.md) · [Handbook](../../README.md)

<!-- generated-navigation -->

## Related practice and hints

Exact canonical lesson mappings appear first; remaining entries are **chapter extension practice**, whose output/state requirements may need adaptations. Reported difficulty/tags are secondary metadata; official verification/access unknown.

| Problem | Reported difficulty | Pattern tags | Priority | Estimate | Hints | Learner status |
|---|---|---|---|---|---|---|
| [239. Sliding Window Maximum](https://leetcode.com/problems/sliding-window-maximum/) | Hard | Queue, Array, Sliding Window, Monotonic Queue, Heap (Priority Queue), Range Query | Must Do | 65 min | [Three prompts](../../PRACTICE_HINTS.md#239) | Not Started |
| [1438. Longest Continuous Subarray With Absolute Diff Less Than or Equal to Limit](https://leetcode.com/problems/longest-continuous-subarray-with-absolute-diff-less-than-or-equal-to-limit/) | Medium | Queue, Array, Ordered Set, Sliding Window, Monotonic Queue, Heap (Priority Queue) | Recommended | 40 min | [Three prompts](../../PRACTICE_HINTS.md#1438) | Not Started |
| [862. Shortest Subarray with Sum at Least K](https://leetcode.com/problems/shortest-subarray-with-sum-at-least-k/) | Hard | Queue, Array, Binary Search, Prefix Sum, Sliding Window, Monotonic Queue, Heap (Priority Queue) | Advanced | 65 min | [Three prompts](../../PRACTICE_HINTS.md#862) | Not Started |

[Previous lesson](../04-positive-products/README.md) · [Next lesson](../06-failure-signed/README.md) · [Chapter](../README.md) · [Chapter problems](../PROBLEMS.md) · [Main handbook](../../README.md)

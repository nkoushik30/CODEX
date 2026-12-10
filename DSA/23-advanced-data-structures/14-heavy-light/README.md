# Heavy-light decomposition for tree paths and subtrees

## A — Purpose and contract

A nonempty validated undirected tree stores long values on vertices. HeavyLight supports point assignment, inclusive vertex-path sum and rooted subtree sum, rooted at0. It depends on RangeStructures.java. All values, update differences and sums must fit long. Preprocessing is iterative.

## B — Invariant and correctness

Choose a maximum-size child as heavy. Every light child has at most half its parent subtree’s size, so any root path crosses O(log n) light edges. Number heavy chains contiguously using a heavy-first DFS order; each rooted subtree is also contiguous. A path query repeatedly removes the deeper chain segment, then handles the final same-chain interval. These disjoint segments partition the vertex path, including its LCA exactly once.

## C — Diagram

```text
edges 0-1,0-2,1-3,1-4
heavy chain 0-1-3; light chains 2 and4
path3->2 = chain segment3->0 plus vertex2
```

## D — Algorithm steps

Validate tree size/connectivity. Collect parent/depth order, compute subtree sizes and heavy children in reverse. Walk each chain assigning positions and defer light children on a stack. Build a Fenwick tree over flattened values. Query by chain heads; update a single flattened index. Subtree(v) is [pos(v),pos(v)+size(v)).

## E — Java implementation

[Complete Java source](../examples/TreeDecompositions.java). Generated source has not been compiled or executed after the user’s testing waiver. Demonstration mains are examples, not recorded test results.

## F — Two normal and boundary traces

Normal values[1,2,3,4,5] on the shown tree: path(3,2)=4+2+1+3=10; subtree(1)=2+4+5=11. After set(1,10), path(3,2)=18 and subtree(1)=19. Boundary: path(v,v) equals its value; a one-vertex tree works; disconnected/wrong-edge-count graphs and invalid vertices reject. An empty tree is outside this API.

## G — Baseline and optimized approaches

Walking parents is O(n) per path. Binary lifting solves ancestors/LCA but does not alone maintain arbitrary point updates to path sums. HLD converts paths into logarithmically many intervals. Euler-tour numbering alone suffices for subtree sums but not arbitrary paths.

## H — Complexity

O(n) tree and flattening build; O(n) Fenwick build; O(n) storage. Point assignment and subtree sum O(log n), vertex path sum O(log² n). Preprocessing avoids JVM recursion; arrays/stacks are O(n). A faster logarithmic path query needs a different aggregate/index strategy.

## I — Recognition

Dynamic point values with path and subtree queries on a fixed tree suggest HLD. Edge values require storing each edge at its deeper endpoint and excluding the LCA position from the final segment.

## J — Mistakes and failures

Do not assume every rooted path is one interval, confuse depth of a vertex with depth of its chain head, or count the LCA twice. Noncommutative path aggregates need directional reversal and ordered composition, unlike addition.

## K — Practice

Original path/subtree tasks below; compare LC1146 Snapshot Array only for persistence, not tree paths. No unrelated direct judge mapping is claimed. Not Started.

## L — Worked reasoning

When chain heads differ, remove the segment whose head is deeper. Its parent remains on the unresolved path, and no removed vertex appears again. Once heads match, position order agrees with depth within that chain and one final interval finishes the path.

## M — Exercises

14. Reproduce both ordinary cases and boundary cases above; derive the proof without reading it. Then solve the corresponding [exercise](../EXERCISES.md). [Separate answer](../SOLUTIONS.md#14-heavy-light).

## N — Interview checks

Why at most logarithmically many chains? Each upward light-edge crossing at least doubles the containing subtree size. Why is subtree numbering contiguous? Heavy-first traversal is still a depth-first traversal.

## O — Revision and references

Review on days 1, 3, 7, 14 and 30. Original manual reasoning; external metadata/access remain unverified. [Execution policy](../../VALIDATION_REPORT.md).

[Chapter](../README.md) · [Exercises](../EXERCISES.md) · [Answers](../SOLUTIONS.md)

<!-- generated-navigation -->

## Related practice and hints

Exact canonical lesson mappings appear first; remaining entries are **chapter extension practice**, whose output/state requirements may need adaptations. Reported difficulty/tags are secondary metadata; official verification/access unknown.

| Problem | Reported difficulty | Pattern tags | Priority | Estimate | Hints | Learner status |
|---|---|---|---|---|---|---|
| [307. Range Sum Query - Mutable](https://leetcode.com/problems/range-sum-query-mutable/) | Medium | Design, Binary Indexed Tree, Segment Tree, Array, Divide and Conquer, Sqrt Decomposition | Must Do | 40 min | [Three prompts](../../PRACTICE_HINTS.md#307) | Not Started |
| [327. Count of Range Sum](https://leetcode.com/problems/count-of-range-sum/) | Hard | Binary Indexed Tree, Segment Tree, Array, Binary Search, Divide and Conquer, Ordered Set, Treap, Merge Sort | Must Do | 65 min | [Three prompts](../../PRACTICE_HINTS.md#327) | Not Started |
| [406. Queue Reconstruction by Height](https://leetcode.com/problems/queue-reconstruction-by-height/) | Medium | Binary Indexed Tree, Segment Tree, Array, Sorting | Must Do | 40 min | [Three prompts](../../PRACTICE_HINTS.md#406) | Not Started |

[Previous lesson](../13-bloom-filter/README.md) · [Next lesson](../15-centroid/README.md) · [Chapter](../README.md) · [Chapter problems](../PROBLEMS.md) · [Main handbook](../../README.md)

# FIFO frontiers and simultaneous multi-source breadth-first search

## A — Purpose and contract

distances takes a unit-edge directed adjacency list and iterable source vertices,returns minimum edge counts from ANY source,or−1if unreachable. Duplicate edges/self-loops/duplicate sources are allowed;vertices must be0..n−1. Empty sources leave all unreachable. distancesToZeros takes a rectangular binary int grid and returns four-neighbor distances to nearest zero,or−1when none. Neither input is mutated;distance increments are checked.

## B — Invariant and correctness

Sources start at distance0and are marked before enqueue. FIFO processes nondecreasing distance layers. When discovering unvisited vfromu,it assignsd[u]+1;if a shorter path existed,its predecessor would be in an earlier processed layer and would already discoverv. Thus first discovery is shortest and each vertex enters once. Multiple sources initialized together establish all distance0frontiers before expansion,so the same proof finds minimum distance over sources. Grid cells are vertices with at most four unit edges.

## C — Model

```text
source0 -> layer1 {1,2} -> layer2 {3}
unreachable4 stays -1
queue front holds earlier discovery layers; append neighbors at REAR

multi-source zeros: initialize EVERY zero at distance0
expand all layers together rather than finishing one source search first
```

## D — Steps

Validate/copy adjacency rows into random-access lists so linked-list outer inputs do not cause repeated indexed traversal. Set distance−1,push each distinct source withdistance0. removeFirst,visit outgoing neighbors,and on first visit assignincremented distance/addLast. For grids,validate all rows/bits,initialize every zero Cell,and process four neighbors with bounds checks. Mark at enqueue,not dequeue,to prevent duplicate scheduling.

## E — Complete Java

[QueueBfs.java](../examples/QueueBfs.java) contains graph and zero-grid methods. [QueueBfsChecks.java](../tests/QueueBfsChecks.java) compares arbitrary small directed graphs with independent Floyd-Warshall all-pairs distances and source minima;grids compare with direct nearest-zero Manhattan distance. Duplicate edges/sources,self-loops,unreachable nodes,linked-list inputs,an adversarial FIFO/LIFO graph and a20000-node chain are included. Adapter[542](../leetcode-solutions/542/Solution.java).

## F — Normal and boundary dry runs

Single-source normal graph0→1,2;1→3;2→3;3none;4isolated:queue[0],distance[0,−1,−1,−1,−1];pop0enqueues1/2at1;pop1enqueues3at2;pop2does not reenqueue3;then3ends,result[0,1,1,2,−1]. Boundary source[0,0]on self-loop0→0initializes once and returns[0];no sources→all−1,empty graph/sources→[].

Multi-source normal grid011/110initializes(0,0),(1,2);their expansion assigns distance1to(0,1),(1,0),(0,2),(1,1),result[[0,1,1],[1,1,0]]. Boundary grid[[1,1]]hasnozero→[[-1,−1]],allzerosstays0. Graph sources[0,3]on chain0→1→2→3→4produce[0,1,2,0,1];all distance0sources must be enqueued before exploration.

## G — Approaches

Repeated BFS per source isO(S(V+E));simultaneous initialization isO(V+E+S),with duplicates checked inO(S). DFS reaches vertices but first discovery need not be shortest. Weighted graphs require a different distance proof:0/1weights use deque relaxation;general nonnegative weights use Dijkstra. This lesson's enqueue-once rule depends on equal unit weights.

## H — Complexity

Graph validation/copy/scanO(V+E+S),O(V+E)copied adjacency plusO(V)queue/distances;source iterable processingO(S),duplicate source storage not retained. GridO(RC)time/storage including distance output and worst-case queue. Cell records avoid flattening r*C into a potentially overflowing int identifier. All distance arithmetic is checked;no recursive frames are used.

## I — Recognition

Shortest number of unweighted transitions or minimum distance from ANY starting point suggests BFS layers. Start all sources together for nearest-facility/infection-frontier style distances. Queue ordering is part of correctness,not a swappable container detail.

## J — Common mistakes

Do not use push/pop on the SAME LinkedList end for BFS:that is LIFO. Do not mark only on dequeue,initialize sources after beginning exploration,use ordinary FIFO shortest-path proof with arbitrary weights,or leave unreachable distances at default0. Validate graph/grid domains before relying on their invariants.

## K — Practice

Must Do[542. 01 Matrix](https://leetcode.com/problems/01-matrix/) (reported Medium,40min). Recommended[994. Rotting Oranges](https://leetcode.com/problems/rotting-oranges/) (Medium,40min) requires blocked-empty/fresh/rotten semantics beyond this binary distance method;derive its distinct contract before adapting. Metadata/access unverified;Not Started.

## L — Worked task

FIFO adversary0neighbors[2,1],1→3,2→4,3→4:shortest4is0→2→4,length2. A same-end push/pop search explores1then3andmayfirstmark4with3edges,preventing later correction. Our addLast/removeFirst explores both distance1vertices before distance2andreturns2. A dedicated test guards this exact ordering issue.

## M — Exercises

1. Prove first discovery shortest using layers,then extend to all sources at distance0.
2. Trace the FIFO/LIFO adversary and the no-zero grid boundary. [Answers](../SOLUTIONS.md#5-breadth-first-frontiers).

## N — Interview checks

Why mark enqueue? Prevent repeated scheduling and preserve first-distance assignment. Why no-source−1? No path exists from the empty source set. Does directedness break BFS? No;scan exactly outgoing unit edges. How to reconstruct paths? Save a predecessor on first discovery,with source sentinel,then reverse the chain.

## O — Revision and references

Retrieved/read pinned CP-Algorithms BFS article2026-12-09. Its conceptual algorithm/C++queue describe FIFO;the pinned Java illustration uses LinkedList.push/pop at the same end,which is LIFO. The original handbook intentionally uses addLast/removeFirst and tests the counterexample above instead of copying that illustration. [Retrieval receipt](../../research/source-checks.json),[references](../../REFERENCES.md).

[Chapter](../README.md) · [Exercises](../EXERCISES.md) · [Separate answers](../SOLUTIONS.md) · [Handbook](../../README.md)

<!-- generated-navigation -->

## Related practice and hints

Exact canonical lesson mappings appear first; remaining entries are **chapter extension practice**, whose output/state requirements may need adaptations. Reported difficulty/tags are secondary metadata; official verification/access unknown.

| Problem | Reported difficulty | Pattern tags | Priority | Estimate | Hints | Learner status |
|---|---|---|---|---|---|---|
| [542. 01 Matrix](https://leetcode.com/problems/01-matrix/) | Medium | Breadth-First Search, Array, Dynamic Programming, Matrix | Recommended | 40 min | [Three prompts](../../PRACTICE_HINTS.md#542) | Not Started |
| [225. Implement Stack using Queues](https://leetcode.com/problems/implement-stack-using-queues/) | Easy | Stack, Design, Queue | Recommended | 25 min | [Three prompts](../../PRACTICE_HINTS.md#225) | Not Started |
| [232. Implement Queue using Stacks](https://leetcode.com/problems/implement-queue-using-stacks/) | Easy | Stack, Design, Queue | Recommended | 25 min | [Three prompts](../../PRACTICE_HINTS.md#232) | Not Started |

[Previous lesson](../04-monotonic-windows/README.md) · [Next lesson](../../13-trees/01-structure-terminology/README.md) · [Chapter](../README.md) · [Chapter problems](../PROBLEMS.md) · [Main handbook](../../README.md)

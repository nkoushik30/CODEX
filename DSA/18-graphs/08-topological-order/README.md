# Kahn indegrees and DFS reverse postorder

## A — Contract and terminology

Topological order is a permutation of all vertices of a directed graph such that every edge points forward. It exists exactly for DAGs. Both APIs return Optional.empty on any cycle and Optional.of(emptyList) for V0. Parallel arcs count separately in indegrees; loops make a cycle. Orders are deterministic under current input order, but not promised lexicographically smallest.

## B — Invariant and correctness

Kahn invariant: indegree counts incoming arcs from vertices not yet emitted. A zero-indegree vertex has no remaining predecessor, so it is safe next. A nonempty residual DAG always has a source; if processing stops early, residual vertices contain a directed cycle.

DFS uses white(unentered), gray(active frame), black(finished). A gray-target edge returns to an active ancestor and forms a directed cycle. In a DAG every edge u→v finishes v before u (whether v was newly traversed or already black). Reversing finish order therefore places u before v.

## C — Representation

```text
0→1,0→2,2→1,1→3;4 isolated
initial indegrees[0,2,1,1,0], queue[0,4]
Kahn order[0,4,2,1,3]
DFS reverse postorder[4,0,2,1,3]
```

## D — Algorithm steps

Kahn computes long indegrees, enqueues initial zero vertices ascending, emits FIFO and decrements per outgoing arc. Return absence unless V emissions. DFS explicit frames advance one outgoing arc at a time; reject gray targets, skip black targets, append each vertex at frame exhaustion, then reverse postorder.

## E — Executable Java

[GraphCore.java](../examples/GraphCore.java) methods kahn, dfsTopological, directedCycle. [GraphCoreChecks.java](../tests/GraphCoreChecks.java) compares cycle existence with transitive closure and validates every returned permutation/edge constraint on all loopless directed graphs through4 plus random loop/parallel graphs.

## F — Normal and edge traces

Kahn normal displayed graph: dequeue0 frees2 but not1, queue[4,2]; then4,2 free1, then1 frees3; order[0,4,2,1,3]. Edge a loop0→0 has indegree1/no ready vertex and returns absent.

DFS normal starts0→1→3, finishes3/1; visits2 whose target1 is black, then finishes2/0; root4 finishes; reverse gives[4,0,2,1,3]. Edge0→1→0 finds gray0 from1 and returns absent rather than emitting a fake order.

## G — Approach comparison

Enumerating all V! permutations is a small baseline but unnecessary. Kahn is natural for readiness/indegree constraints; DFS naturally follows dependency depth and requires an active-state distinction. A min-heap instead of FIFO gives lexicographic choice among ready vertices with additional logarithmic work.

## H — Complexity

Both O(V+E) time/O(V) workspace/output with adjacency lists; indegrees use long to safely count multigraph incidences. Explicit DFS frames avoid recursion overflow on the tested20k chain. Checking whether an order is valid is O(V+E), independent of which valid order is returned.

## I — Recognition

Prerequisites, build dependencies and DAG DP need topological order. An ordinary sort compares values; topological sort respects a partial order and may have many answers. Undirected nontrivial edges cannot be fed to this API as if they were one-way dependencies.

## J — Failure modes

Do not reverse Kahn output, omit disconnected vertices, return a partial queue result when a cycle remains, use only visited instead of gray/black, or deduplicate indegrees while decrementing every parallel arc. FIFO output is not a promise of lexicographic minimum.

## K — Practice

LC207 Course Schedule and210 Course Schedule II, reported Medium;35/45 minutes. Convert prerequisite[a,b] into edge b→a.207 asks existence;210 asks an order. Not Started; official metadata unverified.

## L — Worked reasoning

Why can two valid orders differ? Unrelated vertices have no required relative position. Vertex4 in the displayed graph is independent, so Kahn emits it early while DFS's final reversal also permits it first. Tests check edge positions, not one hardcoded arbitrary order.

## M — Exercises

1. Trace parallel0→1 arcs in Kahn.
2. Explain why a black-target edge is safe but a gray-target edge proves a cycle.
3. Detect a cycle in a disconnected component. [Answers](../SOLUTIONS.md#8-topological-order).

## N — Interview questions

Does Kahn give a cycle witness? This API reports existence only; leftover vertices are not themselves an ordered cycle. Is reverse postorder always topological? Only after proving no directed cycle.

## O — Revision and references

Original implementations/proofs. Retrieved CP-Algorithms DFS/topological/Dijkstra/DSU and earlier BFS references are recorded in [receipts](../../research/source-checks.json); [reference notes](../../REFERENCES.md) describe convention differences. Official LeetCode metadata/access remains unverified; no online submissions claimed.

[Chapter](../README.md) · [Exercises](../EXERCISES.md) · [Separate answers](../SOLUTIONS.md)

<!-- generated-navigation -->

## Related practice and hints

Exact canonical lesson mappings appear first; remaining entries are **chapter extension practice**, whose output/state requirements may need adaptations. Reported difficulty/tags are secondary metadata; official verification/access unknown.

| Problem | Reported difficulty | Pattern tags | Priority | Estimate | Hints | Learner status |
|---|---|---|---|---|---|---|
| [207. Course Schedule](https://leetcode.com/problems/course-schedule/) | Medium | Depth-First Search, Breadth-First Search, Graph, Topological Sort, Directed Acyclic Graph | Must Do | 40 min | [Three prompts](../../PRACTICE_HINTS.md#207) | Not Started |
| [210. Course Schedule II](https://leetcode.com/problems/course-schedule-ii/) | Medium | Depth-First Search, Breadth-First Search, Graph, Topological Sort | Must Do | 40 min | [Three prompts](../../PRACTICE_HINTS.md#210) | Not Started |
| [733. Flood Fill](https://leetcode.com/problems/flood-fill/) | Easy | Depth-First Search, Breadth-First Search, Array, Matrix | Must Do | 25 min | [Three prompts](../../PRACTICE_HINTS.md#733) | Not Started |

[Previous lesson](../07-components-cycles-coloring/README.md) · [Next lesson](../09-exact-weighted-paths/README.md) · [Chapter](../README.md) · [Chapter problems](../PROBLEMS.md) · [Main handbook](../../README.md)

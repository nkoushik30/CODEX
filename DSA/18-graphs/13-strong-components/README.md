# Strong components: Kosaraju and iterative Tarjan

## A — Purpose and contract

Strongly connected components partition a directed graph by mutual reachability. Both algorithms return fresh caller-owned label arrays; numeric labels are implementation-dependent and not interchangeable between algorithms. Isolated vertices and self-loops each form singleton SCCs unless connected mutually to other vertices. Undirected input rejects.

## B — Invariant and correctness

Contracting SCCs gives a DAG: any cycle among contracted groups would make them mutually reachable and therefore one SCC. Kosaraju first computes finishing order. For a condensation edge C→D, C has a greater maximum finish time than D. Processing decreasing finish time on the reversed graph reaches one unassigned SCC without leaking into another unassigned component.

Tarjan assigns discovery indices and keeps a separate active-component stack. low[v] summarizes the earliest active discovery reachable through its DFS descendants and an active-target edge. For a new child propagate low[child] after its frame returns; for an already discovered active target use index[target]. Edges to completed components are ignored. If low[v]==index[v], no active ancestor can be reached from this unresolved group, so popping through v yields exactly its SCC. DFS frames and the active-component stack have different lifetimes.

## C — Model

```text
0↔1 → 2↔3
condensation: {0,1} → {2,3}
Kosaraju labels [0,0,1,1]; Tarjan [1,1,0,0]
```

## D — Steps

Kosaraju: explicit-frame full DFS, record on exit, reverse graph, traverse reversed finishing roots and assign groups. Tarjan: discover/push a vertex once, advance one arc per frame, recurse via pushed frames, update active lows and pop SCCs on frame completion. Repeat roots over all vertices.

## E — Java

[GraphConnectivity.java](../examples/GraphConnectivity.java), compiled with GraphCore.java; [ConnectivityChecks](../tests/ConnectivityChecks.java).

## F — Normal and edge traces

Kosaraju normal displayed graph finishes3,2,1,0; reverse traversal starts0 and finds0/1, then2/3. Boundary two isolated vertices finish0,1 and label in reverse root order, still two singleton groups; V0 yields[].

Tarjan normal discovers0,1,2,3; edge3→2 lowers low3 to index2, so finishing2 pops3/2 as component0; edge1→0 lowers low1 to0, so finishing0 pops1/0 as component1. Boundary a self-loop0→0 leaves low0=index0 and pops one singleton, not an error or a two-vertex SCC.

## G — Alternatives

All-pairs reachability defines SCCs directly but costs cubic time/matrix storage. Kosaraju uses two passes and reverse adjacency, making the phase boundary easy to teach. Tarjan uses one DFS pass and active lows but requires precise stack semantics. Neither is ordinary undirected connectivity.

## H — Complexity

Both O(V+E) time. Kosaraju uses O(V+E) reverse storage plus O(V) frames/labels; Tarjan uses O(V) extra frames/active stack/arrays beyond input. No JVM recursion. Returned labels O(V). Tests compare pairwise equivalence with transitive closure rather than matching arbitrary label numbers.

## I — Recognition

Mutual directed reachability, cyclic dependency groups and condensation DAGs suggest SCC decomposition. A singleton SCC is cyclic only if it has a self-loop; SCC size alone does not classify that case.

## J — Failures

Do not use preorder instead of finish order, omit graph reversal, reset traversal state incorrectly, treat all visited Tarjan targets as active, or pop the active stack at every DFS return. Completed descendant SCC lows cannot merge their ancestors.

## K — Practice

Local task: decompose the displayed graph and add/remove the one-way1→2 edge. Explain why it changes condensation but not the two SCC memberships. All learner items Not Started. LC802 is a possible follow-on, but safe-state elimination needs its own rule; an SCC label alone is insufficient.

## L — Worked reasoning

If labels differ but a[i]==a[j] iff b[i]==b[j] for every pair, the partitions agree. That is the right oracle property. A0→1 path alone establishes reachability but not strong connectivity; adding1→0 makes the pair one SCC.

## M — Exercises

13. Trace both algorithms, then add3→0 and explain why all four vertices merge. Distinguish both stacks. [Answers](../SOLUTIONS.md#13-strong-components).

## N — Interview checks

Why is condensation acyclic? Otherwise the cycle groups are mutually reachable. Does one DFS forest find SCCs? Not by itself. Why ignore edges to completed Tarjan SCCs? They cannot lead back into the active unresolved group.

## O — References and revision

Original explanations and iterative Java. Pinned CP SCC/bridge/cutpoint/Euler references were retrieved/read on2026-12-09; [receipts](../../research/source-checks.json) record exact URLs/digests. Functional-graph tests use an independent first-repeat model. Official LeetCode metadata/access remains unverified; no online acceptance claimed.

[Chapter](../README.md) · [Exercises](../EXERCISES.md) · [Answers](../SOLUTIONS.md)

<!-- generated-navigation -->

## Related practice and hints

Exact canonical lesson mappings appear first; remaining entries are **chapter extension practice**, whose output/state requirements may need adaptations. Reported difficulty/tags are secondary metadata; official verification/access unknown.

| Problem | Reported difficulty | Pattern tags | Priority | Estimate | Hints | Learner status |
|---|---|---|---|---|---|---|
| [733. Flood Fill](https://leetcode.com/problems/flood-fill/) | Easy | Depth-First Search, Breadth-First Search, Array, Matrix | Must Do | 25 min | [Three prompts](../../PRACTICE_HINTS.md#733) | Not Started |
| [200. Number of Islands](https://leetcode.com/problems/number-of-islands/) | Medium | Depth-First Search, Breadth-First Search, Union Find, Array, Matrix | Must Do | 40 min | [Three prompts](../../PRACTICE_HINTS.md#200) | Not Started |
| [133. Clone Graph](https://leetcode.com/problems/clone-graph/) | Medium | Depth-First Search, Breadth-First Search, Graph, Hash Table | Must Do | 40 min | [Three prompts](../../PRACTICE_HINTS.md#133) | Not Started |

[Previous lesson](../12-dsu/README.md) · [Next lesson](../14-bridges-articulation/README.md) · [Chapter](../README.md) · [Chapter problems](../PROBLEMS.md) · [Main handbook](../../README.md)

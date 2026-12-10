# Disjoint sets with rank, size and full path compression

## A — Contract and terminology

DisjointSets represents a fixed universe0..n-1 with union-by-SIZE or union-by-RANK. find returns a representative; connected tests equivalence; union returns whether groups actually merged; size and components query counts. Invalid endpoints reject before structural updates. parent/rank accessors return copies. It supports edge additions, not arbitrary deletions or graph paths.

## B — Invariant and correctness

Parent pointers form rooted trees representing equivalence classes. Union attaches one root under the other, combining sizes and decreasing component count exactly once. Size policy attaches smaller to larger, so a node's depth can grow only when its set at least doubles. Rank policy attaches lower rank to higher and increments only on equal ranks; rank is an upper bound on historical height, not current height after compression.

Full compression first finds a root, then redirects every traversed node to it. Equivalence and root size remain unchanged because every redirected node stays in the same tree. With rank policy parent rank strictly increases along nonroot links. Combining either balancing policy with compression gives the classical inverse-Ackermann amortized bound; a full theorem proof is beyond the elementary doubling lemma and is referenced explicitly.

## C — Representation

```text
rank unions(0,1),(2,3),(0,2)
before find3: parent[0,0,0,2,4], rank root0=2
find3 follows3→2→0, compresses3→0
components2, size0=4, vertex4 isolated
```

## D — Algorithm steps

Initialize each element as its own parent, size1/rank0. Validate both union operands before find. Find roots iteratively, select parent by policy and update root size; equal-rank merge increments rank. Full compression uses a second loop. Diagnostic valid independently counts root ownership and verifies sizes/rank order without modifying paths.

## E — Executable Java

[DisjointSets.java](../examples/DisjointSets.java); [GridDsuChecks](../tests/GridDsuChecks.java) compares150 seeded trials per policy×500 updates against an array-label partition model, checking all memberships/sizes/component counts, structural audits, snapshot ownership and invalid-operation preservation.

## F — Normal and edge traces

Normal displayed unions merge0/1,2/3,then their groups: connected1/3 true, size4, components2. Calling find3 changes its parent from2 to0 without changing membership. Edge union0/0 or repeated union1/3 returnsfalse and does not decrement components. n0 has components0/validtrue; find0 rejects.

## G — Approach comparison

Quick-find stores a label per item and relabels a whole group per merge, O(n) union; it is a simple independent oracle. Unbalanced parent trees can make find O(n). Size/rank alone bound height O(log n); compression plus balancing yields much faster amortized operations. DFS/BFS are simpler for one static component pass, while DSU is useful for incremental additions and Kruskal.

## H — Complexity

Initialization O(n), storage O(n). A sequence of m operations with balancing+compression has O(n+m·α(n)) total amortized cost under the classical theorem; a single call can still take O(log n). Diagnostic valid is intentionally slower, O(n log n) worst case before compression; snapshots O(n). No JVM recursion. Set sizes≤n fit int.

## I — Recognition

Use when connectivity changes by merging groups and queries ask same-group membership or group aggregates. It does not reconstruct the graph route proving connectivity, nor distinguish directed strong connectivity.

## J — Failure modes

Do not attach arbitrary vertices instead of roots, add sizes twice on repeated union, interpret rank as exact post-compression height, mutate exposed arrays, claim one-call constant time, or promise arbitrary edge deletion. Parent IDs need not equal smallest vertex IDs; compare representatives for equality only.

## K — Practice

LC684 Redundant Connection (reported Medium),40 minutes; process each undirected edge and find the first union failure under its tree-plus-one-edge contract. Shared Kruskal lesson uses union-by-size. Not Started; official verification/access unknown.

## L — Worked reasoning

Size doubling proof: if a vertex's tree becomes a child, its prior size s is no larger than the other tree, so its new group has size≥2s. Starting from1, this can happen at most floor(log2 n) times. Compression only shortens routes. This elementary argument establishes logarithmic height without purporting to rederive the stronger amortized theorem.

## M — Exercises

1. Trace parent/rank arrays before/after find3.
2. Explain invalid union validation ordering.
3. Contrast DSU with directed SCCs. [Answers](../SOLUTIONS.md#12-dsu).

## N — Interview questions

Does compression change rank? No. Why only root size is authoritative? Nonroot fields are historical. Does connected mutate? It may compress paths while preserving the represented partition.

## O — Revision and references

Original implementations/proofs. Retrieved CP-Algorithms DFS/topological/Dijkstra/DSU and earlier BFS references are recorded in [receipts](../../research/source-checks.json); [reference notes](../../REFERENCES.md) describe convention differences. Official LeetCode metadata/access remains unverified; no online submissions claimed. The retrieved DSU reference also distinguishes rank upper bounds, size and amortized versus single-operation cost.

[Chapter](../README.md) · [Exercises](../EXERCISES.md) · [Separate answers](../SOLUTIONS.md)

<!-- generated-navigation -->

## Related practice and hints

Exact canonical lesson mappings appear first; remaining entries are **chapter extension practice**, whose output/state requirements may need adaptations. Reported difficulty/tags are secondary metadata; official verification/access unknown.

| Problem | Reported difficulty | Pattern tags | Priority | Estimate | Hints | Learner status |
|---|---|---|---|---|---|---|
| [684. Redundant Connection](https://leetcode.com/problems/redundant-connection/) | Medium | Depth-First Search, Breadth-First Search, Union Find, Graph | Must Do | 40 min | [Three prompts](../../PRACTICE_HINTS.md#684) | Not Started |
| [733. Flood Fill](https://leetcode.com/problems/flood-fill/) | Easy | Depth-First Search, Breadth-First Search, Array, Matrix | Must Do | 25 min | [Three prompts](../../PRACTICE_HINTS.md#733) | Not Started |
| [200. Number of Islands](https://leetcode.com/problems/number-of-islands/) | Medium | Depth-First Search, Breadth-First Search, Union Find, Array, Matrix | Must Do | 40 min | [Three prompts](../../PRACTICE_HINTS.md#200) | Not Started |

[Previous lesson](../11-bidirectional-bfs/README.md) · [Next lesson](../13-strong-components/README.md) · [Chapter](../README.md) · [Chapter problems](../PROBLEMS.md) · [Main handbook](../../README.md)

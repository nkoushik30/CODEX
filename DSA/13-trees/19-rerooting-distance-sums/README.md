# Rerooting DP: sum of distances from every vertex in linear time

## A — Purpose and contract

For every vertex,return the sum of unit-edge distances to all vertices. Binary-node API returns an unmodifiable identity map;distanceSumsGraph accepts n labeled vertices and undirected edges,returns long[n]. General input must be a connected simple tree with n−1edges;invalid endpoints,self-loops,duplicates/cycles/disconnection reject. n0withnoedges returns empty. Values do not affect distances;inputs remain unchanged.

## B — Invariant and correctness

Root once. Subtree size s[v]counts vertices on the child's side of its parent edge. Compute root answer=sum of depths. Moving the root from parent p to child v makes those s[v]vertices one step closer and the other n−s[v]vertices one step farther. Therefore answer[v]=answer[p]+n−2*s[v]. Every edge supplies exactly one transition in parent-before-child order,so induction gives all answers from one root. This is rerooting:reuse the solved parent result rather than rerun a search from each source.

## C — Model

```text
cut parent-child edge:
child side size s -> distances decrease by1
other n-s nodes  -> distances increase by1
net change (n-s)-s = n-2s
```

First pass obtains sizes/root distances;second pass moves the root across every edge once.

## D — Steps

Validate/capture topology and parent-before-child order. General graph method builds adjacency,marks discovery and rejects invalid revisits/connectivity;do not assume label order is dependency order. Initialize subtree sizes1and sum root depths. Reverse the captured order to add each child size to its parent. Traverse forward to apply n−2s. Use long before doubling s,with checked answer arithmetic. Binary map keys remain original node identities.

## E — Complete Java

[TreeDynamic.java](../examples/TreeDynamic.java):distanceSums and distanceSumsGraph. [TreeDynamicChecks.java](../tests/TreeDynamicChecks.java) compares with independent Floyd-Warshall all-pairs sums,tests permuted labels/high-degree stars/invalid graphs,and checks every answer on a20000-node chain by a closed form. Adapter[834](../leetcode-solutions/834/Solution.java) supports general trees and checks int result conversion.

## F — Normal and boundary dry runs

Normal binary sample n6has root depth sum8. Child2subtree size3gives answer2=8+6−6=8;child3size2gives10. Leaves4/5each get8+6−2=12;leaf6gets10+6−2=14. Result byrootBFSvalues1/2/3/4/5/6is[8,8,10,12,12,14].

Boundary singleton has sum0;two vertices each sum1. A star with nvertices has center n−1and every leaf2n−3. A unit chain positioni has sum i(i+1)/2+(n−1−i)(n−i)/2;this validates all20000answers independently. Empty general input returns[],while a duplicated edge or a cycle with an isolated component rejects rather than producing partial results.

## G — Approaches

BFS from every vertex takes O(n²)on trees and is a useful oracle. Rerooting gets the same all-source result in O(n). The formula relies on a unique path and a two-component edge cut;graphs with cycles need a different shortest-path analysis. Other rerooting objectives require their own transferable state,not automatic reuse of n−2s.

## H — Complexity

O(n)time/O(n)workspace/output for valid trees. Root depth sum and all answers use checked longs;maximum unweighted tree sum≤n(n−1)/2for int-indexed n,fitting long. General adjacency has2(n−1)entries. Binary capture's identity validation/maps are also linear.834's checked int conversion depends on its answer-range contract.

## I — Recognition

If the same tree query is needed with every vertex as root,look for information transferred across one edge. Count what becomes closer/farther and whether child-side summaries suffice. State units and graph assumptions before deriving a transition.

## J — Common mistakes

Do not rerun nsearches while claiming linear time,forget the source itself in subtree size,change distances in the wrong direction,use arbitrary label order instead of parent order,or apply the formula to cyclic graphs. Cast before2*sand preserve node identity when values repeat.

## K — Practice

Must Do[834.Sum of Distances in Tree](https://leetcode.com/problems/sum-of-distances-in-tree/),reportedHard,55minutes. Original binary-tree map,star,permuted-label and invalid-graph tasks. Metadata/access unverified;Not Started.

## L — Worked task

834n6edges0−1,0−2,2−3,2−4,2−5has root0sum8. Subtree1size1gives12;subtree2size4gives6;its leaves3/4/5give10. Answer[8,12,6,10,10,10]. Vertex2has degree4,so a binary-only adapter would be incorrect;the standalone graph method handles arbitrary degree.

## M — Exercises

1. Derive n−2sfrom the cut and compute every sample answer.
2. Compare all-source rerooting with independent all-pairs distances,including stars/permuted labels and invalid edge inputs. [Answers](../CODEC_DP_SOLUTIONS.md#4-rerooting).

## N — Interview checks

Why sum depth for root? Depth is exactly its distance to every vertex. Why child size matters after rerooting? The original edge partition remains the same regardless of which endpoint is temporarily root. Why two passes? Sizes need child results;answers need parent results.

## O — Revision and references

Original expanded TreeDynamicChecks passed32,218focused assertions on actual Java17. The test oracle initializes the whole distance matrix before adding undirected edges,avoiding erasing reverse edges. Algorithms/proofs/oracles are original;shared references:[receipts](../../research/source-checks.json). No online acceptance claim.

[Chapter](../README.md) · [Exercises](../CODEC_DP_EXERCISES.md) · [Separate answers](../CODEC_DP_SOLUTIONS.md)

<!-- generated-navigation -->

## Related practice and hints

Exact canonical lesson mappings appear first; remaining entries are **chapter extension practice**, whose output/state requirements may need adaptations. Reported difficulty/tags are secondary metadata; official verification/access unknown.

| Problem | Reported difficulty | Pattern tags | Priority | Estimate | Hints | Learner status |
|---|---|---|---|---|---|---|
| [834. Sum of Distances in Tree](https://leetcode.com/problems/sum-of-distances-in-tree/) | Hard | Tree, Depth-First Search, Graph, Dynamic Programming, Tree DP | Advanced | 65 min | [Three prompts](../../PRACTICE_HINTS.md#834) | Not Started |
| [226. Invert Binary Tree](https://leetcode.com/problems/invert-binary-tree/) | Easy | Tree, Depth-First Search, Breadth-First Search, Binary Tree | Must Do | 25 min | [Three prompts](../../PRACTICE_HINTS.md#226) | Not Started |
| [110. Balanced Binary Tree](https://leetcode.com/problems/balanced-binary-tree/) | Easy | Tree, Depth-First Search, Binary Tree | Must Do | 25 min | [Three prompts](../../PRACTICE_HINTS.md#110) | Not Started |

[Previous lesson](../18-tree-dynamic-programming/README.md) · [Next lesson](../../14-binary-search-trees/01-search-update/README.md) · [Chapter](../README.md) · [Chapter problems](../PROBLEMS.md) · [Main handbook](../../README.md)

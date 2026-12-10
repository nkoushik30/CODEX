# Graph algorithm selection

## A — Purpose and contract

Retrieve the concept, its domain and proof before relying on a condensed template. Graph algorithm selection is a reference for applying already taught methods, with full canonical lessons linked from the chapter.

## B — Key invariant / reasoning

First specify directedness, weightedness and objective. A shortest-path tree need not minimize total tree weight. Negative cycles affect only queries that can reach and leave them appropriately; do not label every graph distance undefined because one disconnected negative cycle exists.

## C — Visual reference

| Requirement | Algorithm | Validity condition |
|---|---|---|
| Fewest edges | BFS | Unit/unweighted |
| Costs0/1 | 0–1 BFS | Every cost0or1 |
| Nonnegative weights | Dijkstra | No negative weights |
| DAG weights, including negative | Topological relaxation | Acyclic directed graph |
| Negative edges | Bellman–Ford | Detect reachable negative cycles |
| All-pairs dense | Floyd–Warshall | Cubic time/quadratic memory; negative-cycle semantics |
| Undirected minimum spanning forest | Kruskal/Prim | Different objective from shortest path |
| Mutual directed reachability | SCC | Condensation is a DAG |
| Capacity transport | Max flow | Conservation and residual network |
| Every edge once | Hierholzer | Euler degree/connectivity conditions |
| Every vertex tour | Held–Karp | Exponential mask state, small n |

## D — How to apply

State the contract, select a row/template, prove its hypothesis for the new input, manually trace the ordinary and boundary examples, then adapt the interface.

## E — Complete Java reference

[Complete Java source](../../18-graphs/examples/GraphAlgorithms.java). New templates are unexecuted; source comments state domains and ownership. [Full handbook](../../README.md) contains pattern-specific implementations.

## F — Two normal and boundary examples

Edges0→1cost2,0→2cost5,1→2cost1 give distance0→2=3 under Dijkstra. Unweighted0–1–2 gives BFS distance2. Boundary: unreachable returns the canonical method’s absent state; introducing2→1cost−4 creates a reachable negative cycle and invalidates finite shortest-distance reasoning.

## G — Approach comparison

Compare the straightforward scan/enumeration baseline with the chosen indexed or summarized approach. The table and invariant above identify the condition that permits the improvement.

## H — Complexity

Use the exact bounds in the linked canonical lesson and [complexity table](../03-complexity-tables/README.md). Separate preprocessing, per-operation, auxiliary/output/stack and arbitrary-precision costs.

## I — Recognition

Use this reference when its operation/constraint matches the current task. Verify assumptions rather than matching only a title.

## J — Failure modes

First specify directedness, weightedness and objective. A shortest-path tree need not minimize total tree weight. Negative cycles affect only queries that can reach and leave them appropriately; do not label every graph distance undefined because one disconnected negative cycle exists.

Manual derivations are not execution results. Do not assume an unsupported input domain.

## K — Practice

Use the relevant chapter practice list and the [400-problem index](../../PROBLEM_INDEX.md). All learner statuses remain Not Started; official metadata/access unverified unless a dated official receipt says otherwise.

## L — Worked response

Use0–1BFS, topological relaxation and MST/forest respectively. Dijkstra is unnecessary for0/1weights and invalid with negative edges; shortest paths solve a different objective from spanning-tree total weight.

## M — Exercises

Exercise: choose methods for0/1weights, a negative-weight DAG and undirected total-cost connectivity. [Separate answer](../SOLUTIONS.md#5-graph-selection).

## N — Interview checks

Explain the invariant in one sentence, give a counterexample when a premise is removed, and state time, auxiliary/output and stack costs.

## O — Revision and references

Review after1,3,7,14,30days. These summaries accompany the full lessons, not replace their proofs. [Validation policy](../../VALIDATION_REPORT.md) records the testing waiver.

[Chapter](../README.md) · [Exercises](../EXERCISES.md) · [Answers](../SOLUTIONS.md)

<!-- generated-navigation -->

## Related practice and hints

This topic uses the original chapter exercises rather than assigning unrelated judge problems. Use [mixed collections](../../collections/MIXED.md) for transfer practice and [separate hints](../../PRACTICE_HINTS.md) after identifying the relevant pattern.

[Previous lesson](../04-pattern-table/README.md) · [Next lesson](../06-dp-states/README.md) · [Chapter](../README.md) · [Chapter problems](../PROBLEMS.md) · [Main handbook](../../README.md)

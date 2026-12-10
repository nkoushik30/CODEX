# Advanced graph selection and invariant boundaries

## A — Purpose and contract

Select among SCC condensation, low-link bridges, Euler trails, functional-graph indexing, matching, max flow, A* and Held–Karp. Reuse the complete Chapter18 implementations; graph direction, weights, capacities, terminals and budgets are explicit preconditions. [Connectivity](../../18-graphs/examples/GraphConnectivity.java), [paths](../../18-graphs/examples/GraphPaths.java), [functional graph](../../18-graphs/examples/FunctionalGraph.java), [optimization](../../18-graphs/examples/GraphOptimization.java).

## B — Invariant and correctness

SCC contracts mutual reachability into an acyclic condensation. Undirected low-link values identify when no back route bypasses a DFS edge; edge IDs matter for parallel edges. Hierholzer splices unused-edge cycles. Flow maintains capacity feasibility and conservation; absence of an augmenting path gives a cut certificate. Bipartite matching is unit-capacity flow and yields a minimum vertex-cover certificate. Consistent A* heuristics keep f-cost monotone; Held–Karp stores visited-mask and endpoint because a path cost alone loses future feasibility.

## C — State diagram

```text
model -> feasibility invariant -> optimality certificate
```

## D — Algorithm steps

Classify the required output before choosing an algorithm. Validate graph kind and numeric domains. State a certificate: component partition, cut, edge sequence, matching/cover or reconstructed route. Use the canonical implementation’s explicit budget failure semantics; do not turn a stopped search into a proven optimum.

## E — Java implementation

[Complete Java implementation](../../18-graphs/examples/GraphFlows.java). New sources are generated without compilation/execution; canonical sources retain their historical status. Read declared dependencies and domains before adapting interfaces.

## F — Two normal and boundary traces

Normal flow network s→a3,s→b2,a→b1,a→t2,b→t3 sends5, bounded by source cut capacity5. Matching edges L0-R0,L0-R1,L1-R0 has matching2 via L0-R1,L1-R0. Boundary: no s-to-t route has flow0; an empty matching has size0. Directed SCC {0,1} with edge1→2 condenses to two vertices and one arc, not one connected component.

## G — Baseline and optimized approaches

Brute force enumerates paths, matchings or tours and quickly explodes. Polynomial graph structure solves SCC/flow/matching; exact Hamiltonian tours remain exponential here. A* improves explored work with a valid heuristic but offers no universal exponential-speedup guarantee.

## H — Complexity

SCC/bridges/Euler are O(V+E) with appropriate adjacency. Edmonds–Karp is O(VE²); general Dinic O(V²E), with tighter special cases. Held–Karp O(2^n n²) time/O(2^n n) storage. Canonical implementations add exact arithmetic, output and budget costs.

## I — Recognition

Ask whether the task is reachability, route using every edge, disjoint resource assignment, capacity transport or visiting every vertex. Similar wording can require entirely different state spaces.

## J — Mistakes and failures

Do not use undirected bridges on directed edges, Euler degree rules for Hamiltonian cycles, Dijkstra/A* with negative edges, or a nonadmissible heuristic as a proof of optimality. Distinguish path and cycle closure in TSP.

## K — Practice

LC332 Reconstruct Itinerary, LC1192 Critical Connections in a Network, LC787 Cheapest Flights Within K Stops and LC847 Shortest Path Visiting All Nodes (50–75 minutes). Metadata/access unverified; Not Started.

## L — Worked reasoning

SCC contracts mutual reachability into an acyclic condensation. Undirected low-link values identify when no back route bypasses a DFS edge; edge IDs matter for parallel edges. Hierholzer splices unused-edge cycles. Flow maintains capacity feasibility and conservation; absence of an augmenting path gives a cut certificate. Bipartite matching is unit-capacity flow and yields a minimum vertex-cover certificate. Consistent A* heuristics keep f-cost monotone; Held–Karp stores visited-mask and endpoint because a path cost alone loses future feasibility.

Normal flow network s→a3,s→b2,a→b1,a→t2,b→t3 sends5, bounded by source cut capacity5. Matching edges L0-R0,L0-R1,L1-R0 has matching2 via L0-R1,L1-R0. 

## M — Exercises

8. Work both ordinary examples, then a boundary variant. State the numeric/domain hypotheses and compare the baseline. Use [separate exercises](../EXERCISES.md) before [answers](../SOLUTIONS.md#8-advanced-graphs).

## N — Interview checks

Why does a cut certify a maximum flow? Every feasible flow is at most that cut’s capacity, and the returned feasible flow attains it. Why does Held–Karp need the last vertex? The cost/availability of the next edge depends on that endpoint.

## O — Revision and references

Review on days 1,3,7,14,30. Original derivation/manual traces. Metadata/access remain unverified. No new execution checks were run. [Validation policy](../../VALIDATION_REPORT.md).

[Chapter](../README.md) · [Exercises](../EXERCISES.md) · [Answers](../SOLUTIONS.md)

<!-- generated-navigation -->

## Related practice and hints

This topic uses the original chapter exercises rather than assigning unrelated judge problems. Use [mixed collections](../../collections/MIXED.md) for transfer practice and [separate hints](../../PRACTICE_HINTS.md) after identifying the relevant pattern.

[Previous lesson](../07-string-matching/README.md) · [Next lesson](../09-divide-conquer-dp/README.md) · [Chapter](../README.md) · [Chapter problems](../PROBLEMS.md) · [Main handbook](../../README.md)

# Greedy cheat sheet

| Task | Rule | Proof mechanism | Boundary |
|---|---|---|---|
| Activity count | earliest finish | replace optimum's first interval | touching allowed |
| All intervals/min rooms | reuse earliest free room | peak-overlap lower bound | half-open |
| Platforms | endpoint sweep | exact active count | explicit tie flag |
| Fractional value | highest density | equal-weight exchange | divisible only |
| Unit jobs/profit | high profit, latest slot | nested deadline exchange | unit duration |
| Reach last index | farthest reachable prefix | prefix closure | empty unreachable |
| Minimum jumps | BFS-layer frontier | stays ahead by layer | stalled frontier absent |
| Gas start | discard negative block | every start in block fails | total≥0 |
| Candy | max directional bounds | coordinatewise minimum | equal ratings unconstrained |
| Huffman | merge two smallest | deepest-sibling exchange | single symbol code0 |
| Shipping capacity | greedy predicate+binary search | maximal prefix+monotonicity | positive ordered weights |

Greedy fails without a safe-choice lemma: arbitrary coins,0/1 density knapsack and weighted earliest-finish scheduling are counterexamples. Inputs stay unchanged. Use exact BigInteger ratio/coding costs, widened reach and checked profit. Separate output from auxiliary space. Current predecessor jobs use a conservative quadratic bound, not a claimed union-by-rank complexity.

[Lessons](README.md) · [Exercises](EXERCISES.md) · [Answers](SOLUTIONS.md)

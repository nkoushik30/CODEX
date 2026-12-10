# Greedy feasibility inside monotone binary search

## A — Purpose and contract

Binary search can optimize an answer when feasibility is monotone, even though the feasibility test itself is greedy. The shared Java17 shipping solver requires positive weights, positive days and preserved item order. It returns minimum capacity that ships everything within the allowed days. This lesson connects Chapter07 implementation/proof with greedy-choice reasoning rather than duplicating a second solver.

## B — Invariant and proof

For a fixed capacity C, greedily fill each day with the longest next prefix that fits. After any d days the greedy scan has shipped at least as many leading packages as any feasible d-day arrangement: the first day takes a maximal prefix, then the residual statement follows by induction. Therefore if greedy needs more days, no valid arrangement can fit in the requested count.

Feasibility is monotone because increasing C never invalidates an existing partition. Binary search maintains an interval containing the minimum feasible capacity, testing this exact greedy predicate.

## C — Model

```text
weights[1,2,3,1,1], days4
capacity2 impossible because weight3 cannot fit
capacity3: [1,2] | [3] | [1,1] →3 days≤4
minimum capacity3
```

## D — Steps

Lower bound=max weight; upper bound=sum weights. While low<high, test midpoint with an ordered greedy load scan. If feasible set high=mid; otherwise low=mid+1. Continue to convergence. Do not sort weights: order is part of the contract.

## E — Java implementation

[SearchAlgorithms.java](../../07-searching/examples/SearchAlgorithms.java) methods `minCapacity` and `canShip`; [dedicated search lesson](../../07-searching/04-answer-greedy/README.md) and its tests include shipping and separation-distance applications. Shared implementations avoid conflicting copies. The shipping sum fits long for Java int-array lengths.

## F — Normal and edge dry runs

Normal weights[1,2,3,1,1],days4: low3/high8; mid5 uses2 days →high5; mid4 uses3 →high4; mid3 uses3 →high3, return3. Edge one weight7,days10: low==high7 immediately. Empty weights, nonpositive weights or days≤0 reject; they are not silently treated as capacity0.

## G — Approach comparison

A brute answer scan tries every capacity from max to sum, potentially huge in numeric values. Dynamic programming over cuts can optimize ordered partitions but uses more state. Binary search needs O(log(sum−max+1)) predicate calls; each uses a proved optimal greedy partition for that capacity. An incorrect heuristic predicate breaks the search even if its outputs appear monotone.

## H — Complexity

O(n log(sum−max+1)) time and O(1) auxiliary storage. Greedy scan is O(n); integer capacity bounds and accumulation use long. The bit complexity depends on fixed64-bit arithmetic here; no output list or recursion. The count of days is at most n for tested capacities≥max.

## I — Pattern recognition

“Minimize maximum load” with preserved order and positive sizes often yields an answer predicate. Prove the predicate separately from binary search. Compare with maximizing minimum separation after sorting positions, whose greedy predicate picks the earliest next feasible position.

## J — Mistakes

Do not sort shipping weights, test capacities below max without handling oversized items, use an unproved local packing rule for arbitrary reorderable bin packing, or claim optimal substructure alone establishes the predicate. Removing order changes the problem and can make the simple greedy checker incorrect.

## K — Practice

Shared LC1011 Capacity To Ship Packages Within D Days and410 Split Array Largest Sum, reported Medium/Hard respectively in secondary metadata; Not Started and official verification/access unknown. Keep canonical adapters in Chapter07 and explain the proof connection here.

## L — Worked problem

For[1,2,3,1,1], capacity3 does not need exactly4 days:3≤4 is sufficient. Requiring exactly4 nonempty days would be a different predicate, although with positive items and days≤n, a feasible coarser partition can be split. The current solver permits extra unused days explicitly.

## M — Exercises

1. Derive the search bounds and the first midpoint.
2. Explain why monotonicity is necessary but not enough without exact feasibility.
3. Give a changed unordered-packing contract that breaks this checker. [Answers](../SOLUTIONS.md#8-binary-search).

## N — Interview questions

What does greedy optimize within a predicate? The number of days for a fixed capacity. What does binary search optimize? Capacity. Why two proofs? Predicate exactness and monotonicity/search convergence are separate obligations.

## O — Revision and references

Original proof and implementation; [recorded source receipts](../../research/source-checks.json) distinguish retrieved references from unavailable official metadata. Local tests are not online submissions. This is shared tested instruction, not a claim of new duplicate source coverage.

[Chapter](../README.md) · [Exercises](../EXERCISES.md) · [Answers](../SOLUTIONS.md)

<!-- generated-navigation -->

## Related practice and hints

Exact canonical lesson mappings appear first; remaining entries are **chapter extension practice**, whose output/state requirements may need adaptations. Reported difficulty/tags are secondary metadata; official verification/access unknown.

| Problem | Reported difficulty | Pattern tags | Priority | Estimate | Hints | Learner status |
|---|---|---|---|---|---|---|
| [45. Jump Game II](https://leetcode.com/problems/jump-game-ii/) | Medium | Greedy, Array, Dynamic Programming | Must Do | 40 min | [Three prompts](../../PRACTICE_HINTS.md#45) | Not Started |
| [55. Jump Game](https://leetcode.com/problems/jump-game/) | Medium | Greedy, Array, Dynamic Programming | Must Do | 40 min | [Three prompts](../../PRACTICE_HINTS.md#55) | Not Started |
| [134. Gas Station](https://leetcode.com/problems/gas-station/) | Medium | Greedy, Array | Must Do | 40 min | [Three prompts](../../PRACTICE_HINTS.md#134) | Not Started |

[Previous lesson](../07-huffman/README.md) · [Next lesson](../../18-graphs/01-bellman-ford/README.md) · [Chapter](../README.md) · [Chapter problems](../PROBLEMS.md) · [Main handbook](../../README.md)

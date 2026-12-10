# Chapter 19 — Dynamic Programming

> Instruction for every minimum topic is linked below. Learner checklist boxes remain unchecked. See the coverage matrix for historical versus skipped execution evidence.

## Learning outcomes

By the end of this chapter, explain when its structures and patterns apply, derive correctness from an invariant or recurrence, implement the core operations in Java 17, dry-run normal and boundary inputs, compare brute-force and optimized approaches, and justify time, auxiliary-space and recursion-stack costs.

## Complete minimum topic inventory

- [ ] Overlapping subproblems.
- [ ] Optimal substructure.
- [ ] State definition.
- [ ] State transitions.
- [ ] Base cases.
- [ ] Memoization.
- [ ] Tabulation.
- [ ] Space optimization.
- [ ] Recursion to DP conversion.
- [ ] Pick and not-pick technique.
- [ ] One-dimensional DP.
- [ ] Two-dimensional DP.
- [ ] Multi-dimensional DP.
- [ ] Fibonacci.
- [ ] Climbing stairs.
- [ ] Frog jump.
- [ ] House Robber variations.
- [ ] Grid path problems.
- [ ] Minimum path sum.
- [ ] Unique paths.
- [ ] Triangle DP.
- [ ] Falling path sum.
- [ ] Subset sum.
- [ ] Equal partition.
- [ ] Target sum.
- [ ] 0/1 knapsack.
- [ ] Unbounded knapsack.
- [ ] Bounded knapsack.
- [ ] Coin change.
- [ ] Rod cutting.
- [ ] Longest common subsequence.
- [ ] Longest common substring.
- [ ] Longest increasing subsequence.
- [ ] Patience sorting approach for LIS.
- [ ] Longest decreasing subsequence.
- [ ] Edit distance.
- [ ] Distinct subsequences.
- [ ] Wildcard matching.
- [ ] Regular expression matching.
- [ ] Palindrome DP.
- [ ] Stock buying and selling variations.
- [ ] Matrix chain multiplication.
- [ ] Interval DP.
- [ ] Burst balloons.
- [ ] Partition DP.
- [ ] DP on trees.
- [ ] DP on DAGs.
- [ ] DP on graphs where applicable.
- [ ] Digit DP.
- [ ] Bitmask DP.
- [ ] Traveling Salesman using bitmask DP.
- [ ] State-machine DP.
- [ ] Probability DP.
- [ ] Game theory DP.
- [ ] Rerooting DP.
- [ ] DP optimization techniques.

## Lesson workflow

1. **Model the problem.** Record input size, constraints, required output, mutation rules and edge behavior. Write a small example and draw its state.
2. **Establish a baseline.** Describe a direct solution first; identify the operation that dominates its cost.
3. **Choose an invariant.** State what must remain true before/after each loop, recursion step or data-structure operation. Prove termination and correctness.
4. **Implement and trace.** The `examples/` directory contains standalone Java 17 programs. Match every dry-run table to executable behavior.
5. **Validate.** Cover empty/singleton/duplicate/extreme cases and compare optimized code with a brute-force oracle on generated small inputs when practical.
6. **Practice and review.** Use [chapter problems](PROBLEMS.md), separate [worked solutions](SOLUTIONS.md), [cheat sheet](CHEAT_SHEET.md) and [revision prompts](REVISION.md).

## Correctness and complexity checklist

For each algorithm, state assumptions and a loop/recursion invariant; explain why every valid candidate is considered and why no invalid candidate is returned. Derive the runtime from loop counts or recurrence. Separate auxiliary storage from output storage and count recursive frames. Use `long` when intermediate integer operations can exceed the 32-bit range; do not compare integers by subtraction in a comparator.

## Practice and navigation

- [Problems](PROBLEMS.md) · [Solutions](SOLUTIONS.md) · [Cheat sheet](CHEAT_SHEET.md) · [Revision](REVISION.md)
- [Chapter home](README.md) · [Main handbook](../README.md)

## Detailed lessons with four executable approaches

- [House Robber: suffix states and bounded dependency compression](01-house-robber/README.md)
- [0/1 knapsack: two-dimensional state and descending one-row updates](02-zero-one-knapsack/README.md)

[DpPatterns.java](examples/DpPatterns.java) and [independent subset-oracle tests](tests/DpPatternsChecks.java) cover the base recurrences. The remaining chapter inventory and extension exercises still require dedicated instruction and validation.

## DP state and grid foundations

- [From repeated recursion to a complete DP state](03-state-models/README.md)
- [Fibonacci: literal recursion, top-down memoization and bottom-up tables](04-memo-tabulation/README.md)
- [Space optimization and exact climbing-stairs counts](05-rolling-stairs/README.md)
- [Frog energy and variable-jump stone crossing](06-frog-states/README.md)
- [Two-dimensional grid states and obstacle path counts](07-grid-path-counts/README.md)
- [Signed grid minimum path sums with exact arithmetic](08-grid-minimum-cost/README.md)
- [Triangle and falling-path DP with distinct dependency frontiers](09-triangle-falling/README.md)

[DpBasics.java](examples/DpBasics.java), [FrogCrossing.java](examples/FrogCrossing.java) and [DpGrids.java](examples/DpGrids.java) have standalone mains. Compile with Java17. Counts/signed grid costs use exact BigInteger; frog energy widens absolute differences and returns an immutable path. Both common frog variants are distinguished. [Exercises](EXERCISES.md) and separate [answers](SOLUTIONS.md) cover the derivations; remaining DP inventory still needs expansion.

## Subsets, multiplicities and exact fill

- [Subset sum and equal partition](10-subset-partition/README.md)
- [Exact Target Sum sign counts](11-target-sign-counts/README.md)
- [Unbounded and bounded knapsack](12-unbounded-bounded/README.md)
- [Three distinct coin-change objectives](13-coin-variants/README.md)
- [Mandatory rod exact fill](14-rod-exact-fill/README.md)

[DpSubsetCoins.java](examples/DpSubsetCoins.java) has an executable main. The numeric table cap is an explicit resource contract; zero/negative item and duplicate-denomination policies differ by task and are stated in the lessons. Generic unbounded/rod tasks have local specs rather than invented LeetCode IDs.

## Text and palindrome DP

- [Common subsequences versus substrings](15-lcs-substring/README.md)
- [Edit distance and indexed subsequence counts](16-edit-subsequence-counts/README.md)
- [Separate glob/regex grammars](17-pattern-grammars/README.md)
- [Palindrome subsequences and minimum cuts](18-palindrome-dp/README.md)

[DpText.java](examples/DpText.java) and [DpPalindromes.java](examples/DpPalindromes.java) are standalone Java17 examples. Raw UTF-16 units, exact counts, immutable text witnesses and resource-domain exceptions are explicit contracts. Value-only rolling states do not imply reconstructed edit scripts/partitions. [Exercises](EXERCISES.md) · [Answers](SOLUTIONS.md).

## Monotone and state-machine DP

- [Quadratic LIS/LDS and parents](19-monotone-subsequences/README.md)
- [Minimal tails and binary search](20-patience-tails/README.md)
- [Exact indexed LIS counts](21-lis-counts/README.md)
- [Three-dimensional stock state and trade plans](22-stock-state-model/README.md)
- [Single/unlimited/k transaction limits](23-stock-transaction-limits/README.md)
- [Fee versus cooldown state machines](24-stock-fee-cooldown/README.md)

[DpSequences.java](examples/DpSequences.java) and [DpStocks.java](examples/DpStocks.java) have standalone Java17 mains. Parent witnesses/count identity and full-int comparisons are explicit. Generic stock reconstruction uses(day,remainingSells,holding) with a2million scalar-state guard; optimized value methods use compressed state and no generic-table guarantee. [Exercises](EXERCISES.md) · [Answers](SOLUTIONS.md).

## Remaining DP families — generated without further tests

- [Interval states and matrix chains](25-matrix-chain/README.md)
- [Burst Balloons and last actions](26-burst-balloons/README.md)
- [Prefix partition optimization](27-prefix-partition/README.md)
- [Digit tight/started states](28-digit-dp/README.md)
- [Exact probability/count layers](29-probability-dp/README.md)
- [Game advantage and winning states](30-game-dp/README.md)
- [Implemented optimization invariants](31-dp-optimization/README.md)
- [Shared tree/DAG/graph/reroot DP](32-tree-dag-reroot/README.md)
- [Shared bitmask/Held–Karp DP](33-bitmask-tsp/README.md)

[DpIntervals.java](examples/DpIntervals.java) and [DpAdvanced.java](examples/DpAdvanced.java) provide complete methods and manually derived examples. New code/lessons were not tested after the user explicitly waived further execution. All56 minimum DP topics now have instructional coverage; this is content coverage, not a new validation claim. Complete proof/normal/boundary/complexity/practice sections and separate answers accompany each family.

<!-- generated-chapter-index -->

## Complete subtopic index

- [House Robber: derive the state before compressing it](01-house-robber/README.md)
- [0/1 knapsack: capacity is part of the state](02-zero-one-knapsack/README.md)
- [From repeated recursion to a complete DP state](03-state-models/README.md)
- [Fibonacci: literal recursion, top-down memoization and bottom-up tables](04-memo-tabulation/README.md)
- [Space optimization and exact climbing-stairs counts](05-rolling-stairs/README.md)
- [Frog energy and variable-jump stone crossing](06-frog-states/README.md)
- [Two-dimensional grid states and obstacle path counts](07-grid-path-counts/README.md)
- [Signed grid minimum path sums with exact arithmetic](08-grid-minimum-cost/README.md)
- [Triangle and falling-path DP with distinct dependency frontiers](09-triangle-falling/README.md)
- [Subset feasibility and equal partition with indexed occurrences](10-subset-partition/README.md)
- [Target Sum as exact indexed subset counting](11-target-sign-counts/README.md)
- [Unbounded and bounded knapsack with exact profits](12-unbounded-bounded/README.md)
- [Minimum coins, unordered combinations and ordered sequences](13-coin-variants/README.md)
- [Rod cutting as mandatory exact-fill unbounded DP](14-rod-exact-fill/README.md)
- [Common subsequences versus contiguous common substrings](15-lcs-substring/README.md)
- [Edit distance and exact indexed subsequence counts](16-edit-subsequence-counts/README.md)
- [Full-string glob and restricted regular-expression matching](17-pattern-grammars/README.md)
- [Palindrome subsequences and minimum partition cuts](18-palindrome-dp/README.md)
- [Quadratic LIS/LDS with parent reconstruction](19-monotone-subsequences/README.md)
- [Minimal tails, binary search and real subsequence witnesses](20-patience-tails/README.md)
- [Exact counts of indexed longest increasing subsequences](21-lis-counts/README.md)
- [Three-dimensional stock states and reconstructed trade plans](22-stock-state-model/README.md)
- [Single, unlimited and k-transaction stock profit](23-stock-transaction-limits/README.md)
- [Transaction fees and one-day cooldown as different state machines](24-stock-fee-cooldown/README.md)
- [Interval DP and matrix-chain multiplication](25-matrix-chain/README.md)
- [Burst Balloons: choose the last action inside an interval](26-burst-balloons/README.md)
- [Partition DP with mandatory blocks and signed values](27-prefix-partition/README.md)
- [Digit DP: tight bounds, leading zeros and decimal state](28-digit-dp/README.md)
- [Exact probability DP for dice and bounded random walks](29-probability-dp/README.md)
- [Game-state DP: score difference and winning moves](30-game-dp/README.md)
- [DP optimization by live frontiers, dominance and transition windows](31-dp-optimization/README.md)
- [DP on trees, DAGs and bounded graph-state layers](32-tree-dag-reroot/README.md)
- [Bitmask state DP and exact Traveling Salesman cycles](33-bitmask-tsp/README.md)

## References and evidence

Original explanations and Java implementations accompany the [attributed research references](../REFERENCES.md) and [dated source receipts](../research/source-checks.json). External metadata/access is not verified by local code or index generation. New code after the user’s testing waiver is unexecuted. [Exercises](EXERCISES.md) · [Separate answers](SOLUTIONS.md) · [Practice hints](../PRACTICE_HINTS.md).

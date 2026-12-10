# Greedy choices, optimal substructure and counterexamples

## A — Purpose and contract

Greedy commits to a local choice without later retracting it. It is correct only if that choice can be extended to some optimum. Optimal substructure says an optimal residual solution can complete the chosen prefix; alone it does not prove the local choice safe. State the objective, constraints and tie rules before choosing a sorting key.

## B — Invariant and proof

Exchange proof template: take an arbitrary optimum O; if it does not begin with the greedy choice g, replace its first choice by g without reducing quality or breaking feasibility. Remove g and solve the residual instance by induction. A stays-ahead proof instead compares greedy's progress with every competitor after the same number of steps. A lower-bound proof exhibits a bound that greedy meets.

The exchange must preserve the actual objective. Replacing an activity by an earlier-finishing activity preserves count, but may reduce total reward, so the same proof does not solve weighted interval scheduling.

## C — Model

```text
optimum O:  [o1][optimal suffix]
greedy G:   [g ][suffix still feasible because finish(g)≤finish(o1)]
exchange only establishes the problem whose feasibility/objective survive
```

## D — Steps

Define a candidate rule and produce counterexamples before coding. If none is found, state the precise exchange or domination lemma. Prove the residual problem has the same form. Check ties, empty inputs and numerical domains. Validate small instances against exhaustive search or DP rather than against the same greedy rule.

## E — Java implementation

[GreedyScheduling.java](../examples/GreedyScheduling.java) supplies earliest-finish selection and latest-slot jobs; [FractionalKnapsack.java](../examples/FractionalKnapsack.java) uses a density exchange. The independent tests use all interval/job subsets and all fractional LP vertices.

```bash
javac --release 17 -d /tmp/greedy DSA/17-greedy/examples/*.java DSA/17-greedy/tests/*.java
java -cp /tmp/greedy GreedyScheduleChecks
```

## F — Normal and edge dry runs

Successful rule: intervals[0,3],[1,2],[2,4],[4,5]. Earliest finish chooses[1,2], then[2,4], then[4,5], count3; starting with[0,3] would allow only one later interval. Edge no intervals gives count0 and no exchange step.

Failed rule: minimum coins for amount6 with denominations1,3,4. Largest-first picks4+1+1, count3, while3+3 has count2. Boundary amount0 uses zero coins under either method; passing that boundary does not establish the rule for other amounts. This coin rule is a counterexample, not an implemented general-purpose solver here.

## G — Approach comparison

Exhaustive search considers all feasible candidates and can establish small optima. DP caches overlapping residual states and compares choices. Greedy removes alternatives only after proving one is safe. Weighted interval scheduling,0/1 knapsack and arbitrary coin systems generally require richer state/choice comparison than their similar-looking greedy variants.

## H — Complexity

Proof technique does not determine runtime: count sorting, scans and heap operations in the implementation. Earliest-finish selection is O(n log n); an unjustified local rule can run in O(n) and still be wrong. Exhaustive validation is exponential but deliberately restricted to small test instances.

## I — Pattern recognition

A strong sign is a choice that dominates alternatives while leaving the residual instance no harder. Examples: earlier finish leaves at least as much time; greater fractional density yields at least as much value per transferred unit; minimum available resource count provides a matching lower bound.

## J — Mistakes

Do not assert that “local optimum gives global optimum” without a lemma. An optimal subproblem can exist even when the first greedy choice is wrong. A random test campaign supports implementation behavior but cannot replace the proof over all valid inputs.

## K — Practice

Derive exchange proofs for activity selection and divisible knapsack before attempting LC435 or55. Practice IDs/titles/difficulties are reported from secondary data; all learner statuses remain Not Started. No fabricated problem ID is assigned to a local counterexample.

## L — Worked problem

0/1 capacity50, items(weight,value)=(10,60),(20,100),(30,120): density-first whole items take the first two, value160, leaving20 capacity. Taking items20+30 yields220. Divisibility changes the problem: it allows20/30 of the last item and reaches240. The same input separates two contracts.

## M — Exercises

1. Identify the exact broken exchange in the coin example.
2. Give a weighted interval example where maximizing count loses reward.
3. Distinguish a proof of safe choice from optimal substructure. [Answers](../SOLUTIONS.md#1-proof-and-counterexamples).

## N — Interview questions

Can greedy be verified only by examples? No. Can DP have optimal substructure while greedy fails? Yes. What must a tie rule preserve? Feasibility and the proof's objective; deterministic output is useful but not sufficient.

## O — Revision and references

Original proof and implementation; [recorded source receipts](../../research/source-checks.json) distinguish retrieved references from unavailable official metadata. Local tests are not online submissions. Review the assumptions whenever a problem changes from count to weight, divisible to indivisible, or path to cycle.

[Chapter](../README.md) · [Exercises](../EXERCISES.md) · [Answers](../SOLUTIONS.md)

<!-- generated-navigation -->

## Related practice and hints

Exact canonical lesson mappings appear first; remaining entries are **chapter extension practice**, whose output/state requirements may need adaptations. Reported difficulty/tags are secondary metadata; official verification/access unknown.

| Problem | Reported difficulty | Pattern tags | Priority | Estimate | Hints | Learner status |
|---|---|---|---|---|---|---|
| [45. Jump Game II](https://leetcode.com/problems/jump-game-ii/) | Medium | Greedy, Array, Dynamic Programming | Must Do | 40 min | [Three prompts](../../PRACTICE_HINTS.md#45) | Not Started |
| [55. Jump Game](https://leetcode.com/problems/jump-game/) | Medium | Greedy, Array, Dynamic Programming | Must Do | 40 min | [Three prompts](../../PRACTICE_HINTS.md#55) | Not Started |
| [134. Gas Station](https://leetcode.com/problems/gas-station/) | Medium | Greedy, Array | Must Do | 40 min | [Three prompts](../../PRACTICE_HINTS.md#134) | Not Started |

[Previous lesson](../../16-backtracking/08-graph-constraints-bound/README.md) · [Next lesson](../02-interval-resources/README.md) · [Chapter](../README.md) · [Chapter problems](../PROBLEMS.md) · [Main handbook](../../README.md)

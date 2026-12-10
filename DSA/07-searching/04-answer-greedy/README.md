# Binary search on answers, minimum/maximum feasibility and greedy checks

## A — Purpose and contract

Optimization can become a monotone decision search. firstFeasible accepts a pure false→true predicate; lastFeasible a pure true→false predicate on an inclusive nonnegative long interval. OptionalLong represents no feasible value. The bounds/predicate promises are trusted. Concrete examples are minimum shipping capacity in fixed item order and maximum minimum separation among selected positions.

## B — Invariant and correctness

First search checks the high endpoint; if false under monotonicity none qualifies. Otherwise keep an interval containing the first true, using lower middle and high=mid on true, low=mid+1 on false. Last checks low and uses upper middle, low=mid on true, high=mid−1 on false. Upper middle is essential for progress when low is retained. Nonnegative bounds ensure high−low fits long.

Shipping greedy fills the earliest day as much as capacity permits. Any feasible ordered partition cannot finish its first day later; shifting its boundary to the greedy end leaves no more suffix work. Inductively greedy uses the fewest days for that capacity, and higher capacity cannot worsen feasibility. Placement greedily selects the earliest allowed next coordinate; replacing any feasible selection by an earlier legal coordinate leaves at least as much room for later selections. Larger separation cannot improve feasibility. These proofs justify the predicates before binary search.

## C — Model

```text
minimum capacity: false false | true true
maximum separation: true true | false false
binary search finds the transition; greedy proves each feasibility answer
```

## D — Steps

Validate nonnegative low≤high and a consistent predicate. Shipping bounds max(weight)..sum(weight), weights strictly positive/nonempty and days>0; preserve order. Placement sorts a copy, requires2≤count≤n, permits duplicate coordinates and distance0, searches0..last−first in long. Use pure deterministic predicates, not mutable/cached state that changes answers between calls.

## E — Complete Java

[SearchExtensions.java](../examples/SearchExtensions.java): firstFeasible,lastFeasible,maximumMinimumDistance/canPlace. [SearchAlgorithms.java](../examples/SearchAlgorithms.java): minCapacity/canShip. [AnswerSearchChecks.java](../tests/AnswerSearchChecks.java) independently enumerates every contiguous shipping partition and selected-position subset on small cases; [SearchChecks.java](../tests/SearchChecks.java) checks every transition and full-long boundary arithmetic.

## F — Normal and boundary dry runs

First predicate x≥7 on0..10: mid5 false→low6;8 true→high8;7 true→high7;6 false→low7, result7. Last predicate x≤7: upper mid5 true→low5;8 false→high7;6 true→low6;7 true→low7. Tricky all false→empty after endpoint check; singleton true→that endpoint; full0..MAX interval tests last cutoff MAX−1 without high−low+1 overflow.

Shipping normal[1,2,3,1,1],days4: bounds3..8; cap5 uses2 days→high5;cap4 uses3→high4;cap3 uses3→high3, answer3. Tricky[MAX,MAX],days1 needs4294967294L, not an overflowing int sum; days2 needsMAX. Invalid empty/zero weights reject.

Placement normal[1,2,3,4,7],count3: upper middle3 permits1,4,7→low3;5 permits only1,7→high4;4 still only2→high3, answer3. Tricky[7,7,7],count3 gives0; [MIN,MAX],count2 gives4294967295L. Input remains unchanged because sorting uses a copy.

## G — Approaches

Scanning every answer can be O(range*predicateCost). Binary search reduces predicate calls to O(log(range+1)). A greedy predicate is not automatically correct; exhaustive search provides a test oracle and a proof is still required. Dynamic programming may be necessary when order/cost constraints invalidate greedy earliest choices.

## H — Complexity

Generic O(C*log(R+1)) predicate work, O(1) search storage (predicate storage separate), where C is evaluation cost. Shipping O(n log(sum−max+1))/O(1). Placement O(n log n+n log(width+1)) time/O(n) sorted copy. Each greedy scan O(n). Long target/coordinate bounds are promoted before subtraction; full signed arbitrary low/high is outside the generic nonnegative contract.

## I — Recognition

“Minimum capacity/time to make feasible” often produces false→true. “Maximum minimum gap/quality” often true→false. Identify a provable decision rule, monotonicity and finite initial bounds before coding optimization search.

## J — Common mistakes

Do not reverse predicate direction, retain low with a lower middle in a last-true loop, use an invalid greedy checker, omit predicate cost, sort shipping weights (which changes required order), or claim any predicate can be binary-searched. Empty OptionalLong is distinct from feasible0.

## K — Practice

[1011. Capacity To Ship Packages Within D Days](https://leetcode.com/problems/capacity-to-ship-packages-within-d-days/) (reported Medium), [1552. Magnetic Force Between Two Balls](https://leetcode.com/problems/magnetic-force-between-two-balls/) (Medium), [875. Koko Eating Bananas](https://leetcode.com/problems/koko-eating-bananas/) (Medium), [410. Split Array Largest Sum](https://leetcode.com/problems/split-array-largest-sum/) (Hard). Official metadata/access unverified. Must Do1011/1552, Recommended875/410;40–50 minutes; Not Started. Each extension needs its exact feasibility/domain proof.

## L — Worked task

Local1011 summary[1,2,3,1,1],days4 cannot use capacity<3 because a single weight3 must fit, and capacity3 is feasible with three days. This lower bound plus feasible construction proves optimality. Local1552[1,2,3,4,7],m3 chooses1,4,7 with gap3; testing gap4 fails greedily and by earliest-placement proof.

## M — Exercises

1. Implement both predicate directions, including none/all/singleton/full-long cases.
2. Compare shipping/placement with exhaustive partitions/subsets and prove greedy choices independently of search. [Answers](../SOLUTIONS.md).

## N — Interview checks

Why endpoint precheck? Establish feasibility existence under monotonicity. Why upper middle for last? Retaining low must still shrink. Does greedy imply monotone? No, prove both separately. Why no sorting shipping? Order is part of its problem.

## O — Revision and references

Derive decision, monotonicity, bounds, direction and checker complexity. CP binary-search-on-answer reference retrieved2026-12-09; [receipt](../../research/source-checks.json). Concrete greedy proofs/code are original.

[Chapter](../README.md) · [Exercises](../EXERCISES.md) · [Solutions](../SOLUTIONS.md) · [Handbook](../../README.md)

<!-- generated-navigation -->

## Related practice and hints

Exact canonical lesson mappings appear first; remaining entries are **chapter extension practice**, whose output/state requirements may need adaptations. Reported difficulty/tags are secondary metadata; official verification/access unknown.

| Problem | Reported difficulty | Pattern tags | Priority | Estimate | Hints | Learner status |
|---|---|---|---|---|---|---|
| [875. Koko Eating Bananas](https://leetcode.com/problems/koko-eating-bananas/) | Medium | Array, Binary Search | Must Do | 40 min | [Three prompts](../../PRACTICE_HINTS.md#875) | Not Started |
| [1011. Capacity To Ship Packages Within D Days](https://leetcode.com/problems/capacity-to-ship-packages-within-d-days/) | Medium | Array, Binary Search | Must Do | 40 min | [Three prompts](../../PRACTICE_HINTS.md#1011) | Not Started |
| [410. Split Array Largest Sum](https://leetcode.com/problems/split-array-largest-sum/) | Hard | Greedy, Array, Binary Search, Dynamic Programming, Prefix Sum | Must Do | 65 min | [Three prompts](../../PRACTICE_HINTS.md#410) | Not Started |
| [1552. Magnetic Force Between Two Balls](https://leetcode.com/problems/magnetic-force-between-two-balls/) | Medium | Array, Binary Search, Sorting | Recommended | 40 min | [Three prompts](../../PRACTICE_HINTS.md#1552) | Not Started |

[Previous lesson](../03-peaks-ternary/README.md) · [Next lesson](../05-sqrt-exponential/README.md) · [Chapter](../README.md) · [Chapter problems](../PROBLEMS.md) · [Main handbook](../../README.md)

# Burst Balloons: choose the last action inside an interval

## A — Purpose and contract

Burst every nonnegative int balloon, gaining current left value×its value×current right value, with external boundaries1. balloons returns exact coins and an immutable order of ORIGINAL indices. Empty has0/empty; cap160 balloons. The mandatory all-burst contract includes zero balloons.

## B — State and correctness

Choose the LAST balloon k inside open interval(left,right). Before it bursts, boundaries left/right are still present and every other interior balloon is gone, so its final gain is a[left]·a[k]·a[right]. Left/right subinterval scores are independent while those boundaries remain fixed. Thus B(left,right)=max(B(left,k)+B(k,right)+boundaryProduct). Empty interiors cost0. This reverses the tempting but unstable “choose first” decision whose neighbors would depend on all later choices.

## C — State diagram

```text
[3,1,5,8] with boundaries1
burst original indices[1,2,0,3]
gains15,120,24,8 →167
```

## D — Algorithm steps

Add boundary1s, fill increasing interval gaps, try each final k and retain the best/last index. Reconstruct postorder: emit the left subinterval order, right subinterval order, then k. Explicit stack tasks implement that order without recursion.

## E — Executable Java

[DpIntervals.java](../examples/DpIntervals.java) contains the complete Java17 implementations and mains. New material is generated under the testing waiver; traces below are worked derivations, not new execution claims.

## F — Normal and boundary dry runs

Normal burst1(index1) earns3·1·5=15; then5 earns3·5·8=120; then3 earns24; then8 earns8: total167. Boundary one balloon5 earns1·5·1=5; empty earns0. All zeros still require all indices in the returned order and earn0, so a zero-score first candidate must initialize a legal split.

## G — Approaches

Enumerating every burst permutation is a factorial baseline. First-burst choices fail to expose fixed independent neighbors; last-burst intervals do. Matrix-chain DP also uses intervals but minimizes a different split expression.

## H — Complexity

O(n³) BigInteger operations/O(n²) state and O(n) order. Products of three int values may exceed long; widen factors into BigInteger before multiplication. Order entries are original indices, not shrinking-list positions. No JVM recursion.

## I — Recognition

If removing an item changes its neighbors, ask whether choosing the final action restores fixed boundary information. The useful state may run backward conceptually while reconstruction runs forward.

## J — Mistakes and failures

Do not use original immediate neighbors for every burst, emit k before its subproblems, return dynamic list positions, leave split uninitialized when every score is0, or accept negative input under a proof that only covers nonnegative balloons.

## K — Practice

LC312 Burst Balloons, reported Hard;60minutes, metadata/access unverified. The generic method is the complete exact implementation; new execution testing is skipped.

## L — Worked reasoning

At the final global burst8, left/right boundaries are1/1 and its gain8. The earlier3/1/5 interval was optimized while8 remained its right boundary. That is why the subproblem still knows the correct120 gain for5.

## M — Exercises

26. Trace the four gains and explain fixed boundaries for the last action. [Answers](../SOLUTIONS.md#26-balloons).

## N — Interview checks

Why postorder reconstruction? k must be last in its interval. Does the returned sequence visit every original index once? That is the witness contract. Is an MST/greedy product rule applicable? No such safe-choice proof is supplied.

## O — Revision and references

Original derivations and manually worked traces. Further execution/testing was explicitly skipped at the user’s request on2026-12-10. Historical checks of reused examples remain historical, not a claim about newly generated code. See [validation policy](../../VALIDATION_REPORT.md), [actual research receipts](../../research/source-checks.json) and [references](../../REFERENCES.md).

[Chapter](../README.md) · [Exercises](../EXERCISES.md) · [Separate answers](../SOLUTIONS.md)

<!-- generated-navigation -->

## Related practice and hints

Exact canonical lesson mappings appear first; remaining entries are **chapter extension practice**, whose output/state requirements may need adaptations. Reported difficulty/tags are secondary metadata; official verification/access unknown.

| Problem | Reported difficulty | Pattern tags | Priority | Estimate | Hints | Learner status |
|---|---|---|---|---|---|---|
| [312. Burst Balloons](https://leetcode.com/problems/burst-balloons/) | Hard | Array, Dynamic Programming | Must Do | 65 min | [Three prompts](../../PRACTICE_HINTS.md#312) | Not Started |
| [121. Best Time to Buy and Sell Stock](https://leetcode.com/problems/best-time-to-buy-and-sell-stock/) | Easy | Array, Dynamic Programming | Must Do | 25 min | [Three prompts](../../PRACTICE_HINTS.md#121) | Not Started |
| [70. Climbing Stairs](https://leetcode.com/problems/climbing-stairs/) | Easy | Memoization, Math, Dynamic Programming | Must Do | 25 min | [Three prompts](../../PRACTICE_HINTS.md#70) | Not Started |

[Previous lesson](../25-matrix-chain/README.md) · [Next lesson](../27-prefix-partition/README.md) · [Chapter](../README.md) · [Chapter problems](../PROBLEMS.md) · [Main handbook](../../README.md)

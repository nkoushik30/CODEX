# Exact probability DP for dice and bounded random walks

## A — Purpose and contract

Probability stores a reduced exact rational numerator/positive denominator in0..1. fairDice counts a target sum from independent fair dice with faces1..sides; fairDiceWindow is the optimized same event. stayOnLine chooses independent left/right steps and asks that every prefix stay inside0..positions−1. Dimensions/transition guards reject excessive domains. No floating rounding is used.

## B — State and correctness

Dice C(d,t)=sum of C(d−1,t−face) over legal faces, with C(0,0)=1. Different final faces partition outcomes; divide exact count by sides^dice. Zero dice/total0 has probability1, impossible sums0.

Walk W(step,pos) counts valid prefixes ending at pos; arrivals come from neighboring in-bounds previous positions. Invalid moves contribute0 and remain failures; they are not renormalized away. Sum surviving final counts and divide by2^steps. The denominator includes all original equally likely choices, not only the surviving ones.

## C — State diagram

```text
2d6 sum7:6outcomes/36 =1/6
line positions3,start1,steps2: LR,RL survive; LL,RR fail
probability2/4 =1/2
```

## D — Algorithm steps

Build exact count layers, apply valid predecessor transitions, then reduce the final fraction by gcd. Dice work caps distinguish direct face scanning from a sliding-window transition; dimension checks occur before potentially large work products. A zero-step walk returns1; one-position line with positive steps returns0.

## E — Executable Java

[DpAdvanced.java](../examples/DpAdvanced.java) contains complete standalone Java17 methods/mains, generated without execution testing as requested.

## F — Normal and boundary dry runs

Normal two fair six-sided dice,sum7 has1/6 in both methods. Boundary0dice,sum0 is1,0dice,sum1 is0; one-sided dice at their forced sum have1. Walk normal3positions/start1/2steps has1/2. Boundary0steps has1; a single-position line with any positive step has0.

## G — Approaches

Enumerate all face tuples or step-choice bit strings for a conceptual baseline. DP shares equal(prefix-length,current-sum/position) states. For conditional probability given survival, one would divide by a different event count; that is not the implemented unconditional query.

## H — Complexity

Direct dice O(D·T·min(sides,T)) exact additions/O(T) states; denominator bit length O(D log sides). Window method O(DT), explained next. Walk O(steps·positions) additions/O(positions) states, denominator2^steps. Counts and reduced rational payloads have nonconstant bit costs. Explicit caps do not certify execution.

## I — Recognition

A fixed number of independent choices leading to equivalent future states suggests outcome-count DP. Preserve probability mass lost through invalid transitions unless the question explicitly conditions on survival.

## J — Mistakes and failures

Do not divide/round at every transition, renormalize boundary moves, treat no valid outcome as missing probability data, compute exponential sample-space size in int/long, or initialize positive dice to an empty-sum count1.

## K — Practice

Local fair-dice and random-walk tasks. State whether dice are fair/independent and whether a walk may leave/reenter; this API requires never leaving. No mismatched judge problem is claimed as an exact adapter.

## L — Worked reasoning

For the line example, LR andRL end at1 and stayed inside. LL/RR exited on the second step. Conditioning each boundary step to choose only the legal direction would falsely make survival certain instead of1/2.

## M — Exercises

29. Derive count/sample-space fractions and manually enumerate the two examples. [Answers](../SOLUTIONS.md#29-probability).

## N — Interview checks

Why exact counts first? They preserve all combinatorial mass before one final rational reduction. Does a probability0 require an enormous denominator? No, it reduces to0/1.

## O — Revision and references

Original derivations and manually worked traces. Further execution/testing was explicitly skipped at the user’s request on2026-12-10. Historical checks of reused examples remain historical, not a claim about newly generated code. See [validation policy](../../VALIDATION_REPORT.md), [actual research receipts](../../research/source-checks.json) and [references](../../REFERENCES.md).

[Chapter](../README.md) · [Exercises](../EXERCISES.md) · [Separate answers](../SOLUTIONS.md)

<!-- generated-navigation -->

## Related practice and hints

Exact canonical lesson mappings appear first; remaining entries are **chapter extension practice**, whose output/state requirements may need adaptations. Reported difficulty/tags are secondary metadata; official verification/access unknown.

| Problem | Reported difficulty | Pattern tags | Priority | Estimate | Hints | Learner status |
|---|---|---|---|---|---|---|
| [121. Best Time to Buy and Sell Stock](https://leetcode.com/problems/best-time-to-buy-and-sell-stock/) | Easy | Array, Dynamic Programming | Must Do | 25 min | [Three prompts](../../PRACTICE_HINTS.md#121) | Not Started |
| [70. Climbing Stairs](https://leetcode.com/problems/climbing-stairs/) | Easy | Memoization, Math, Dynamic Programming | Must Do | 25 min | [Three prompts](../../PRACTICE_HINTS.md#70) | Not Started |
| [53. Maximum Subarray](https://leetcode.com/problems/maximum-subarray/) | Medium | Array, Divide and Conquer, Dynamic Programming | Must Do | 40 min | [Three prompts](../../PRACTICE_HINTS.md#53) | Not Started |

[Previous lesson](../28-digit-dp/README.md) · [Next lesson](../30-game-dp/README.md) · [Chapter](../README.md) · [Chapter problems](../PROBLEMS.md) · [Main handbook](../../README.md)

# Prefix products with zeros and exact arithmetic

## A — Purpose and contract

Products differ from sums: division cannot cancel a zero prefix. This lesson offers checked long products for every prefix and an exact BigInteger range ProductIndex using nonzero products plus zero counts. All int values, including negatives/zero, are valid. Empty range product is1. Inputs are non-null/unmodified.

## B — Invariant and correctness

Checked prefix Q[0]=1,Q[i+1]=Q[i]*a[i] is correct by induction; if any required prefix is unrepresentable, throw, even if later zeros would reset it. For ProductIndex, N[i] is the product of nonzero values before i and Z[i] counts zeros. If Z[right]>Z[left], range product is0. Otherwise N[right]/N[left] is exact because every factor before left cancels and no range factor is zero. N[left] is never0, so division is always defined. Sign cancellation follows ordinary integer multiplication/division.

## C — Model

```text
values        [2,0,-3,4]
nonzero N   1,2,2,-6,-24
zeros Z     0,0,1,1,1
[2,4): -24/2=-12 ; [0,3): zero count1 ->0
```

## D — Steps

Build checked long output using Math.multiplyExact. For arbitrary exact ranges build BigInteger nonzero prefix products and int zero counts; query zero difference first, else divide exactly. Do not claim the arbitrary-precision arithmetic has constant bit cost.

## E — Complete Java

[PrefixExtensions.java](../examples/PrefixExtensions.java): checkedPrefixProducts and ProductIndex. [PrefixRangeChecks.java](../tests/PrefixRangeChecks.java) directly multiplies every tested range with BigInteger and verifies exact prefixes versus required overflow rejection. It includes large products, zeros and signs.

## F — Normal and boundary dry runs

Normal[2,0,−3,4]: checked actual prefixes[1,2,0,0,0]; nonzero/zero indexes match the diagram. Range[2,4) is−12, while[0,3) is0. Tricky[MAX,MAX,3,0]: the third actual prefix exceeds long, so checked construction throws before the later zero; ProductIndex still supports every query exactly. Empty input builds N=[1],Z=[0], and product[0,0)=1. [-2,-3] has positive whole product6 and negative single products.

## G — Approaches

Direct multiplication costs O(range length) factor operations and handles zeros naturally. Exact prefix indexes reduce queries to one zero-count subtraction and one division but retain potentially large values. Modular products need inverses and conditions such as coprimality; they do not give these exact signed integer outputs. Division of actual zero-valued prefixes is invalid, so a zero counter/nonzero product is necessary for this formulation.

## H — Complexity

Checked word prefixes Θ(n) time/O(n) space until any exception. ProductIndex stores O(n) references, but prefixes can grow Θ(n) bits each, yielding Θ(n²) total stored bits in worst-case fixed-int-factor sequences. Build time is the sum of big-integer multiplication costs; a query uses a big division, not bit-level O(1). Zero ranges return0 after O(1) counter work. State arithmetic model rather than hiding large-integer costs.

## I — Recognition

Many static exact range products, zeros and signs suggest a nonzero/zero index only when its memory tradeoff is appropriate. Exclusion products are related but have a different output and possible long-representability conditions; see [Array products](../../01-arrays/07-products-and-water/README.md).

## J — Common mistakes

Never divide by an actual zero prefix, assume every prefix fits because the final product does, or call BigInteger operations constant time. Checked prefix rejection is about every required prefix, not just the final value. An empty product is1, unlike an empty sum0.

## K — Practice

[238. Product of Array Except Self](https://leetcode.com/problems/product-of-array-except-self/) (reported Medium) is a related exclusion task with its own substantive array solution. Official metadata/access unverified; Recommended,35 minutes; Not Started. Original zero-aware range exercises below directly test this API; final practice breadth remains under audit.

## L — Worked task

Answer range[2,4) of[2,0,−3,4]. Actual prefixes are0 at both boundaries and cannot be divided; nonzero prefixes−24 and2 give−12 because the range's zero difference is0. For[1,4), zero difference1 proves0 before division. This shows why merely using BigInteger for actual zero prefixes does not solve the cancellation problem.

## M — Exercises

1. Compare ProductIndex with direct BigInteger multiplication for every short range, including empty/zero/signed cases.
2. Test checked products where an early prefix overflows but a later zero makes the final product0; explain the deliberate rejection. [Answers](../SOLUTIONS.md).

## N — Interview checks

Why zero counts? They identify exactly when product must be0. Why nonzero prefixes? Their ratios are defined. Is query O(1)? Only a constant number of arbitrary-precision operations, not constant bit time. Why two APIs? They expose different numeric/output storage contracts.

## O — Revision and references

Remember empty1, zero-count branch, exact cancellation and bit complexity. Implementations/explanations are original. [Array product proof](../../01-arrays/07-products-and-water/README.md), [research limits](../../REFERENCES.md).

[Chapter](../README.md) · [Exercises](../EXERCISES.md) · [Solutions](../SOLUTIONS.md) · [Handbook](../../README.md)

<!-- generated-navigation -->

## Related practice and hints

Exact canonical lesson mappings appear first; remaining entries are **chapter extension practice**, whose output/state requirements may need adaptations. Reported difficulty/tags are secondary metadata; official verification/access unknown.

| Problem | Reported difficulty | Pattern tags | Priority | Estimate | Hints | Learner status |
|---|---|---|---|---|---|---|
| [238. Product of Array Except Self](https://leetcode.com/problems/product-of-array-except-self/) | Medium | Array, Prefix Sum | Must Do | 40 min | [Three prompts](../../PRACTICE_HINTS.md#238) | Not Started |
| [724. Find Pivot Index](https://leetcode.com/problems/find-pivot-index/) | Easy | Array, Prefix Sum | Must Do | 25 min | [Three prompts](../../PRACTICE_HINTS.md#724) | Not Started |
| [303. Range Sum Query - Immutable](https://leetcode.com/problems/range-sum-query-immutable/) | Easy | Design, Array, Prefix Sum | Must Do | 25 min | [Three prompts](../../PRACTICE_HINTS.md#303) | Not Started |

[Previous lesson](../01-prefix-relations/README.md) · [Next lesson](../03-difference-updates/README.md) · [Chapter](../README.md) · [Chapter problems](../PROBLEMS.md) · [Main handbook](../../README.md)

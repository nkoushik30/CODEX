# Positive-product windows with pre-multiplication overflow guards

## A — Positivity makes suffixes safe

Count nonempty contiguous ranges whose product is strictly below a long threshold. Inputs must be strictly positive ints, so every value≥1. Removing a left factor cannot increase a product; every suffix of a valid window is valid. Zeros/negative factors change the monotonicity and are explicitly rejected, even when threshold≤1.

Products can exceed long long before the mathematical answer count does. Checking after multiplication is too late. This method keeps each stored product below threshold using division-based bounds before multiplying.

## B — Invariant and proof

Before processing right, product equals the product of[left,right), possibly empty with product1. If current value≥threshold, every range including it is invalid (other factors≥1), so reset left to right+1/product1. Otherwise while product>(threshold−1)/value, remove the old left factor. Because all factors are positive and represented product is exact, division removes it exactly. Once the guard is false, product*value≤threshold−1≤Long.MAX_VALUE, so multiplication is safe and the current range is valid.

Every suffix starting left..right has no larger product. Earlier starts were invalid before removal and remain invalid after future positive multiplication, so right−left+1 is exactly the number of valid ranges ending here. Threshold≤1 has no positive-product solution.

## C — Model

```text
want product * incoming < K
positive integers => product <= floor((K-1)/incoming)
check division first, multiply only after shrinking
```

## D — Steps

Validate all factors>0, handle K≤1, then for each value reset if it alone is too large; otherwise shrink before multiplying with the guard above, multiply and add current valid suffix count. Use long for product/count/threshold. Do not logarithm-transform and compare floating values when exact strict-boundary results are required.

## E — Java

[WindowApplications.java](../examples/WindowApplications.java): countProductLessThan. [WindowChecks.java](../tests/WindowChecks.java) independently multiplies every candidate range with BigInteger, including several MAX_VALUE factors and Long.MAX_VALUE thresholds. The oracle is exact and does not share the guarded-window arithmetic. All arrays are unchanged.

## F — Two dry runs

Normal[10,5,2,6],K100:

| right/value | Guard/removal | product after | left | Added | Total |
|---|---|---:|---:|---:|---:|
| 0/10 | 1≤99/10 | 10 | 0 | 1 | 1 |
| 1/5 | 10≤99/5 | 50 | 0 | 2 | 3 |
| 2/2 | 50>99/2; divide10→5 | 10 | 1 | 2 | 5 |
| 3/6 | 10≤99/6 | 60 | 1 | 3 | 8 |

Tricky[1,1],K2 keeps product1 and adds1+2=3. K1 returns0. A value equal to K invalidates every range crossing it and resets. With three MAX_VALUEs,KLong.MAX_VALUE, two-factor product fits but three-factor product does not; the guard removes an earlier factor before the third multiplication. BigInteger oracle checks the exact count. Zero rejects rather than causing division-by-zero or silently using a different domain.

## G — Approaches

Brute BigInteger enumeration is O(n²) products plus arbitrary-precision cost and is useful as a correctness reference. Naive long multiplication can overflow. Exact predivision plus monotone shrinking gives O(n) word operations for this positive domain. Supporting zeros can split/count zero-containing ranges under a separate proof; supporting signed values needs a different algorithm, not this window unchanged.

## H — Complexity

Θ(n) time including validation, O(1) extra space; left advances at most n. Division/multiplication are bounded long word operations in this model. Result count≤n(n+1)/2 fits long for int-indexed arrays. The BigInteger oracle has a different complexity and is not included in the algorithm's O(n) claim.

## I — Recognition

A positive product threshold plus contiguous range suggests monotone windows. Exact strict inequality suggests K−1 guarded arithmetic. Arbitrary signs/zeros require a domain check and new reasoning. [Nonnegative sums](../01-fixed-variable/README.md) use additive rolling state and a different guard.

## J — Pitfalls

Do not multiply before checking, use K/value for a strict<K condition, treat zeros as positive, ignore K≤1, or use int total counts. Floating logarithms can round near equality. Removal must divide the exact stored product by a factor actually in the current window.

## K — Practice

[713. Subarray Product Less Than K](https://leetcode.com/problems/subarray-product-less-than-k/) (reported Medium), plus original Long.MAX_VALUE/BigInteger comparison exercises. Official metadata/access unverified. Must Do713;35 minutes; Not Started. This single focused candidate is supplemented by exact original exercises rather than unrelated links; final practice breadth remains under audit.

## L — Worked task

Local713 summary[10,5,2,6],100 returns8: singles10,5,2,6; pairs[10,5],[5,2],[2,6]; triple[5,2,6]. Pair[10,5] product50 qualifies; triple[10,5,2] product100 does not because the inequality is strict. The table's contributions1,2,2,3 enumerate the same eight by ending position.

## M — Exercises

1. Compare countProductLessThan with exhaustive BigInteger products on small positive arrays and thresholds≤1/near equality/Long.MAX_VALUE.
2. Explain a three-MAX_VALUE overflow without performing it, and derive why the predivision guard prevents it. State how zero input is handled by this API.

[Answers](../SOLUTIONS.md).

## N — Interview checks

**Why K−1?** Integer strict<K becomes≤K−1. **Why divide first?** Prevents an overflowed intermediate. **Why factors≥1?** Extending cannot reduce product and suffix deletion cannot increase it. **Why not logs?** Exact boundary classification can be lost to rounding.

## O — Revision

Prove the window identity and the multiplication bound independently. Implementations/oracle are original; [Java numeric references](../../research/source-checks.json) support word-range assumptions. [Research limits](../../REFERENCES.md).

[Chapter](../README.md) · [Exercises](../EXERCISES.md) · [Solutions](../SOLUTIONS.md) · [Handbook](../../README.md)

<!-- generated-navigation -->

## Related practice and hints

Exact canonical lesson mappings appear first; remaining entries are **chapter extension practice**, whose output/state requirements may need adaptations. Reported difficulty/tags are secondary metadata; official verification/access unknown.

| Problem | Reported difficulty | Pattern tags | Priority | Estimate | Hints | Learner status |
|---|---|---|---|---|---|---|
| [713. Subarray Product Less Than K](https://leetcode.com/problems/subarray-product-less-than-k/) | Medium | Array, Binary Search, Prefix Sum, Sliding Window | Recommended | 40 min | [Three prompts](../../PRACTICE_HINTS.md#713) | Not Started |
| [239. Sliding Window Maximum](https://leetcode.com/problems/sliding-window-maximum/) | Hard | Queue, Array, Sliding Window, Monotonic Queue, Heap (Priority Queue), Range Query | Must Do | 65 min | [Three prompts](../../PRACTICE_HINTS.md#239) | Not Started |
| [862. Shortest Subarray with Sum at Least K](https://leetcode.com/problems/shortest-subarray-with-sum-at-least-k/) | Hard | Queue, Array, Binary Search, Prefix Sum, Sliding Window, Monotonic Queue, Heap (Priority Queue) | Advanced | 65 min | [Three prompts](../../PRACTICE_HINTS.md#862) | Not Started |

[Previous lesson](../03-frequency-windows/README.md) · [Next lesson](../05-monotonic-deque/README.md) · [Chapter](../README.md) · [Chapter problems](../PROBLEMS.md) · [Main handbook](../../README.md)

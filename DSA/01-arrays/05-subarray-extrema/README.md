# Maximum-sum and maximum-product contiguous subarrays

## A — State must include the endpoint

A subarray is contiguous and nonempty in these tasks. For maximum sum, ask for the best sum ending at each position; for maximum product, a negative factor can turn the smallest product into the largest, so keep both extremes. These are dynamic-programming scans, not arbitrary-subset selection. Prerequisites are recurrence reasoning and signed arithmetic.

Use these patterns for contiguous scores/returns under an endpoint state. If the task asks for a subsequence, a fixed length or a circular subarray, the recurrence/answer changes. The implementation rejects an empty array because no nonempty subarray exists.

## B — Recurrences and correctness

### Kadane's sum

Any nonempty subarray ending at i either starts at i or extends one ending at i−1. Define E(i)=max(a[i],E(i−1)+a[i]); global answer B(i)=max(B(i−1),E(i)). The two cases are exhaustive; the best prior suffix is sufficient because adding the same a[i] preserves order among sums. Seed E(0)=B(0)=a[0], not0, so all-negative inputs remain correct.

### Product extremes

Define Max(i),Min(i) as extreme products of nonempty subarrays ending at i. Each candidate starts with a[i] or extends a prior extreme by a[i]. Multiplication preserves order for positive factors, reverses order for negative factors and collapses to0 for zero; therefore both prior extremes suffice:

`Max(i)=max(a[i],a[i]*Max(i−1),a[i]*Min(i−1))`

`Min(i)=min(a[i],a[i]*Max(i−1),a[i]*Min(i−1))`.

Compute both products from the **old** states before overwriting either. Global best is the maximum Max over all endpoints. Induction proves the endpoint invariants.

## C — State diagram

```mermaid
flowchart LR
  oldMax["old maximum ending here"] --> products["multiply by current value"]
  oldMin["old minimum ending here"] --> products
  start["start at current value"] --> choose["new max and min"]
  products --> choose
  choose --> best["update global maximum"]
```

For sum only one old extreme is necessary; product needs both because sign can reverse order.

## D — Algorithms

Seed from index0. For each next value compute the endpoint transition, then update global best. Sum uses one endpoint variable. Product computes oldMax*x and oldMin*x into local variables, then updates max/min. Zero is an ordinary value that permits a restart on the next index; do not split without considering the possible zero optimum.

## E — Runnable Java

[ArrayAlgorithms.maxSubarraySum](../examples/ArrayAlgorithms.java) returns a long sum. [ArrayFamilies.maxProductSubarray](../examples/ArrayFamilies.java) uses checked long multiplication. If a necessary min/max state exceeds long, it throws ArithmeticException rather than wrap—even if a later reset might have reduced it. This is a supported fixed-width contract, not arbitrary-precision coverage of all integer arrays. BigInteger is needed when unbounded product state is required.

[Core differential checks](../../tests/CorePatternsChecks.java) compare sum against all subarrays, and [array-family checks](../tests/ArrayFamiliesChecks.java) compare product on bounded generated values. Run the root verification script with Java17.

## F — Two dry runs per algorithm

### Sum normal: `[-2,3,-1,4]`

| i | Value | Extend old endpoint | Restart | New endpoint | Best |
|---:|---:|---:|---:|---:|---:|
| 0 | −2 | — | −2 | −2 | −2 |
| 1 | 3 | 1 | 3 | 3 | 3 |
| 2 | −1 | 2 | −1 | 2 | 3 |
| 3 | 4 | 6 | 4 | 6 | 6 |

### Sum all negative: `[-8,-2,-5]`

Endpoint/best pairs are(−8,−8),(−2,−2),(−5,−2). Output−2. Initializing global best to0 would incorrectly select the forbidden empty subarray.

### Product normal: `[-2,3,-4]`

| i | Value | oldMax*x | oldMin*x | New max | New min | Best |
|---:|---:|---:|---:|---:|---:|---:|
| 0 | −2 | — | — | −2 | −2 | −2 |
| 1 | 3 | −6 | −6 | 3 | −6 | 3 |
| 2 | −4 | −12 | 24 | 24 | −12 | 24 |

The smallest prior product−6 is the one that creates the final optimum24.

### Product zero reset: `[-2,0,-1]`

Seed max=min=best=−2. At0, both extended products are0; max=min=0 and best=0. At−1, extended products remain0; max=0,min=−1,best=0. Output0. A singleton−1 returns−1, while an empty input is rejected.

## G — Baseline to optimized

Enumerate all left/right boundaries with a running sum/product for O(n²) time and O(1) workspace; a fully recomputed product per pair would waste an extra factor n. Endpoint DP removes repeated overlapping suffix work, producing a single O(n) pass with constant state. No useful intermediate optimization is forced. Returning chosen boundaries adds start-index tracking and a specified tie policy; the current methods return values only.

## H — Complexity

Both methods visit n elements and perform fixed-width O(1) operations at each: Θ(n) time and O(1) auxiliary storage, no recursion. Sum of a Java int array is safely within long for representable array lengths. Product magnitude can grow exponentially with n, so checked overflow is an explicit failure condition. Arbitrary-precision products have bit-complexity costs beyond the constant-word model and must not be labeled unconditional O(n) arithmetic work.

## I — Recognition

“Maximum contiguous subarray” with unrestricted length suggests endpoint DP. “At most k elements” needs length state or a different structure. A single maximum endpoint is insufficient if a transition is not monotone, as negative multiplication demonstrates. Track the minimum whenever a future operation can turn it into the best.

## J — Mistakes

Confusing subarrays with subsequences permits gaps. Starting from zero mishandles all-negative nonempty tasks. Updating max before computing the min product uses a state from the wrong position. Using int can wrap sums/products. Sorting destroys contiguity. A window designed for nonnegative sums cannot simply replace these recurrences when values have arbitrary signs.

## K — Practice

| Candidate official link | Reported difficulty* | Pattern | Priority | Time | Status |
|---|---|---|---|---|---|
| [53. Maximum Subarray](https://leetcode.com/problems/maximum-subarray/) | Medium | Endpoint sum state | Must Do | 30 min | Not Started |
| [152. Maximum Product Subarray](https://leetcode.com/problems/maximum-product-subarray/) | Medium | Paired product extremes | Must Do | 35 min | Not Started |

*Official metadata/access remains unverified. Use [the central dataset](../../problems.json) and local original exercises while checking current constraints. Related variants require their own state derivation rather than merely reusing these methods.

## L — Worked comparison

Candidates [53. Maximum Subarray](https://leetcode.com/problems/maximum-subarray/) and [152. Maximum Product Subarray](https://leetcode.com/problems/maximum-product-subarray/) ask for the corresponding contiguous extrema. On `[-2,3,-4]`, the best sum is3 but the best product is24 from the full array. The sum recurrence discards a negative prior sum because adding a common number preserves ordering; the product recurrence cannot discard a negative minimum because multiplying by−4 reverses it. This exact contrast explains why “keep only the best so far” is not a universal DP rule. The tables in F match the Java update order.

## M — Exercises

1. Implement both endpoint recurrences independently and compare every result with O(n²) enumeration on small signed arrays.
2. Track returned boundaries for maximum sum with a tie policy of shortest length then earliest start. Test all-negative, all-zero and equal-optimum arrays.

[Separate solutions](../SOLUTIONS.md) now include `maxSumSegment` with half-open boundaries and the specified shortest/earliest tie policy, compared against exhaustive subarray enumeration. Official metadata and final instructional review remain open.

## N — Interview questions

**Why is one endpoint sufficient for sum?** Adding the same next value preserves order. **Why two for product?** Negative multiplication reverses order. **What if empty output is allowed?** Compare the nonempty answer with0, and define boundaries for the empty selection. **Follow-up:** derive circular maximum sum while guarding the all-negative case.

## O — Revision

State ending-at-i, seed nonempty base from a[0], update from old states and separate global best. Five checks: prove the two sum cases, trace all negatives, explain the minimum product state, handle zero, and state overflow/output contracts.

References: [Princeton Algorithms resources](https://algs4.cs.princeton.edu/) are a cross-reference target, not a claim of current direct page verification. [Research status](../../REFERENCES.md).

[Previous: voting](../04-voting/README.md) · [Chapter home](../README.md) · [Main handbook](../../README.md) · [Next: intervals](../06-intervals/README.md) · [Practice](../PROBLEMS.md)

[Self-contained judge wrappers](../leetcode-solutions/README.md) are compiled in isolation. Official current constraints and online acceptance remain unverified.

<!-- generated-navigation -->

## Related practice and hints

Exact canonical lesson mappings appear first; remaining entries are **chapter extension practice**, whose output/state requirements may need adaptations. Reported difficulty/tags are secondary metadata; official verification/access unknown.

| Problem | Reported difficulty | Pattern tags | Priority | Estimate | Hints | Learner status |
|---|---|---|---|---|---|---|
| [57. Insert Interval](https://leetcode.com/problems/insert-interval/) | Medium | Array | Must Do | 40 min | [Three prompts](../../PRACTICE_HINTS.md#57) | Not Started |
| [994. Rotting Oranges](https://leetcode.com/problems/rotting-oranges/) | Medium | Breadth-First Search, Array, Matrix | Must Do | 40 min | [Three prompts](../../PRACTICE_HINTS.md#994) | Not Started |
| [417. Pacific Atlantic Water Flow](https://leetcode.com/problems/pacific-atlantic-water-flow/) | Medium | Depth-First Search, Breadth-First Search, Array, Matrix | Must Do | 40 min | [Three prompts](../../PRACTICE_HINTS.md#417) | Not Started |

[Previous lesson](../04-voting/README.md) · [Next lesson](../06-intervals/README.md) · [Chapter](../README.md) · [Chapter problems](../PROBLEMS.md) · [Main handbook](../../README.md)

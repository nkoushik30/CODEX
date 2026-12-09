# Arrays — revision and self-assessment

Do not check off activity on the learner's behalf. Use day1/3/7/14/30 spaced reattempts after first learning each family, adjusting based on mistakes.

## Evidence checklist

- [ ] Distinguish contiguous, positional and distinct-value outputs with examples.
- [ ] Explain physical array length versus logical compacted size.
- [ ] Reproduce reversal and normalized right rotation without notes.
- [ ] State predicate/DNF regions and why an incoming right value needs rechecking.
- [ ] Explain quickselect rank conversion and random expected versus worst-case bounds.
- [ ] Verify majority candidates rather than returning a survivor blindly.
- [ ] Derive endpoint sum/product transitions and preserve old states.
- [ ] Trace closed interval merge/insert/intersection with touching endpoints.
- [ ] Handle exclusion-product zeros and checked output range.
- [ ] Prove smaller-wall water processing and distinguish it from container area.
- [ ] Prove home-placement termination with duplicates.
- [ ] Derive next-permutation minimality and handle wrap.
- [ ] Choose the correct matrix search ordering and half-open prefix corners.
- [ ] Explain time, auxiliary/output storage and input mutation for each method.

## Short mixed assessment

1. Give a three-element example distinguishing a subarray from a subsequence.
2. Why can two masks of[2,2] print identical values?
3. When does a direct frequency array become a poor memory choice?
4. Why is trusted XOR invalid for duplicate inputs?
5. Does removing values from a Java array shrink its length?
6. Normalize a right offset of Integer.MIN_VALUE on length5.
7. Prove three reversals rotate AB to BA.
8. Explain why a partition may reverse order inside a group.
9. Trace DNF on[2,2] without advancing scan.
10. Explain why a fixed quickselect seed does not imply a linear guarantee.
11. Return the second-largest value of[7,2,5,2,9] and state its zero-based smallest rank.
12. Give a majority survivor that fails verification.
13. Why does product DP need a minimum state too?
14. Distinguish closed overlap at[3,3] from an empty interval.
15. Explain why a full product can overflow even when every exclusion output fits.
16. State the water result for[3,0,2,0,4] and a monotone array.
17. Show the duplicate guard that prevents cyclic placement looping on[1,1].
18. Advance[1,2,1] to its next distinct permutation.
19. Give a sorted-row/column matrix that is not globally row-major sorted.
20. Derive a bottom-right single-cell sum from padded prefixes with negative values.

Use [SOLUTIONS.md](SOLUTIONS.md) and the source-linked detailed lessons after attempting the questions. Explain answers aloud; then reproduce one implementation and its edge tests.

## Debugging exercises: intentionally wrong logic

The methods below are counterexamples to diagnose, not validated reference implementations.

```java
static void wrongRotate(int[] values, int k) {
    for (int i = 0; i < values.length; i++)
        values[(i + k) % values.length] = values[i];
}
```

Trace[1,2,3],k1: forward writes destroy unread values, producing[1,1,1]. Replace with a buffer or a proven in-place permutation method; also define negative/empty/index-overflow handling.

```java
static int wrongMajority(int[] values) {
    int candidate = 0, count = 0;
    for (int value : values) {
        if (count == 0) candidate = value;
        count += value == candidate ? 1 : -1;
    }
    return candidate;
}
```

Trace[1,2,3]: survivor3 is not a strict majority. Add verification and a real absence representation; do not reserve a valid int value as a sentinel.

```java
static long[] wrongProducts(int[] values) {
    long total = 1;
    for (int value : values) total *= value;
    long[] out = new long[values.length];
    for (int i = 0; i < values.length; i++) out[i] = total / values[i];
    return out;
}
```

Diagnose zero division and unnecessary full-product overflow separately. Test[0,2] and three Integer.MAX_VALUE values against the documented correct method.

## Suggested revision candidates

[27. Remove Element](https://leetcode.com/problems/remove-element/), [189. Rotate Array](https://leetcode.com/problems/rotate-array/), [75. Sort Colors](https://leetcode.com/problems/sort-colors/), [215. Kth Largest Element in an Array](https://leetcode.com/problems/kth-largest-element-in-an-array/), [53. Maximum Subarray](https://leetcode.com/problems/maximum-subarray/), [56. Merge Intervals](https://leetcode.com/problems/merge-intervals/), [238. Product of Array Except Self](https://leetcode.com/problems/product-of-array-except-self/), [41. First Missing Positive](https://leetcode.com/problems/first-missing-positive/), [31. Next Permutation](https://leetcode.com/problems/next-permutation/), and [304. Range Sum Query2D](https://leetcode.com/problems/range-sum-query-2d-immutable/).

These are curated candidate links with current official metadata/access unverified. Use the central index for attributed reported difficulty and local solution availability; they are not a claim of company-specific interview frequency.

## Weekly timed session

Use 45 minutes for one mixed problem and 15 minutes for explanation/tests. Record the first incorrect assumption, whether a hint was used, the invariant eventually selected and a next review date. Use a second block for reattempting a prior mistake. If code succeeds only with a remembered editorial, mark Solved with Help until an independent reattempt supports a stronger status.

[Chapter](README.md) · [Cheat sheet](CHEAT_SHEET.md) · [Progress journal](../PROGRESS_TRACKER.md)

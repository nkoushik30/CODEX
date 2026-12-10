# Prefix sums with frequency and earliest-index maps

## A — Turn a range relation into a lookup

Let P[0]=0 and P[r+1] be the sum of values0..r. A nonempty range[l,r] has sum target iff P[l]=P[r+1]−target. A map can count all earlier matching prefixes even with negative input. Unlike sum-based sliding windows, this identity needs no monotone values.

For longest equal-zero/one ranges, replace0 by−1 and1 by+1. A range is balanced iff its endpoint prefixes agree. Counts need frequencies; maximum length needs the earliest index. Confusing those stored values changes the task.

## B — Invariants and proofs

Before each current prefix is inserted, the frequency map contains exactly the preceding prefix occurrences, including the virtual initial0. Every matching prior prefix determines one nonempty range ending here, and every valid range supplies one such occurrence. Query-before-insert excludes the empty current-prefix pair. Seed0→1 counts ranges beginning at array0.

For balance, store the earliest position at which each balance occurred, initially0→−1. Repeated balance means net zero between the two positions; earliest occurrence maximizes length for the current end. Never overwrite it with a later index. Taking the largest length over all ends proves optimality.

## C — Diagram

```text
values:      1  -1   1
prefix:   0  1   0   1
target1: for last prefix1, earlier prefix0 occurs twice
         ranges [0,3) and [2,3) end at final position
```

## D — Steps

Use long prefix/frequency/count. Seed0 once, add each int to prefix, query prefix−target if that subtraction fits long, then increment the current prefix's frequency. If subtraction mathematically lies outside long, it cannot match any stored prefix, so add no result. For binary balance validate each value, adjust±1 and keep earliest positions.

## E — Java

[HashApplications.java](../examples/HashApplications.java): countSubarrays and longestEqualZeroOne. [HashApplicationChecks.java](../tests/HashApplicationChecks.java) uses independent quadratic range enumeration, repeated zeros, negative values and Long.MIN/MAX targets. `Math.subtractExact` handles otherwise-overflowing target differences rather than wrapping them into false matches. Prefix sums themselves fit long for an int-indexed array of ints.

## F — Two dry runs per method

Count normal[1,−1,1], target1: seed{0:1}. Prefix1 wants0, add1 then store1:1; prefix0 wants−1, add0 then0:2; prefix1 wants0, add2 then1:2. Total3: ranges[0,1),[0,3),[2,3).

Tricky[0,0,0], target0: prefix stays0; prior frequencies1,2,3 add to6. Inserting before querying would incorrectly count empty ranges. Empty array returns0. A target outside representable difference space cannot match; the checked subtraction avoids a wraparound hit.

Balance normal[0,1,0,1]: balances−1,0,−1,0; first positions−1→0,0→−1; lengths at ends1,2,3 are2,2,4, so return4. Tricky[0,0,1]: balances−1,−2,−1; final repeat uses earliest−1 at0, length2. Overwriting the first occurrence would lose that answer. Nonbinary2 rejects; empty returns0.

## G — Approaches

Brute range enumeration with running sums costs O(n²) time/O(1) workspace; prefix arrays alone answer one specified range fast but do not count all matching ranges efficiently. Hashing earlier prefix frequencies gives expected O(n). For longest exact-target range use earliest prefix indices rather than counts. For nonnegative values some window methods apply, but negatives invalidate the usual monotone sum argument.

## H — Complexity

Expected O(n) time/O(n) map space, including key operations under the stated hash assumptions. Long count supports up to n(n+1)/2 qualifying ranges; n≤Integer.MAX_VALUE keeps that within long. Long frequency avoids the theoretical n+1 initial-prefix multiplicity exceeding int. Balance fits int because at most n unit changes occur. Returned output is scalar, not all matching range endpoints.

## I — Recognition

“Subarray sum equals,” “same number of two categories,” and “longest range with net zero” suggest a prefix relation. Decide whether to store existence, count, earliest index or latest index from the requested output.

## J — Pitfalls

Missing the initial0 loses ranges starting at0. Inserting current prefix first counts empty ranges for target0. A set cannot count repeated prefixes. Overwriting earliest indices shortens longest ranges. Arbitrary long target subtraction can overflow even when every accumulated prefix is safe.

## K — Practice

[560. Subarray Sum Equals K](https://leetcode.com/problems/subarray-sum-equals-k/) (reported Medium), [525. Contiguous Array](https://leetcode.com/problems/contiguous-array/) (Medium), [974. Subarray Sums Divisible by K](https://leetcode.com/problems/subarray-sums-divisible-by-k/) (Medium). Metadata/access unverified; Must Do560/525, Recommended974;30 minutes each; Not Started. Divisibility uses normalized remainder equality, a related but distinct map key.

## L — Worked task

Local560 example[1,1,1],k2: prefixes0,1,2,3. At prefix2 find earlier0 once; at3 find earlier1 once; count2. Local525 example[0,1] balances0,−1,0 with earliest0 at−1; end1 yields length2. Both use the same prefix identity, but their map values answer different questions.

## M — Exercises

1. Count all exact-target ranges for arrays with negatives and repeated zeros; verify with O(n²) enumeration.
2. Implement longest balanced binary range, preserving earliest indices; explain count-map versus earliest-map choices.

[Separate answers](../SOLUTIONS.md).

## N — Interview checks

**Why negatives work?** Algebraic prefix differences need no monotonicity. **Why virtual index−1?** It represents the prefix before array0. **Why long?** Sums and number of ranges can exceed int. **How to count balanced ranges instead?** Use balance frequencies instead of earliest indices.

## O — Revision

Derive P[l]=P[r]−target, then choose the map value intentionally. Trace zero prefixes before coding. [Hash source documentation](../../research/source-checks.json), retrieved2026-12-09, supports collection behavior; algebra/proofs/code here are original. [Prefix chapter](../../06-prefix-range/README.md) remains a separate broader curriculum area.

[Chapter](../README.md) · [Exercises](../EXERCISES.md) · [Answers](../SOLUTIONS.md) · [Handbook](../../README.md)

<!-- generated-navigation -->

## Related practice and hints

Exact canonical lesson mappings appear first; remaining entries are **chapter extension practice**, whose output/state requirements may need adaptations. Reported difficulty/tags are secondary metadata; official verification/access unknown.

| Problem | Reported difficulty | Pattern tags | Priority | Estimate | Hints | Learner status |
|---|---|---|---|---|---|---|
| [560. Subarray Sum Equals K](https://leetcode.com/problems/subarray-sum-equals-k/) | Medium | Array, Hash Table, Prefix Sum | Must Do | 40 min | [Three prompts](../../PRACTICE_HINTS.md#560) | Not Started |
| [525. Contiguous Array](https://leetcode.com/problems/contiguous-array/) | Medium | Array, Hash Table, Prefix Sum | Must Do | 40 min | [Three prompts](../../PRACTICE_HINTS.md#525) | Not Started |
| [974. Subarray Sums Divisible by K](https://leetcode.com/problems/subarray-sums-divisible-by-k/) | Medium | Array, Hash Table, Prefix Sum | Recommended | 40 min | [Three prompts](../../PRACTICE_HINTS.md#974) | Not Started |

[Previous lesson](../04-frequency-complements/README.md) · [Next lesson](../06-anagram-groups/README.md) · [Chapter](../README.md) · [Chapter problems](../PROBLEMS.md) · [Main handbook](../../README.md)

# When ordinary windows fail: shortest signed sum via prefix deque

## A — Monotonicity is a requirement

For nonnegative sums, removing left never increases sum. Negative values break that rule. On[1,-1,5],target5, a naive shortest-window loop reaches sum5 at the end, records length3, removes1 to get4 and stops; removing the next−1 would restore5 and reveal length1, but its “shrink only while valid” rule cannot get there. Endpoint movements alone do not guarantee correctness.

This lesson instead finds the shortest **nonempty** signed-int subarray with sum≥a long target, returning0 if none. Even target≤0 does not permit an empty range here. Arrays non-null/unmodified. Prefix storage needs n+1 int-indexed slots; checked length addition rejects unrepresentable size before allocating.

## B — Prefix/deque proof

Let P[end]−P[start] be a candidate sum. Keep candidate start indices increasing with strictly increasing prefix values. For current end, while the front qualifies, record length and remove it: its earliest qualifying end is now processed, and any later end with that start is longer, so it can never improve the global shortest result.

Before appending end, remove tails with P[tail]≥P[end]. The newer end is a better future start: it produces at least as large a difference for any future prefix and a shorter length, so the older start is dominated. This proof does not rely on numeric-value signs. Query before appending end ensures nonempty ranges; adding it first could falsely accept length0 for target≤0.

## C — Model

```text
values [1,-1,5], prefixes [0,1,0,5]
new prefix0 at index2 dominates starts0/1 (no larger prefix, later index)
end3 prefix5 minus prefix2=5 -> length1
```

## D — Steps

Build long prefixes, initialize empty deque/best0, iterate ends0..n. Pop qualifying fronts while updating positive lengths. Pop dominated tails, append current end. Prefix differences are sums of actual int-array ranges and fit long, even if an arbitrary target is Long.MIN/MAX. The deque stores starts, not a simple original-element window.

## E — Java

[WindowApplications.java](../examples/WindowApplications.java): shortestSignedAtLeast. [WindowChecks.java](../tests/WindowChecks.java) independently enumerates every nonempty range, including negative targets, empty arrays, extreme int values and Long.MIN/MAX thresholds. It separately tests the nonnegative method's different empty-target policy.

## F — Two dry runs

Normal[1,-1,5],target5, prefixes0,1,0,5: end0 append0→[0]; end1 no qualifying front, append1→[0,1]; end2 no qualifying front, pop tail1 then0 because their prefixes≥0, append2→[2]; end3 front2 qualifies5−0=5, record1/pop2; append3. Return1.

Tricky[-2,-1],target−1, prefixes0,−2,−3: end0 [0]; end1 difference−2<−1, tail0 dominated by−2, deque[1]; end2 difference−3−(−2)=−1 qualifies, record1/pop1, append2. Return1, not0 because the answer must be nonempty. Same array,target0 has no answer0. Empty input has no nonempty pair of prefixes, so0 for every target.

## G — Alternatives and failure boundaries

Brute all ranges O(n²)/O(1) storage is the simplest reference. Prefix sums plus ordered structures can yield O(n log n) approaches with the right index aggregation. This monotonic deque achieves O(n)/O(n) for shortest≥target. Exact-sum counting with signed values is instead a [prefix frequency map](../../03-hashing/05-prefix-relations/README.md); do not substitute this optimization deque for a counting task. Fixed-size rolling sums remain valid with negatives because size, not monotone sum feasibility, controls removal.

## H — Complexity

O(n) time/O(n) prefix/deque space. Every prefix index is appended once and popped at most once, so nested loops amortize linearly. Building a valid range's long prefix difference is safe for int-indexed int arrays; target comparison performs no potentially overflowing target subtraction. Returning a scalar adds no output collection cost.

## I — Recognition

Before choosing a window ask whether removing/adding an item moves feasibility in one direction. Signed shortest-sum thresholds suggest prefix dominance; signed exact-sum counts suggest hashing. A simple counterexample can rule out an otherwise familiar template.

## J — Mistakes

Do not reuse nonnegative shrink logic on signed values, compare only adjacent original values, pop a dominated front using the tail rule, append before testing nonempty ranges, or equate different target≤0 policies. Prefix indices and element indices differ by one.

## K — Practice

[862. Shortest Subarray with Sum at Least K](https://leetcode.com/problems/shortest-subarray-with-sum-at-least-k/) (reported Hard), [209. Minimum Size Subarray Sum](https://leetcode.com/problems/minimum-size-subarray-sum/) (Medium), [560. Subarray Sum Equals K](https://leetcode.com/problems/subarray-sum-equals-k/) (Medium). Official metadata/access unverified. Must Do862/209, Recommended560;50/30/30 minutes; Not Started.862's conventional missing result is−1, translated explicitly by its adapter rather than changing the shared0 contract.

## L — Worked task

Local862 summary[2,-1,2],target3 has prefixes0,2,1,3. End2 prefix1 dominates old prefix2 at1. End3 qualifies start0 with length3; no length1 or2 range reaches3, so answer3. The naive nonnegative algorithm may work on this particular input, but that does not rescue it from the[1,-1,5] counterexample.

## M — Exercises

1. Reproduce a failing signed input for ordinary shrink-while-valid, then compare prefix-deque answers with exhaustive nonempty ranges.
2. Prove front finalization and tail dominance separately, including equal prefix values and nonpositive targets.

[Separate answers](../SOLUTIONS.md).

## N — Interview checks

**Why pop qualifying front?** A later end only increases its length. **Why pop larger/equal prefix tail?** Newer start is no worse in sum and strictly better in length. **Why query first?** Prevents empty ranges. **Does fixed-size rolling fail with negatives?** No; only unproved variable feasibility rules fail.

## O — Revision

Keep a counterexample alongside each chosen window predicate. The deque dominance idea relates to the retrieved CP [minimum-queue reference](../../research/source-checks.json),2026-12-09; the signed-prefix derivation and Java implementation here are original. [Research limitations](../../REFERENCES.md).

[Chapter](../README.md) · [Exercises](../EXERCISES.md) · [Solutions](../SOLUTIONS.md) · [Handbook](../../README.md)

<!-- generated-navigation -->

## Related practice and hints

Exact canonical lesson mappings appear first; remaining entries are **chapter extension practice**, whose output/state requirements may need adaptations. Reported difficulty/tags are secondary metadata; official verification/access unknown.

| Problem | Reported difficulty | Pattern tags | Priority | Estimate | Hints | Learner status |
|---|---|---|---|---|---|---|
| [862. Shortest Subarray with Sum at Least K](https://leetcode.com/problems/shortest-subarray-with-sum-at-least-k/) | Hard | Queue, Array, Binary Search, Prefix Sum, Sliding Window, Monotonic Queue, Heap (Priority Queue) | Advanced | 65 min | [Three prompts](../../PRACTICE_HINTS.md#862) | Not Started |
| [239. Sliding Window Maximum](https://leetcode.com/problems/sliding-window-maximum/) | Hard | Queue, Array, Sliding Window, Monotonic Queue, Heap (Priority Queue), Range Query | Must Do | 65 min | [Three prompts](../../PRACTICE_HINTS.md#239) | Not Started |
| [30. Substring with Concatenation of All Words](https://leetcode.com/problems/substring-with-concatenation-of-all-words/) | Hard | Hash Table, String, Sliding Window | Advanced | 65 min | [Three prompts](../../PRACTICE_HINTS.md#30) | Not Started |

[Previous lesson](../05-monotonic-deque/README.md) · [Next lesson](../../06-prefix-range/01-prefix-relations/README.md) · [Chapter](../README.md) · [Chapter problems](../PROBLEMS.md) · [Main handbook](../../README.md)

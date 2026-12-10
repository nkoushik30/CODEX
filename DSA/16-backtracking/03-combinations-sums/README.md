# Combinations, positive sum variants and cardinality bounds

## A — Purpose and contract

`combinations(n,k)` selects k distinct integers from 1..n in increasing order. `combinationSums` accepts only positive candidates and a nonnegative long target; `reuse=true` permits unlimited use, false permits each input occurrence once. Equal outputs are removed by same-depth skipping. `digitSums(k,target)` selects k distinct digits1..9. Inputs stay unchanged; answers are immutable.

## B — Invariant and correctness

For combinations, increasing next values establish uniqueness. If r values remain, the next value cannot exceed n-r+1. For sums, the path is nondecreasing and its sum plus `remaining` equals the target. Positive chosen values strictly reduce remaining; sorted values greater than remaining cannot contribute. Reuse recurses at i, single-use at i+1.

For digits, r choices from start..9 have minimum r(2start+r-1)/2 and maximum r(19-r)/2. Outside this interval no completion exists. Bounds are necessary, not sufficient.

## C — State model

```text
sum 7 from [2,3,6,7], reuse
[] rem7 → [2] rem5 → [2,2] rem3 → [2,2,3] rem0
         other 2-prefixes fail
         → [3] rem4 fails → [6] rem1 fails → [7] rem0
```

## D — Algorithm steps

Validate domains. For combinations check k>n first, then recurse only while enough larger values remain. Use a long loop variable so incrementing after Integer.MAX_VALUE cannot wrap. For sum variants sort a clone, skip equal siblings, stop above remaining, choose then undo. For digits first apply cardinality and arithmetic bounds, then try increasing digits.

## E — Executable Java

[BacktrackingGenerators.java](../examples/BacktrackingGenerators.java) methods `combinations`, `combinationSums` and `digitSums`. Generator tests compare combinations/digits with masks and sum variants with independent frequency-count vectors. Adapter77 explicitly checks 20 choose10 =184,756, above the interactive default result cap.

## F — Two matched dry runs

Combinations normal n4,k2: `[1,2],[1,3],[1,4],[2,3],[2,4],[3,4]`; branch starting4 is pruned because two values cannot remain. Boundary n0,k0 returns `[[]]`; k>n returns `[]`.

Reuse normal `[2,3,6,7]`,target7 returns `[[2,2,3],[7]]`. Boundary target0 returns `[[]]`; candidate0 is rejected even for target0. Single-use normal `[1,1,2]`,target2 returns `[[1,1],[2]]`; boundary `[1]`,target2 returns no answer. Digits normal k3,target7 returns `[[1,2,4]]`; boundary k3,target2 prunes at the minimum6, returning `[]`.

## G — Baseline and improvements

A subset mask solves single-use sums but repeats equal outputs and scans impossible subsets. A count-vector search is a useful independent baseline for unlimited sums. Sorting plus monotone prefix search avoids unordered duplicates. Dynamic programming is more appropriate if only a count or feasibility value is needed and target is moderate.

## H — Complexity

Combinations have R=binomial(n,k) outputs and O(kR) safe traversal/copy cost for k>0, O(k) frames/path; k0 is constant. Single-use sums have safe O(n log n+n2^n) time and O(n) search depth. Unlimited sums with smallest candidate a have depth D=floor(target/a); a safe coarse bound is O(n log n+(n+D)(n+1)^(D+1)), including scans/output, and O(n+D) auxiliary space. This is exponential/pseudopolynomial in numeric target, not its bit length. Digit search has at most 2^9 subsets, depth≤9. Sorting and output storage are additional.

## I — Recognition

Fixed cardinality suggests a needed-count state. “Use each occurrence once” and “use any value repeatedly” require different next-index transitions. A target alone is insufficient to identify the problem.

## J — Failures and edge cases

Allowing zero with unlimited reuse destroys strict progress; negative candidates invalidate the sorted break. Do not use `remaining-value` before confirming value≤remaining. Do not deduplicate the input for the single-use variant: two equal occurrences can both be required. Standard limits may throw for large valid enumerations; judge wrappers use a separate explicit policy.

## K — Practice

LC77 Combinations,39 Combination Sum,40 Combination Sum II,216 Combination Sum III (all reported Medium). Budget30–45 minutes each; Not Started, official verification/access unknown. Local adapters preserve the variant distinction.

## L — Worked reasoning

Why does `[1,1]` survive duplicate skipping? At root, the second1 is skipped as an equal sibling, but after choosing the first1, start moves to the second index, so choosing it is allowed. Two physically distinct occurrences are available in the single-use problem.

## M — Exercises

1. Dry-run `[2,2,3]`,target4 in both sum modes.
2. Derive the minimum/maximum remaining-digit bounds.
3. Explain why a long target does not imply a feasible recursion depth. [Answers](../SOLUTIONS.md#3-combinations-and-sums).

## N — Interview questions

Why k>n yields no answer but k0 yields one? There is exactly one empty selection. Can sorting justify pruning with negatives? No. How would you return counts only? Derive a recurrence and handle duplicate-value semantics before caching.

## O — Revision and references

Original explanations, proofs and local implementations. [Reference receipts](../../research/source-checks.json) record actual retrievals; the Java collection contracts used by the code are shared references. No online acceptance or official LeetCode metadata verification is claimed. Cardinality and positive-target pruning are proved above; metadata is a practice pointer, not copied problem text.

[Chapter](../README.md) · [Exercises](../EXERCISES.md) · [Separate answers](../SOLUTIONS.md)

<!-- generated-navigation -->

## Related practice and hints

Exact canonical lesson mappings appear first; remaining entries are **chapter extension practice**, whose output/state requirements may need adaptations. Reported difficulty/tags are secondary metadata; official verification/access unknown.

| Problem | Reported difficulty | Pattern tags | Priority | Estimate | Hints | Learner status |
|---|---|---|---|---|---|---|
| [39. Combination Sum](https://leetcode.com/problems/combination-sum/) | Medium | Array, Backtracking | Must Do | 40 min | [Three prompts](../../PRACTICE_HINTS.md#39) | Not Started |
| [40. Combination Sum II](https://leetcode.com/problems/combination-sum-ii/) | Medium | Array, Backtracking | Must Do | 40 min | [Three prompts](../../PRACTICE_HINTS.md#40) | Not Started |
| [77. Combinations](https://leetcode.com/problems/combinations/) | Medium | Backtracking | Must Do | 40 min | [Three prompts](../../PRACTICE_HINTS.md#77) | Not Started |
| [216. Combination Sum III](https://leetcode.com/problems/combination-sum-iii/) | Medium | Array, Backtracking | Must Do | 40 min | [Three prompts](../../PRACTICE_HINTS.md#216) | Not Started |

[Previous lesson](../02-subsets-permutations/README.md) · [Next lesson](../04-n-queens/README.md) · [Chapter](../README.md) · [Chapter problems](../PROBLEMS.md) · [Main handbook](../../README.md)

# Common subsequences versus contiguous common substrings

## A — Purpose and contract

A subsequence retains order while allowing gaps; a substring is contiguous. lcs returns maximum length plus one immutable String witness. commonSubstring returns length, starts in both inputs and text; equal-length ties choose the earliest start in a then b under current scan order. Empty/no common content has length0/empty text/starts0. Java char units are the measured symbols, so a supplementary code point occupies two positions.

## B — State and correctness

L[i][j] is LCS length between prefixes a[0,i),b[0,j). Equal final units can be matched, giving1+L[i−1][j−1]; unequal units require omitting at least one endpoint, giving max(L[i−1][j],L[i][j−1]). Prefix induction proves optimality. Reconstruction follows matched diagonal or a maximizing neighbor, reducing indices each time.

C[i][j] is the length of a common substring ENDING at both prefix endpoints. Matching units extend C[i−1][j−1]+1; mismatch resets0 because contiguity forbids skipping. The answer is the maximum over all endpoint pairs, not merely the bottom-right state.

## C — State diagram

```text
abcde / ace: subsequence a_c_e has length3
xabcd / yabcz: contiguous abc starts1,1 length3
LCS mismatch keeps a best prefix; substring mismatch resets the ending run
```

## D — Algorithm steps

LCS: seed empty prefixes0, fill full table row-major, then walk backward. Fill a char array from its end to preserve the exact unit order; StringBuilder.reverse has surrogate-pair behavior unsuitable for a raw-unit reversal assumption. On equal-length skip ties, reduce a's index. Substring: retain previous/current endpoint rows, extend only equal pairs and update global best on strict improvement.

## E — Executable Java

[DpText.java](../examples/DpText.java), [DpTextChecks.java](../tests/DpTextChecks.java). All methods use raw UTF-16 units and require non-null strings. A product guard (n+1)(m+1)≤2,000,000 bounds the conceptual cell/work domain; exceeding it throws, never returns a partial answer. This is not a universal JVM resource guarantee.

## F — Normal and boundary dry runs

LCS normal abcde/ace matches a,c,e; prefix values at these aligned pairs rise1,2,3, returning3/ace. Boundary abc/def returns0/empty; either empty input also returns0. Identical emoji strings have LCS length2 raw units and the same two-unit witness.

Substring normal xabcd/yabcz: aligned a→1,b→2,c→3, then d/z mismatch→0; global result remainsabc at starts1,1. Boundary disjoint strings yield0/empty/starts0; an early run followed by mismatches must not be lost by reading only the final cell.

## G — Approaches

Enumerate all subsequence masks of the shorter input for a small LCS oracle. Enumerate all start pairs/common prefixes for substring. LCS takes quadratic DP in the ordinary method; suffix structures/hashing can improve substring search at different implementation/verification costs, discussed in Chapter02. They do not solve the same gap-allowing LCS problem.

## H — Complexity

LCS O(nm) primitive work/O(nm) int table plus O(min(n,m)) witness and O(n+m) reconstruction. Substring O(nm) work/O(m) rolling ints plus output text; current implementation allocates fresh rows as it scans, so total allocations exceed peak live row storage. The domain guard counts even empty-prefix cells. No recursion.

## I — Recognition

Check whether gaps are allowed. A state meaning “best anywhere in prefix” differs from “run ending exactly here.” This one sentence determines max-on-mismatch versus zero-on-mismatch, two visually similar recurrences.

## J — Mistakes and failures

Do not return a substring as an LCS when gaps improve the answer, retain substring runs across mismatches, assume one unique optimal LCS, reverse UTF-16 units using an API with different surrogate semantics, or count Unicode grapheme clusters while indexing chars.

## K — Practice

LC1143 Longest Common Subsequence, reported Medium,45 minutes; Not Started, metadata/access unverified. Local longest common substring task has no invented judge number. The1143 adapter returns length but embeds the same tested witness engine.

## L — Worked reasoning

For abcde/ace, the whole ace is a subsequence of abcde, so3 is both achievable and an upper bound from the shorter input. In xabcd/yabcz, abc is contiguous in both and no4-unit interval matches; endpoint-run DP independently checks all start/end possibilities.

## M — Exercises

15. Derive both states, trace mismatches and validate a witness as a subsequence of both strings. [Answers](../SOLUTIONS.md#15-common-text).

## N — Interview checks

Why LCS max on mismatch? At least one endpoint is not in a common subsequence. Why substring0? A common ending run cannot cross a mismatch. Does this witness promise lexical minimum? No.

## O — Revision and references

Original recurrence proofs, raw-unit contracts and Java17 implementations. Shared [DP/reference notes](../../REFERENCES.md) and actual [retrieval receipts](../../research/source-checks.json) distinguish retrieved material from original derivations. Independent mask, interval, edit-tree, repeat-expansion and cut-mask oracles validate local behavior. No official LeetCode verification/online acceptance is claimed.

[Chapter](../README.md) · [Exercises](../EXERCISES.md) · [Separate answers](../SOLUTIONS.md)

<!-- generated-navigation -->

## Related practice and hints

Exact canonical lesson mappings appear first; remaining entries are **chapter extension practice**, whose output/state requirements may need adaptations. Reported difficulty/tags are secondary metadata; official verification/access unknown.

| Problem | Reported difficulty | Pattern tags | Priority | Estimate | Hints | Learner status |
|---|---|---|---|---|---|---|
| [1143. Longest Common Subsequence](https://leetcode.com/problems/longest-common-subsequence/) | Medium | String, Dynamic Programming, Longest Common Subsequence | Must Do | 40 min | [Three prompts](../../PRACTICE_HINTS.md#1143) | Not Started |
| [121. Best Time to Buy and Sell Stock](https://leetcode.com/problems/best-time-to-buy-and-sell-stock/) | Easy | Array, Dynamic Programming | Must Do | 25 min | [Three prompts](../../PRACTICE_HINTS.md#121) | Not Started |
| [70. Climbing Stairs](https://leetcode.com/problems/climbing-stairs/) | Easy | Memoization, Math, Dynamic Programming | Must Do | 25 min | [Three prompts](../../PRACTICE_HINTS.md#70) | Not Started |

[Previous lesson](../14-rod-exact-fill/README.md) · [Next lesson](../16-edit-subsequence-counts/README.md) · [Chapter](../README.md) · [Chapter problems](../PROBLEMS.md) · [Main handbook](../../README.md)

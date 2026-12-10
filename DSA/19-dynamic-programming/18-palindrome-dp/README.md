# Palindrome subsequences and minimum partition cuts

## A — Purpose and contract

subsequenceLength returns the longest palindromic subsequence length; minimumCuts partitions the entire text into nonempty palindromic substrings with the fewest cuts. Both use raw UTF-16 units, preserve input and have a squared-domain guard (n+1)²≤2,000,000. Empty text returns0 for both, although minimumCuts internally uses a−1 empty-prefix sentinel for nonempty recurrence convenience.

## B — State and correctness

L[i][j] is LPS length in inclusive interval i..j. Singleton1; equal endpoints can be paired around an optimal interior, giving2+L[i+1][j−1]; if unequal at least one endpoint is omitted, giving max of the two smaller intervals. Increasing interval length/decreasing left index ensures dependencies exist. When endpoints match, an optimum can be chosen to pair them; exchanging endpoint participation does not reduce achievable length.

Pal[i][j] is true iff endpoints match and the interior is palindromic (length≤2 base). Cuts[e] is minimum cuts in prefix[0,e). Every partition ends with a palindromic suffix[start,e), so minimize Cuts[start]+1. Internal Cuts0=−1 makes one whole-prefix palindrome cost0 cuts. Empty input returns0 before that sentinel is exposed.

## C — State diagram

```text
bbbab →palindromic subsequence bbbb length4 (not contiguous)
aab →aa|b, one cut
prefix cuts for aab: [-1,0,0,1]
```

## D — Algorithm steps

LPS: allocate interval lengths, scan left from right to left, right from left+1 upward, and combine inner/neighbor intervals. Cuts: first fill palindrome table in dependency order, then prefix endpoints ascending and test all palindrome starts. No recursion; shape guards precede table allocation.

## E — Executable Java

[DpPalindromes.java](../examples/DpPalindromes.java), [DpPalindromeChecks](../tests/DpPalindromeChecks.java). Independent all-subsequence masks and all cut masks check2,400 random raw-unit strings;1413-unit boundary succeeds and1414 rejects. Chapter16 separately enumerates all palindrome partitions, not just the best cut count.

## F — Normal and boundary dry runs

LPS normal bbbab pairs outer b units around an interior LPS length2, giving4/bbbb. Boundary empty0, singleton1; an emoji made of different high/low surrogate units has raw-unit LPS1, while a code-point formulation would differ.

Cuts normal aab has pal[0,1]=true, prefix1/2 require0 cuts and prefix3 choosesaa|b for1. Boundary whole palindromeabba requires0, abc requires2, empty0. The emoji's two unequal raw units require1 cut in this explicit unit grammar, potentially separating its surrogate pair.

## G — Approaches

Exhaustive subsequence/cut masks give exponential small oracles. LPS is an interval optimization, distinct from longest palindromic substring/radius methods in Chapter02. Minimum cuts can reuse interval palindrome preprocessing, but optimizing cuts does not enumerate all optimal partitions/witnesses.

## H — Complexity

Both O(n²) primitive work/O(n²) tables; cuts adds O(n) prefix storage. Lengths/cuts fit int for supported n. Output is scalar, no witness. Domain guard is conservative on prefix cells and does not guarantee universal heap availability. No recursive core frames.

## I — Recognition

Ask whether letters may be skipped (subsequence), must be contiguous (substring), or the whole string must be covered (partition). An interval predicate table can serve a second prefix DP with a different state meaning.

## J — Mistakes and failures

Do not replace LPS mismatch max with zero, count partition pieces instead of cuts, return−1 for empty input, use incomplete palindrome endpoints without an interior test, or imply grapheme-safe partitioning under a raw-char contract.

## K — Practice

LC516 Longest Palindromic Subsequence (reported Medium),132 Palindrome Partitioning II (Hard);45/60 minutes, Not Started. Metadata/access unverified. Both adapters embed tested scalar methods and boundary cases.

## L — Worked reasoning

aab at end3: suffixb is palindromic and adds1 to Cuts2=0, giving1. Neitherab noraab is palindromic, so no0-cut completion exists. For one palindromic prefix ending at e, start0 contributes−1+1=0, explaining the sentinel without treating it as a public negative answer.

## M — Exercises

18. Trace interval dependencies/prefix cuts and contrast bbbab subsequence with contiguous palindromes. [Answers](../SOLUTIONS.md#18-palindromes).

## N — Interview checks

Why is−1 safe internally? It denotes an empty prefix before its first piece, not an unknown/invalid revenue. Does LPS length reconstruct bbbb? The core returns length only. Why two stages for cuts? Interval legality is reused across many prefix transitions.

## O — Revision and references

Original recurrence proofs, raw-unit contracts and Java17 implementations. Shared [DP/reference notes](../../REFERENCES.md) and actual [retrieval receipts](../../research/source-checks.json) distinguish retrieved material from original derivations. Independent mask, interval, edit-tree, repeat-expansion and cut-mask oracles validate local behavior. No official LeetCode verification/online acceptance is claimed.

[Chapter](../README.md) · [Exercises](../EXERCISES.md) · [Separate answers](../SOLUTIONS.md)

<!-- generated-navigation -->

## Related practice and hints

Exact canonical lesson mappings appear first; remaining entries are **chapter extension practice**, whose output/state requirements may need adaptations. Reported difficulty/tags are secondary metadata; official verification/access unknown.

| Problem | Reported difficulty | Pattern tags | Priority | Estimate | Hints | Learner status |
|---|---|---|---|---|---|---|
| [132. Palindrome Partitioning II](https://leetcode.com/problems/palindrome-partitioning-ii/) | Hard | String, Dynamic Programming | Advanced | 65 min | [Three prompts](../../PRACTICE_HINTS.md#132) | Not Started |
| [516. Longest Palindromic Subsequence](https://leetcode.com/problems/longest-palindromic-subsequence/) | Medium | String, Dynamic Programming | Recommended | 40 min | [Three prompts](../../PRACTICE_HINTS.md#516) | Not Started |
| [121. Best Time to Buy and Sell Stock](https://leetcode.com/problems/best-time-to-buy-and-sell-stock/) | Easy | Array, Dynamic Programming | Must Do | 25 min | [Three prompts](../../PRACTICE_HINTS.md#121) | Not Started |

[Previous lesson](../17-pattern-grammars/README.md) · [Next lesson](../19-monotone-subsequences/README.md) · [Chapter](../README.md) · [Chapter problems](../PROBLEMS.md) · [Main handbook](../../README.md)

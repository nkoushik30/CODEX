# Prefix borders, LPS and Knuth–Morris–Pratt search

## A — Reuse a matched prefix

Naive substring search can recompare a long prefix after every mismatch. KMP records how a pattern overlaps with itself. A border is a proper prefix that is also a suffix. `pi[i]` is the longest border length of pattern[0..i], commonly called an LPS entry. “Proper” excludes the entire prefix. Prefix function and LPS here refer to the same length convention, not a different next-array indexing scheme.

Search returns all overlapping UTF-16-unit start offsets. An empty pattern matches every boundary0..n; a longer pattern yields no matches. Unit values, including NUL, `#` and unpaired surrogates, need no special treatment.

## B — Invariant and proof

To extend a border at i, start with j=pi[i−1]. If pattern[i] differs from pattern[j], any shorter candidate border must itself border the previous candidate, so move to pi[j−1]. Skipping that chain could miss the answer; decreasing j by one without reasoning wastes work. On equality extend j; if all candidates fail retain0. By induction pi[i] is the longest valid proper border.

During search, j is the longest pattern prefix equal to a suffix of the consumed text, except that a completed match is reported immediately then reduced to its proper border. On mismatch the same border chain preserves every possible future match. Text i never moves backward. After a match set j=pi[m−1], so overlapping occurrences remain eligible.

## C — Border diagram

```text
pattern: a b a b a c a
prefix:  a b a             <- border of ababa, length3
suffix:      a b a
failure after ababa: j5 -> pi[4]=3 -> candidate aba
```

## D — Steps

Build pi left-to-right, repeatedly fallback while mismatching, then extend on equality. Search text left-to-right using the same fallback loop against pattern. At j=m emit i−m+1 and retain pi[m−1]. Handle m0 before reading pattern.charAt(j).

## E — Complete Java

[StringAlgorithms.java](../examples/StringAlgorithms.java) implements `prefixFunction` and `kmpSearch` with a runnable main. [StringSearchChecks.java](../tests/StringSearchChecks.java) compares pi with all proper border candidates and matches with direct startsWith checks. It tests every binary text through length7 against patterns through length3, plus random arbitrary UTF-16 units.

## F — Two dry runs per algorithm

Prefix normal `ababaca`:

| i/unit | start j | fallback(s) | pi[i] |
|---|---:|---|---:|
| 0/a | — | definition | 0 |
| 1/b | 0 | none | 0 |
| 2/a | 0 | none | 1 |
| 3/b | 1 | none | 2 |
| 4/a | 2 | none | 3 |
| 5/c | 3 | 3→1→0 | 0 |
| 6/a | 0 | none | 1 |

Boundary `aaaa`: pi=[0,1,2,3]; every new a extends the previous border. Empty pattern produces an empty pi array with no char access.

Search normal text `abababaca`, pattern `ababaca`: after i0..4, j=1,2,3,4,5. At i5=b, pattern[5]=c mismatches; fallback5→pi[4]=3, then b matches pattern[3], j4. i6=a→5, i7=c→6, i8=a→7: emit start2; reset j=pi[6]=1. Output[2].

Tricky overlap text `aaaa`, pattern `aa`, pi=[0,1]: i0 j1; i1 j2 emit0/reset1; i2 emit1/reset1; i3 emit2/reset1. Output[0,1,2]. Resetting to0 would miss matches. Empty pattern against `ab` returns[0,1,2] by the separate branch.

## G — Approaches

Naive search costs O((n−m+1)m) worst-case and O(1) workspace excluding output. KMP costs O(n+m) and O(m) prefix storage. Z matching also provides deterministic linear time but combines pattern/text storage. Verified Rabin–Karp is a useful rolling filter with worse deterministic worst-case time. KMP is especially useful for a fixed pattern scanned over a stream; retain j and absolute position across chunks.

## H — Complexity

In preprocessing, j increases at most once per i and every fallback strictly decreases it, bounding total decreases by total increases. Search uses the same argument over n positions. Thus Θ(m)+O(n) work, O(m+k) extra space including k returned matches. The empty-pattern branch emits n+1 entries, so Θ(n) output time/space. No recursion is used.

## I — Recognition

Repeated prefix overlap, periodicity, exact one-pattern search and overlapping occurrences suggest prefix-function preprocessing. Many dictionary patterns suggest a trie automaton instead; wildcard matching needs different state semantics.

## J — Mistakes

Do not compare a border's length as though it were an index after a full match. Failure is pi[j−1], not pi[j]. Keep text position fixed during fallback. Report before resetting j. Sentinel characters are unnecessary in this two-array implementation. A border length is not generally a period dividing the full length.

## K — Practice

[28. Find the Index of the First Occurrence in a String](https://leetcode.com/problems/find-the-index-of-the-first-occurrence-in-a-string/) (reported Easy), [459. Repeated Substring Pattern](https://leetcode.com/problems/repeated-substring-pattern/) (Easy), [214. Shortest Palindrome](https://leetcode.com/problems/shortest-palindrome/) (Hard). Metadata/access unverified. Must Do28, Recommended459, Advanced214;25/25/50 minutes; Not Started. Local all-match search is a broader output contract than28's first index.

## L — Worked task

For28's local summary text `sadbutsad`, pattern `sad`, KMP's all-match result is[0,6]; a first-index adapter returns0. For text `leetcode`, pattern `leeto`, it returns−1. For459, candidate period p=m−pi[m−1] is valid as a repeated whole block only when m>0, pi[m−1]>0 and m%p=0. Example `abab` gives p2 and true; `ababa` gives p2 but remainder1 and false.

## M — Exercises

1. Find all overlapping positions in `aaaa` for `aa`, then adapt to first index without collecting every match.
2. Implement repeated-block detection with the border/divisibility condition and check it against all possible block sizes on short strings.

[Separate solutions](../SOLUTIONS.md).

## N — Interview checks

**Why linear with a while loop?** Every fallback spends an earlier increase of j. **Why overlaps survive?** The completed pattern's longest proper border remains matched. **Does pi[m−1]>0 imply repetition?** No, divisibility is also necessary. **How to stream?** Keep pattern/pi, j and an absolute count; no need to retain the full text.

## O — Revision and sources

Trace `ababaca`, `aaaa/aa`, empty pattern and a false periodic border. [CP prefix-function source](https://github.com/cp-algorithms/cp-algorithms/blob/9392ad98aabadd2bc2feab65b91881918dfe560e/src/string/prefix-function.md) retrieved2026-12-09; receipt in [research](../../research/source-checks.json). Java and explanations here are original.

[Chapter home](../README.md) · [Exercises](../EXERCISES.md) · [Solutions](../SOLUTIONS.md) · [Handbook](../../README.md)

<!-- generated-navigation -->

## Related practice and hints

Exact canonical lesson mappings appear first; remaining entries are **chapter extension practice**, whose output/state requirements may need adaptations. Reported difficulty/tags are secondary metadata; official verification/access unknown.

| Problem | Reported difficulty | Pattern tags | Priority | Estimate | Hints | Learner status |
|---|---|---|---|---|---|---|
| [28. Find the Index of the First Occurrence in a String](https://leetcode.com/problems/find-the-index-of-the-first-occurrence-in-a-string/) | Easy | Two Pointers, String, String Matching, KMP, Boyer–Moore, Extended KMP | Recommended | 25 min | [Three prompts](../../PRACTICE_HINTS.md#28) | Not Started |
| [214. Shortest Palindrome](https://leetcode.com/problems/shortest-palindrome/) | Hard | String, String Matching, Manacher, Hash Function, Rolling Hash, KMP, Extended KMP | Advanced | 65 min | [Three prompts](../../PRACTICE_HINTS.md#214) | Not Started |
| [459. Repeated Substring Pattern](https://leetcode.com/problems/repeated-substring-pattern/) | Easy | String, String Matching, KMP, Extended KMP | Recommended | 25 min | [Three prompts](../../PRACTICE_HINTS.md#459) | Not Started |

[Previous lesson](../05-sliding-windows/README.md) · [Next lesson](../07-z-algorithm/README.md) · [Chapter](../README.md) · [Chapter problems](../PROBLEMS.md) · [Main handbook](../../README.md)

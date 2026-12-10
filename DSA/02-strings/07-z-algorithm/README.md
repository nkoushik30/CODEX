# Z algorithm and exact prefix matching

## A — Match the whole prefix at every position

`z[i]` is the length of the longest prefix equal to the substring beginning at i. We define z[0]=0. This differs from pi[i], which describes a border ending at i. Directly scanning each position can take quadratic time on repeated text; a shared rightmost match window reuses earlier work.

For search, form pattern + a separator + text. An ordinary chosen character such as `#` is unsafe for arbitrary input. Our implementation converts units to integers and uses−1, which no char can equal. Search remains exact and supports raw UTF-16 values.

## B — Invariant and proof

Maintain a rightmost known prefix-match interval `[left,right)` with text[left:right]=text[0:right−left]. If i<right, the mirrored prefix index i−left supplies at least min(z[i−left],right−i) matched symbols. Beyond right nothing has been proved, so compare explicitly. If i is outside, begin at0. Extend until mismatch/end; now z[i] is maximal. If i+z[i]>right, replace the window. Induction proves both the z entry and window equality.

Matched pattern occurrences have z≥m in the text region. The sentinel prevents a match from crossing the pattern's end in an invalid way. Subtract m+1 from a combined-array index to recover the original text offset.

## C — Diagram

```text
prefix:       a a b c a a b
index:        0 1 2 3 4 5 6
z:            0 1 0 0 3 1 0
rightmost:            [a a b)   = prefix length3
```

The drawing's closing parenthesis denotes a half-open boundary after index6, not a literal input symbol.

## D — Steps

Initialize zeros and an empty window. For i≥1 copy the guaranteed clipped value, extend, update the rightmost window. For search, allocate an int array with checked combined size, fill pattern,−1,text, compute z and emit all text positions with z≥pattern length. Handle empty pattern independently as all boundaries.

## E — Java

[StringSearch.java](../examples/StringSearch.java) contains `zFunction` and `zSearch`. [StringSearchChecks.java](../tests/StringSearchChecks.java) independently scans prefixes at every position and compares all match locations. `Math.addExact` rejects a combined size beyond int indexing rather than silently wrapping; actual memory exhaustion is still possible for huge inputs.

## F — Two dry runs

Normal `aabcaab`: i1 compares a with a then a with b, z1=1 and window[1,2). i2 b mismatches a, z2=0. i3 c mismatches, z3=0. i4 matches a,a,b through end, z4=3 and window[4,7). i5 copies min(2,z1=1)=1 then mismatches b with a; z5=1. i6 copies z2=0 and immediately mismatches b/a; z6=0. Final[0,1,0,0,3,1,0].

Tricky `aaaaa`: i1 extends to4 and window[1,5). i2 copies min(3,z1=4)=3 and reaches end; i3 copies2; i4 copies1. Final[0,4,3,2,1]. The copied value must be clipped at right−i. Empty input returns[]; a singleton returns[0].

Search normal pattern `aba`, text `ababa`: joined integer sequence `aba,-1,ababa` has z≥3 at combined indices4 and6, mapping to starts0 and2. Tricky pattern `#`, text `a##`: joined `#,-1,a##`, matches at combined3,4 → starts1,2. A literal `#` separator would require extra reasoning and is avoided entirely. Empty pattern with text `a` emits0,1.

## G — Alternatives

Naive z construction compares O(n²) units on all-equal input. KMP also gives deterministic O(n+m) exact search and needs only a pattern array. Z is convenient when the desired output is a whole collection of prefix matches, prefix occurrences or border lengths. Suffix arrays/automata solve broader many-substring queries with more preprocessing.

## H — Complexity

Copied values cost O(1) per position. Each successful explicit comparison outside the known window extends the right boundary; it advances at most n times. There is at most one final failing comparison per i. Thus O(n) total time/O(n) array space. Search is O(n+m+k) time and O(n+m+k) space for combined symbols, z and k outputs, including empty-boundary output.

## I — Recognition

“All positions matching a prefix,” prefix-based borders and one-pattern exact search suggest Z. A border of length n−i exists when i+z[i]=n; this excludes the whole string if i≥1. Do not confuse ending-border pi with beginning-match z.

## J — Mistakes

Use one boundary convention consistently: this code's right is exclusive. z[0]=0 here, whereas some definitions set n. Clip copied values; a mirror may extend outside the proved interval. A chosen Unicode character is not guaranteed absent from arbitrary Java strings. Search output needs the m+1 offset adjustment.

## K — Practice

[28. Find the Index of the First Occurrence in a String](https://leetcode.com/problems/find-the-index-of-the-first-occurrence-in-a-string/) (reported Easy), [459. Repeated Substring Pattern](https://leetcode.com/problems/repeated-substring-pattern/) (Easy). Official metadata/access unverified. Recommended alternate implementations,25 minutes each; Not Started. The original border exercise below tests Z more directly than forcing an unrelated problem.

## L — Worked task

Find all proper border lengths of `ababa`. z=[0,0,3,0,1]. i2 gives2+3=5 → length3; i4 gives4+1=5 → length1. Sorted answer[1,3]. Prefix `aba` and suffix `aba` overlap, which is permitted; requiring disjoint borders would change the question.

## M — Exercises

1. Produce sorted proper border lengths with Z, excluding the whole string.
2. Explain why the integer sentinel is safe even when both inputs contain NUL, `#` and unpaired surrogates; test those matches against direct search.

[Answers](../SOLUTIONS.md).

## N — Interview checks

**What does the window prove?** Equality to the prefix only inside its boundaries. **Why linear on aaaaa?** Later positions reuse the previous long match. **Z vs pi?** Beginning-prefix lengths versus ending-border lengths. **Does border mean nonoverlap?** No.

## O — Revision and source

Memorize the invariant, not just min/right formulas. Trace both nontrivial and all-equal strings. [CP Z source](https://github.com/cp-algorithms/cp-algorithms/blob/9392ad98aabadd2bc2feab65b91881918dfe560e/src/string/z-function.md), retrieved2026-12-09; [receipt](../../research/source-checks.json).

[Chapter home](../README.md) · [Exercises](../EXERCISES.md) · [Solutions](../SOLUTIONS.md) · [Handbook](../../README.md)

<!-- generated-navigation -->

## Related practice and hints

Exact canonical lesson mappings appear first; remaining entries are **chapter extension practice**, whose output/state requirements may need adaptations. Reported difficulty/tags are secondary metadata; official verification/access unknown.

| Problem | Reported difficulty | Pattern tags | Priority | Estimate | Hints | Learner status |
|---|---|---|---|---|---|---|
| [125. Valid Palindrome](https://leetcode.com/problems/valid-palindrome/) | Easy | Two Pointers, String | Must Do | 25 min | [Three prompts](../../PRACTICE_HINTS.md#125) | Not Started |
| [242. Valid Anagram](https://leetcode.com/problems/valid-anagram/) | Easy | Hash Table, String, Sorting | Must Do | 25 min | [Three prompts](../../PRACTICE_HINTS.md#242) | Not Started |
| [3. Longest Substring Without Repeating Characters](https://leetcode.com/problems/longest-substring-without-repeating-characters/) | Medium | Hash Table, String, Sliding Window | Must Do | 40 min | [Three prompts](../../PRACTICE_HINTS.md#3) | Not Started |

[Previous lesson](../06-prefix-kmp/README.md) · [Next lesson](../08-hashing-rabin-karp/README.md) · [Chapter](../README.md) · [Chapter problems](../PROBLEMS.md) · [Main handbook](../../README.md)

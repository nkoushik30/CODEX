# Substrings, subsequences, prefixes, rotations and word transformations

## A — Different ways to preserve order

A substring is a contiguous range `[left,right)`. A subsequence chooses increasing source positions but can skip gaps. A prefix is a substring beginning at0. A rotation moves one prefix to the end without changing either piece internally. These distinctions determine both recognition and complexity. All routines in this lesson use UTF-16 units; partial supplementary pairs may be valid unit substrings but unsuitable user-facing output.

## B — Correctness

Subsequence pointer j is the number of candidate units matched at the earliest possible source positions. Taking an available matching unit cannot harm future matches: any later valid embedding can shift that choice left and keep the remaining source suffix. Induction proves greedy earliest matching succeeds whenever any embedding exists.

Vertical common-prefix scanning accepts a column only after every word agrees with the first word there. The first mismatch/end makes every longer prefix impossible. Rotation correctness follows the split identity: if a=XY then b=YX is a length-|a| substring of aa starting at |X|. Conversely, any such occurrence in aa defines a split of a. Equal lengths are necessary. Both empty strings are defined as rotations.

For word reversal, parse maximal non-whitespace ranges, then reverse their list. Each original word appears exactly once, in reverse list order; inside-word units are unchanged. Separators are intentionally normalized to one ASCII space.

## C — Diagram

```text
source abcde: substring bcd = indices [1,4)
              subsequence ace = indices [0,2,4]
rotation:     XY = ab|cde  ->  YX = cde|ab
              abcdeabcde contains cdeab at2
```

## D — Steps

For subsequences scan text once and increment j only on the next wanted unit. For common prefix scan columns until any word ends or disagrees. For rotation require equal lengths and use exact KMP search in doubled text. For reverseWords skip `Character.isWhitespace(char)` separators, record maximal words, reverse and join. Do not equate Java whitespace with every visually blank Unicode symbol.

## E — Java

[StringOperations.java](../examples/StringOperations.java) implements `isSubsequence`, `longestCommonPrefix`, `isRotation`, `reverseWords`; its KMP dependency is [StringAlgorithms.java](../examples/StringAlgorithms.java). Compile them together or use `javac --release 17 -sourcepath . StringOperations.java` from examples. [Tests](../tests/StringOperationsChecks.java) compare subsequences to every subset of short source positions, rotations to explicit splits, and prefixes to candidate ranges.

## F — Two dry runs per method

Subsequence normal: candidate `ace`, text `abcde`; text a advances j0→1, b keeps1, c→2, d keeps2, e→3; return true. Tricky candidate `aec`: a→1, e→2 only at the final source position, c is still wanted; false. Empty candidate is immediately true.

Common prefix normal `flower,flow,flight`: column0 f agrees, column1 l agrees, column2 o vs i fails; return `fl`. Boundary `ab,""`: first column encounters the empty word, return `""`. Empty list also returns `""`.

Rotation normal `abcde,cdeab`: equal lengths, doubled text `abcdeabcde`, KMP reports2, true. Tricky `abc,acb`: all starts fail, false despite identical counts. Empty/empty doubles to empty, whose KMP boundary0 is a match, true.

Word reversal normal `  the sky\tis blue ` gives tokens `[the,sky,is,blue]` and output `blue is sky the`. Boundary input consisting of space and tab gives no tokens, joins to empty. An emoji inside a word is copied as part of the whole range without reversing its units.

## G — Approaches

Enumerating all source subsets costs exponential time; the greedy subsequence scan is linear. A two-dimensional LCS computation is unnecessary for one candidate check but appropriate when seeking an optimal common subsequence. Common prefix can sort words and compare first/last, but sorting costs more and changes list order unless copied. Rotation can test every split in O(n²) unit work; KMP in doubled text is O(n). Word reversal can scan backward to avoid the intermediate word list, while still needing output storage.

## H — Complexity

Subsequence O(n) time/O(1) extra space. Common prefix O(kL) worst-case comparisons for k words and first-word length L, plus O(k) upfront null checks; output prefix copy O(L). Equal-length rotation O(n) time and O(n) doubled-string/prefix-array/match-list space. The current all-match KMP may store O(n) occurrences; a boolean-only search can stop early. Reverse words O(n) time and O(n) intermediate/output space in Java17.

## I — Recognition

“Can delete some units” suggests subsequence; “consecutive” suggests substring; “shift cyclically” suggests a doubled sequence. “Common beginning” is a prefix question, whereas “common substring anywhere” is another problem entirely.

## J — Mistakes

Anagrams need not be rotations. A subsequence need not be contiguous. Advancing the candidate pointer on a nonmatch loses required symbols. Returning a shared prefix longer than the shortest word is impossible. Reversing every character reverses letters inside words and does not implement word-order reversal.

## K — Practice

[392. Is Subsequence](https://leetcode.com/problems/is-subsequence/) (reported Easy), [14. Longest Common Prefix](https://leetcode.com/problems/longest-common-prefix/) (Easy), [796. Rotate String](https://leetcode.com/problems/rotate-string/) (Easy), [151. Reverse Words in a String](https://leetcode.com/problems/reverse-words-in-a-string/) (Medium). Official metadata/access unverified; [central provenance](../../problems.json). Must Do392/14, Recommended796/151;20–35 minutes each; Not Started.

## L — Worked task

The local392 example is `axc` against `ahbgdc`. Greedy selects a at0, then finds no x, and returns false with j1. No later choice for a could create an x that does not exist. For151, tokenization plus reverse-list joining implements the requested collapse of ordinary spaces; our whitespace policy additionally recognizes Java char whitespace such as tabs, so state that extension when reusing it.

## M — Exercises

1. Produce a subsequence that is neither a substring nor a rotation, then test an empty candidate.
2. Implement and compare all-splits rotation with doubled-text KMP; explain the equal-length guard. Reverse word order while preserving the letters of each word.

[Answers](../SOLUTIONS.md).

## N — Interview checks

**Why greedy subsequences?** Earlier equal choices leave at least as much suffix available. **Many queries against one text?** Preindex positions per symbol and binary-search the next position. **Why equal lengths for rotation?** Rotations preserve the full sequence length. **Does LCP require sorting?** No.

## O — Revision

Draw increasing selected indices versus a contiguous interval; prove the XY/YX identity; state whitespace and UTF-16 contracts. KMP references and retrieved2026-12-09 receipts: [research](../../research/source-checks.json), [prefix lesson](../06-prefix-kmp/README.md).

[Chapter home](../README.md) · [Exercises](../EXERCISES.md) · [Solutions](../SOLUTIONS.md) · [Handbook](../../README.md)

<!-- generated-navigation -->

## Related practice and hints

Exact canonical lesson mappings appear first; remaining entries are **chapter extension practice**, whose output/state requirements may need adaptations. Reported difficulty/tags are secondary metadata; official verification/access unknown.

| Problem | Reported difficulty | Pattern tags | Priority | Estimate | Hints | Learner status |
|---|---|---|---|---|---|---|
| [14. Longest Common Prefix](https://leetcode.com/problems/longest-common-prefix/) | Easy | Trie, Array, String | Recommended | 25 min | [Three prompts](../../PRACTICE_HINTS.md#14) | Not Started |
| [151. Reverse Words in a String](https://leetcode.com/problems/reverse-words-in-a-string/) | Medium | Two Pointers, String | Recommended | 40 min | [Three prompts](../../PRACTICE_HINTS.md#151) | Not Started |
| [796. Rotate String](https://leetcode.com/problems/rotate-string/) | Easy | String, String Matching | Recommended | 25 min | [Three prompts](../../PRACTICE_HINTS.md#796) | Not Started |
| [392. Is Subsequence](https://leetcode.com/problems/is-subsequence/) | Easy | Two Pointers, String, Dynamic Programming | Recommended | 25 min | [Three prompts](../../PRACTICE_HINTS.md#392) | Not Started |

[Previous lesson](../02-frequency-order/README.md) · [Next lesson](../04-parsing-framing/README.md) · [Chapter](../README.md) · [Chapter problems](../PROBLEMS.md) · [Main handbook](../../README.md)

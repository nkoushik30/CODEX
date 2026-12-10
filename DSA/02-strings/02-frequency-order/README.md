# Frequencies, anagrams, palindromes and lexicographic order

## A — Equality is a policy

An anagram preserves multiplicities while ignoring order. A palindrome preserves order under reversal. Neither concept implies ignoring spaces, accents or case. Here anagrams compare exact well-formed code points; a separate palindrome method deliberately compares raw UTF-16 units. Distinguish these contracts before choosing a counter.

Lexicographic order compares the first differing symbol; a proper prefix sorts first. Java's `String.compareTo` uses UTF-16 units. Our `compareCodePoints` uses scalar numeric values after validation. Neither is locale-aware dictionary collation.

## B — Invariants and correctness

Frequency counting maintains `counts[x]` equal to the number of occurrences of x in the processed prefix. Every symbol increments exactly its own count. Two sequences are anagrams iff every count agrees: equal counts give the same multiset; any unequal count proves a missing or extra occurrence. Sorting both symbol arrays yields the same multiset test because identical multisets have identical sorted sequences.

A palindrome scan checks mirrored pairs from the outside inward. After k comparisons, all k outer pairs agree. A mismatch disproves the property; reaching the center covers every pair. For lexicographic comparison, every skipped point pair was equal; therefore the first unequal point determines order, or exhaustion determines proper-prefix order.

## C — Model

```text
anagram:   [a,b,a,c] -> {a:2,b:1,c:1} <- [c,a,b,a]
palindrome [a,b,b,a] -> compare (0,3), then (1,2)
lexical:   [a,b] vs [a,c] -> skip a, compare b/c
```

A 65,536-entry unit table counts UTF-16 units; it must not be relabeled a code-point table.

## D — Steps

Validate well-formed text for point methods. Build a map of integer points to counts; compare maps, or sort point arrays. For palindrome choose units or points explicitly, then run two pointers. For point order, advance each index by its current point's encoded width, rather than blindly incrementing it by one.

## E — Complete Java

[StringBasics.java](../examples/StringBasics.java): `unitFrequencies`, `codePointFrequencies`, `isAnagramCodePoints`, `isAnagramBySorting`, `palindromeUnits`, `palindromeCodePoints`, `compareCodePoints`. All are runnable in the standalone class; generated comparisons appear in [tests](../tests/StringOperationsChecks.java). The map returned by point frequencies is unmodifiable. Empty inputs are allowed.

## F — Two dry runs per pattern

Anagram normal: `aba` produces `{a:2,b:1}`; `baa` produces the same map, so true. Boundary: `é` gives `{233:1}` while `é` gives `{101:1,769:1}`; false without normalization. Frequency increments on `aba` are `{a:1}`, `{a:1,b:1}`, `{a:2,b:1}`. Sorting gives `[a,a,b]` for both normal strings, but arrays of lengths1 and2 for the boundary pair.

Palindrome normal: `abba`, compare0/3 a=a, then1/2 b=b, true. Tricky: `😀` is units D83D,DE00, so the unit method compares unequal and returns false. Its point array has one element, so the point method returns true. Empty input needs no pair comparisons and is true.

Order normal: `ab` vs `ac` skips a, compares98<99, negative. Tricky: `😀` vs U+E000 compares unit D83D(55357)<E000(57344) under Java order, but point128512>57344 under point order. Thus the signs differ. Proper-prefix comparison `a` vs `ab` is negative under both models.

## G — Alternatives

Repeated rescanning for each symbol can take quadratic time and constant extra storage. Sorting is O(p log p+q log q) time and O(p+q) arrays for p/q point counts; the map approach uses expected O(n+m) time and O(d) distinct counters. For a guaranteed lowercase English alphabet use26 counters, after enforcing that contract. A count difference array can detect anagrams without retaining both full maps. Use a direct mirrored scan for palindrome rather than constructing a reversed copy when extra memory matters.

## H — Complexity

Unit frequencies Θ(n+σ) time and Θ(σ) space, σ=65,536, including array zero-initialization. Point validation and map counting expected Θ(n+m) time/O(d) map space, using ordinary hash-table assumptions; allocation/output counts are included. Unit palindrome O(n) time/O(1) auxiliary space, point palindrome O(n) time/O(n) point array. Point comparison O(n+m) including full validation even if the first points differ; traversal alone stops at the first difference.

## I — Recognition

“Rearrange,” “same letters,” and “permutation of characters” suggest frequency equality. “Reads the same backward” suggests mirrored comparisons. “Smallest dictionary string” requires the intended ordering relation, not automatically a frequency map.

## J — Mistakes

A set loses duplicate counts: `aab` and `abb` have equal sets but are not anagrams. Sum or XOR fingerprints collide. A256 array cannot index every Java char. Point frequency equality ignores order and cannot prove a palindrome. Unicode normalization and casing are separate transformations whose policies must be stated.

## K — Practice

[242. Valid Anagram](https://leetcode.com/problems/valid-anagram/) (reported Easy), [49. Group Anagrams](https://leetcode.com/problems/group-anagrams/) (Medium), [125. Valid Palindrome](https://leetcode.com/problems/valid-palindrome/) (Easy). Last task uses filtering/casing rules that differ from our exact palindrome method; adapt the contract first. Official metadata/access unverified. Priority Must Do for242, Recommended for49/125; target20/35/20 minutes; all Not Started.

## L — Worked task

For the local summary of242, `anagram` and `nagaram` contain a3,g1,m1,n1,r1 each; counts agree. `rat` and `car` differ at t/c, so false. A fixed lowercase array solves a restricted alphabet, while our point-map version also handles well-formed supplementary symbols. It deliberately does not filter punctuation as125 requires.

## M — Exercises

1. Implement anagrams using two point maps and independently verify by sorting.
2. Give one pair with different Java-unit vs point lexical order, and one text with different unit vs point palindrome results.

[Separate answers](../SOLUTIONS.md).

## N — Interview checks

**Why counts rather than a set?** Multiplicity matters. **Can a hash digest prove equality?** Only if collision freedom for the domain has been proved; ordinary modular hashes cannot. **Is Unicode numeric order human collation?** No. **Can normalization change the task?** Yes; choose it deliberately.

## O — Revision

Write down alphabet, multiplicity, ordering and normalization. Test empty strings, repeated values, supplementary symbols and malformed pairs. [OpenJDK String source receipt](../../research/source-checks.json), retrieved2026-12-09, supports the unit-indexing/order distinction. [Research status](../../REFERENCES.md).

[Chapter home](../README.md) · [Exercises](../EXERCISES.md) · [Solutions](../SOLUTIONS.md) · [Handbook](../../README.md)

<!-- generated-navigation -->

## Related practice and hints

Exact canonical lesson mappings appear first; remaining entries are **chapter extension practice**, whose output/state requirements may need adaptations. Reported difficulty/tags are secondary metadata; official verification/access unknown.

| Problem | Reported difficulty | Pattern tags | Priority | Estimate | Hints | Learner status |
|---|---|---|---|---|---|---|
| [125. Valid Palindrome](https://leetcode.com/problems/valid-palindrome/) | Easy | Two Pointers, String | Must Do | 25 min | [Three prompts](../../PRACTICE_HINTS.md#125) | Not Started |
| [242. Valid Anagram](https://leetcode.com/problems/valid-anagram/) | Easy | Hash Table, String, Sorting | Must Do | 25 min | [Three prompts](../../PRACTICE_HINTS.md#242) | Not Started |
| [3. Longest Substring Without Repeating Characters](https://leetcode.com/problems/longest-substring-without-repeating-characters/) | Medium | Hash Table, String, Sliding Window | Must Do | 40 min | [Three prompts](../../PRACTICE_HINTS.md#3) | Not Started |

[Previous lesson](../01-java-text/README.md) · [Next lesson](../03-sequences-transformations/README.md) · [Chapter](../README.md) · [Chapter problems](../PROBLEMS.md) · [Main handbook](../../README.md)

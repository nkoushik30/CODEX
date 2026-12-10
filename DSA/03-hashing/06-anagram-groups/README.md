# Canonical keys for grouping anagrams

## A — Turn an equivalence class into a key

Two strings are anagrams when their symbol counts agree. Grouping needs a canonical representation such that equal keys mean exactly the same count vector. A modular digest alone is insufficient because collisions could merge unrelated groups. This lesson uses lowercase ASCII a..z only; other symbols reject. The Unicode count-map lesson is a separate broader contract.

Groups and members preserve first-appearance order. Repeated identical words remain repeated members, and empty strings form an ordinary group. Inputs are non-null and unmodified.

## B — Proof

A26-counter vector uniquely specifies a lowercase multiset. Arrays.toString renders decimal counts with delimiters and brackets, so different vectors cannot collapse through ambiguous concatenation. Equal vectors yield equal string keys and equal hash keys use exact String.equals, preventing hash collisions from merging unequal vectors. LinkedHashMap places a new class at its first encounter; appending each original word preserves within-group order. Copying groups returns unmodifiable lists.

## C — Model

```text
eat -> {a:1,e:1,t:1} ─┐
tea -> {a:1,e:1,t:1} ─┴-> group0 [eat,tea,ate]
ate -> {a:1,e:1,t:1} ─┘
tan -> {a:1,n:1,t:1} ----> group1 [tan,nat]
```

## D — Steps

For each word allocate/clear26 counters, validate and count every symbol, form an immutable unambiguous key, computeIfAbsent its group and append the original word. At the end copy each group and collect them in linked-map value order. An immutable custom26-int value key can avoid text formatting but must implement content equality/hash correctly.

## E — Complete Java

[HashApplications.java](../examples/HashApplications.java), groupLowercaseAnagrams. [HashApplicationChecks.java](../tests/HashApplicationChecks.java) independently groups by sorted word contents, then compares exact group/member ordering over200 generated datasets. This checks canonical count grouping against a different canonicalization strategy.

## F — Two dry runs

Normal eat,tea,tan,ate,nat,bat: eat creates class aet with[eat]; tea appends→[eat,tea]; tan creates ant; ate appends to aet; nat appends to ant; bat creates abt. Return[[eat,tea,ate],[tan,nat],[bat]]. “aet” is shorthand in this trace; code uses the full count-vector rendering.

Tricky["", "", "ab", "ba", "aab"]: all-zero key groups the two empties; counts a1,b1 group ab/ba; counts a2,b1 make a separate group. A set would falsely merge aab with ab. A key formed by undelimited decimal counts could be ambiguous (1,11 versus11,1), so the implementation retains delimiters. A word containing uppercase A rejects rather than indexing outside the alphabet.

## G — Approaches

Compare each word with existing groups using full counts: potentially quadratic in word count. Sorting each word's symbols gives O(sum L log L) preprocessing and a compact key. Counting uses O(total characters+26w) fixed-width counter work for w words. A sorted Unicode point key generalizes the alphabet with higher costs; silently using char counts changes supplementary-symbol semantics.

## H — Complexity

For Java int-sized lengths, each counter's decimal rendering is at most10 digits, so the26-field key has bounded size. Counting and expected map work are O(total characters+26w), plus O(w) output references. Auxiliary group/member/key storage is O(w) under this fixed alphabet/machine-word model, excluding original string bodies. Output is O(w); input strings are shared safely because immutable. Expected map bounds still assume appropriate hashing.

## I — Recognition

Grouping by “same after rearrangement” suggests a canonical multiset key. Grouping shifted strings, equivalent shapes or normalized paths uses the same design idea but requires a new proven equivalence/key relation.

## J — Mistakes

Do not use a fresh int[] as a HashMap key expecting content equality, sort the original word destructively when order matters, erase duplicate members, or use just a hash digest as the canonical equality relation. Do not claim arbitrary Unicode support from26 counters.

## K — Practice

[49. Group Anagrams](https://leetcode.com/problems/group-anagrams/) (reported Medium), [242. Valid Anagram](https://leetcode.com/problems/valid-anagram/) (Easy). Official metadata/access unverified. Must Do49, Recommended242;35/20 minutes; Not Started. [String frequency lesson](../../02-strings/02-frequency-order/README.md) covers the single-pair and Unicode contracts.

## L — Worked task

For local49 summary the normal trace in F produces three equivalence classes. Hash collisions between two unequal rendered keys do not affect correctness: HashMap also compares their string contents. This separates a hash-table collision from an incorrect canonicalization collision, which would merge groups before the table can help.

## M — Exercises

1. Group lowercase words with count-vector keys, preserving group/member order and duplicates.
2. Compare with independently sorted keys on random inputs, including empties; explain why int[] identity keys fail.

[Answers](../SOLUTIONS.md).

## N — Interview checks

**Why immutable keys?** Their equality/hash state stays stable. **Why delimiters?** Numeric fields remain unambiguous. **Do duplicate words vanish?** No, grouping retains each input member. **Unicode extension?** Choose a point-based canonical key and state normalization explicitly.

## O — Revision

Prove equal-key iff equal-multiset, then prove ordering separately. Java map/key contracts are supported by [OpenJDK receipts](../../research/source-checks.json), retrieved2026-12-09. Canonicalization and explanation are original.

[Chapter](../README.md) · [Exercises](../EXERCISES.md) · [Answers](../SOLUTIONS.md) · [Handbook](../../README.md)

<!-- generated-navigation -->

## Related practice and hints

Exact canonical lesson mappings appear first; remaining entries are **chapter extension practice**, whose output/state requirements may need adaptations. Reported difficulty/tags are secondary metadata; official verification/access unknown.

| Problem | Reported difficulty | Pattern tags | Priority | Estimate | Hints | Learner status |
|---|---|---|---|---|---|---|
| [49. Group Anagrams](https://leetcode.com/problems/group-anagrams/) | Medium | Array, Hash Table, String, Sorting | Must Do | 40 min | [Three prompts](../../PRACTICE_HINTS.md#49) | Not Started |
| [1. Two Sum](https://leetcode.com/problems/two-sum/) | Easy | Array, Hash Table | Must Do | 25 min | [Three prompts](../../PRACTICE_HINTS.md#1) | Not Started |
| [15. 3Sum](https://leetcode.com/problems/3sum/) | Medium | Array, Two Pointers, Sorting | Must Do | 40 min | [Three prompts](../../PRACTICE_HINTS.md#15) | Not Started |

[Previous lesson](../05-prefix-relations/README.md) · [Next lesson](../07-consecutive-runs/README.md) · [Chapter](../README.md) · [Chapter problems](../PROBLEMS.md) · [Main handbook](../../README.md)

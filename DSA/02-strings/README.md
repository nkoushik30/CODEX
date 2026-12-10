# Chapter 02 — Strings

This chapter now has nine dedicated A–O lessons covering its26 required topics, runnable Java17 implementations, independent oracle checks, fourteen isolated judge adapters, and separate exercises/answers. This is **base instruction with tests**, pending the final handbook-wide instructional audit. Official LeetCode metadata and online acceptance remain unverified; a catalog link is not evidence of a completed worked solution.

Start by deciding what a character means. Java indices count UTF-16 units. A code point may need two units; a grapheme cluster may need multiple points. Most search/window/palindrome algorithms below deliberately use Java unit offsets, while the Unicode foundation methods explicitly validate well-formed text and operate on code points. No implicit normalization or locale casing is performed.

## Reading route

| Order | Dedicated lesson | Required scope | Runnable implementation |
|---:|---|---|---|
| 1 | [Java text](01-java-text/README.md) | Immutability, builders/buffers, Unicode | [StringBasics](examples/StringBasics.java) |
| 2 | [Frequency and order](02-frequency-order/README.md) | Counts, anagrams, palindrome checks, lexical order | [StringBasics](examples/StringBasics.java) |
| 3 | [Sequences and transformations](03-sequences-transformations/README.md) | Substrings/subsequences, rotation, LCP, reverse words | [StringOperations](examples/StringOperations.java) |
| 4 | [Parsing and framing](04-parsing-framing/README.md) | Compression, parsers, brackets, encode/decode | [StringOperations](examples/StringOperations.java) |
| 5 | [Sliding windows](05-sliding-windows/README.md) | Longest unique and minimum multiplicity cover | [StringWindows](examples/StringWindows.java) |
| 6 | [Prefix/LPS and KMP](06-prefix-kmp/README.md) | Borders, failure links, overlapping exact matches | [StringAlgorithms](examples/StringAlgorithms.java) |
| 7 | [Z algorithm](07-z-algorithm/README.md) | Prefix-match windows and safe integer separator | [StringSearch](examples/StringSearch.java) |
| 8 | [Hashes and Rabin–Karp](08-hashing-rabin-karp/README.md) | Polynomial range/rolling hashes, exact verification | [StringSearch](examples/StringSearch.java) |
| 9 | [Palindrome radii](09-palindrome-radii/README.md) | Center expansion, Manacher, counts and range queries | [PalindromeAlgorithms](examples/PalindromeAlgorithms.java) |

Read6 before using the KMP rotation implementation in3; a direct split-based rotation test is enough for the first pass. Read9 before the palindrome range exercise. [StringExercises.java](examples/StringExercises.java) contains extensions using borders, exact hash-filtered range equality and precomputed radii.

```mermaid
flowchart TD
    A[Define symbols and offsets] --> B{Question}
    B --> C[Multiplicity: counts or anagrams]
    B --> D[Contiguous range: window or palindrome]
    B --> E[Exact pattern: KMP or Z]
    B --> F[Grammar: parser or framing]
    E --> G[Hash filter: verify equal candidates]
```

## Compile and verify

From the repository root, run `DSA_JAVA_HOME=/path/to/jdk17 bash DSA/scripts/verify.sh`. For only this chapter:

```sh
mkdir -p /tmp/dsa-string-build
javac --release 17 -Xlint:all -Werror -d /tmp/dsa-string-build DSA/02-strings/examples/*.java DSA/02-strings/tests/*.java
java -cp /tmp/dsa-string-build StringSearchChecks
java -cp /tmp/dsa-string-build StringOperationsChecks
java -cp /tmp/dsa-string-build StringExerciseChecks
```

The checks use exhaustive binary strings, arbitrary UTF-16-unit samples, deliberately weak colliding hashes, direct substring comparisons, independently enumerated palindrome ranges, set/map window oracles, codec round trips and signed-int boundaries. They do not prove every possible input; correctness arguments are in the lessons. Judge wrappers are compiled separately because class names repeat.

## Practice and references

[Exercises](EXERCISES.md) · [Separate answers](SOLUTIONS.md) · [Candidate problem collection](PROBLEMS.md) · [Judge adapters](leetcode-solutions/README.md) · [Cheat sheet](CHEAT_SHEET.md) · [Revision](REVISION.md).

Primary implementation references retrieved2026-12-09: pinned CP Algorithms prefix-function, Z, hashing, Rabin–Karp and Manacher sources, plus OpenJDK17u String/AbstractStringBuilder/StringBuffer. [Exact URLs and hashes](../research/source-checks.json), [reference limitations](../REFERENCES.md). Search and radii examples were independently authored. Direct official LeetCode retrieval is blocked in this environment; candidate metadata is explicitly secondary-source-only, access unknown.

[Previous: arrays](../01-arrays/README.md) · [Handbook](../README.md) · [Next: hashing](../03-hashing/README.md)

<!-- generated-chapter-index -->

## Complete subtopic index

- [Java text, immutability, builders and Unicode](01-java-text/README.md)
- [Frequencies, anagrams, palindromes and lexicographic order](02-frequency-order/README.md)
- [Substrings, subsequences, prefixes, rotations and word transformations](03-sequences-transformations/README.md)
- [Compression, framed encoding, integer parsing and balanced brackets](04-parsing-framing/README.md)
- [String sliding windows: uniqueness and minimum coverage](05-sliding-windows/README.md)
- [Prefix borders, LPS and Knuth–Morris–Pratt search](06-prefix-kmp/README.md)
- [Z algorithm and exact prefix matching](07-z-algorithm/README.md)
- [Polynomial hashes and verified Rabin–Karp](08-hashing-rabin-karp/README.md)
- [Center expansion and Manacher palindrome radii](09-palindrome-radii/README.md)

## References and evidence

Original explanations and Java implementations accompany the [attributed research references](../REFERENCES.md) and [dated source receipts](../research/source-checks.json). External metadata/access is not verified by local code or index generation. New code after the user’s testing waiver is unexecuted. [Exercises](EXERCISES.md) · [Separate answers](SOLUTIONS.md) · [Practice hints](../PRACTICE_HINTS.md).

# Chapter 02 — Strings

Java `String` is immutable and indexed by UTF-16 code units (`char`), not Unicode code points. Repeated concatenation in a loop may allocate quadratically; use `StringBuilder` for construction. `StringBuffer` synchronizes methods and is rarely needed for a local algorithm. For user-facing text, normalization, grapheme clusters and locale-aware casing require additional Unicode rules beyond basic DSA.

## Pattern matching: KMP

A naive search tries each start and may compare O(nm) characters. KMP preprocesses pattern prefix lengths so a mismatch reuses the longest proper prefix that is also a suffix; text position never moves backward. The prefix array `pi[i]` is the length of the longest proper prefix of `pattern[0..i]` that is also its suffix.

For pattern `ababaca`, the prefix lengths are `[0,0,1,2,3,0,1]`. On mismatch after matching `ababa`, KMP falls back from matched length 5 to `pi[4]=3`, retaining `aba` rather than restarting at zero. Each text index advances once and each fallback strictly decreases the matched prefix length, giving O(n+m) time and O(m) preprocessing space.

The implementation in [StringAlgorithms.java](examples/StringAlgorithms.java) returns UTF-16 code-unit offsets, which is appropriate for Java substring/index APIs but is not a grapheme-cluster index. Empty pattern is explicitly defined to match every boundary. Java 17 `List.of` is used for test expectations.

## Palindrome by center expansion

Every palindrome has an odd center on a character or an even center between adjacent characters. Expand from both center types until a mismatch or boundary. Every center costs at most O(n), so total time O(n²), auxiliary space O(1), output O(n). The implementation uses strict `>` for best-length updates, making ties leftmost.

Dry run on `abba`: even center between indices 1 and 2 expands `b|b`, then `a|a`, reaching length 4. On empty input there are no centers and the empty string is returned.

## Other required string families

This chapter's coverage matrix lists frequency/anagram methods, subsequences vs substrings, compression, rotation, parsing, longest common prefix, rolling hashes/Rabin–Karp, Z algorithm, Manacher, encoding/decoding and parentheses. For rolling hashes, discuss collision verification; for regex-like matching, distinguish problem-defined wildcard semantics from Java regex behavior. These algorithms require their own correctness dry runs and tests before being marked complete.

- [Problems](PROBLEMS.md) · [solutions](SOLUTIONS.md) · [cheat sheet](CHEAT_SHEET.md) · [revision](REVISION.md)

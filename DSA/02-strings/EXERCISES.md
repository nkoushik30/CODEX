# Strings — exercises

Attempt without reading [the separate answers](SOLUTIONS.md). All inputs are non-null. State whether each method consumes UTF-16 units or well-formed code points; do not silently normalize. Run ordinary and boundary tests, then explain the invariant and complexity.

1. Demonstrate immutability versus a builder snapshot; reverse `a😀b` by code points.
2. Reject a lone surrogate for point counting, but show its unit count. Explain what a grapheme cluster would change.
3. Implement exact code-point anagrams by map and independently by sorting. Test `aab/abb`, `é/é` and supplementary symbols.
4. Compare unit/point palindromes for `😀`, and Java/point order for `😀` versus U+E000.
5. Check subsequences `ace/abcde`, `aec/abcde` and empty input. Give a subsequence that is not contiguous.
6. Implement LCP and rotation; compare rotation with all split positions, including unequal lengths and empty strings. Reverse word order while retaining each word's contents.
7. Compress `aaabbc` and a123-unit run in place; return only the logical length. Explain why this representation is not an arbitrary-text codec.
8. Encode/decode `["", "#", "😀", "12"]`. Reject missing, overflowing and truncated length fields.
9. Implement strict ASCII-int parsing and clamped-prefix parsing. Compare `"  +12tail"`, `"-2147483648"` and `"+"` under both grammars.
10. Validate nested brackets. Explain why counts alone accept the incorrect string `([)]`.
11. Find the leftmost longest unique-unit substring of `abba`. Compare with all substrings on short inputs.
12. Find a shortest multiplicity-cover window for source `AAABBC`, target `AABC`. Include a case with no answer and empty target.
13. Build pi for `ababaca`, search all overlapping `aa` in `aaaa`, then adapt the API to first-index output.
14. Detect a string composed of at least two copies of a nonempty block using pi. Why is a nonzero final border insufficient?
15. Construct Z and find all sorted proper border lengths of `ababa`. Explain a safe separator for arbitrary unit strings.
16. Derive range-hash and rolling-hash equations. Implement exact equality for two ranges with hash rejection and final comparison. Force a base2/mod5 collision.
17. Find longest palindromes by both center expansion and Manacher; enforce the same leftmost tie policy. Count all palindromic occurrences of `aaa` without listing them.
18. Answer each valid half-open palindrome range query in O(1) from unmodified radii; define an empty range as true. Check all ranges against a direct mirrored predicate.

For14–18, supplementary extension answers are in [StringExercises.java](examples/StringExercises.java). Keep your own attempts separate. Candidate judge practice is in [PROBLEMS.md](PROBLEMS.md), with official verification/access limitations attached to every derived collection.

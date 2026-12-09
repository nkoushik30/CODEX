# Isolated string judge adapters

Each numbered folder contains an independent `Solution.java` and `JudgeChecks.java`. Compile folders separately because class names repeat. Shared-method logic is included in the solution file; no repository class is required for submission. Run the root [verification script](../../scripts/README.md) for strict Java17 compilation and local interface checks.

| Candidate | Method | Local approach | Worked explanation |
|---:|---|---|---|
| 3 | lengthOfLongestSubstring | Last-seen unit window | [Windows](../05-sliding-windows/README.md) |
| 5 | longestPalindrome | Center expansion, leftmost ties | [Palindromes](../09-palindrome-radii/README.md) |
| 8 | myAtoi | ASCII-space prefix, checked clamping | [Parsing](../04-parsing-framing/README.md) |
| 14 | longestCommonPrefix | Vertical columns | [Sequences](../03-sequences-transformations/README.md) |
| 20 | isValid | Stack of expected closers | [Brackets](../04-parsing-framing/README.md) |
| 28 | strStr | KMP, first of all reported matches | [Prefix/KMP](../06-prefix-kmp/README.md) |
| 76 | minWindow | Multiplicity deficit window | [Windows](../05-sliding-windows/README.md) |
| 151 | reverseWords | Extract, reverse and join words | [Transformations](../03-sequences-transformations/README.md) |
| 242 | isAnagram | Well-formed point counts | [Frequency](../02-frequency-order/README.md) |
| 392 | isSubsequence | Greedy earliest matches | [Sequences](../03-sequences-transformations/README.md) |
| 443 | compress | In-place runs/logical length | [Compression](../04-parsing-framing/README.md) |
| 459 | repeatedSubstringPattern | Border/period/divisibility | [Prefix/KMP](../06-prefix-kmp/README.md) |
| 647 | countSubstrings | Manacher, checked int narrowing | [Radii](../09-palindrome-radii/README.md) |
| 796 | rotateString | Equal length + KMP in doubled string | [Rotation](../03-sequences-transformations/README.md) |

Code-unit output matches Java indexing. The anagram wrapper deliberately supports a broader well-formed-code-point alphabet than a lowercase-only task; it rejects malformed pairs. Whitespace recognition for151 is Java Character.isWhitespace(char), and8 skips literal ASCII spaces. Empty-pattern/empty-rotation behavior is documented even if a task's current constraints exclude it. Candidate647 narrows a long occurrence count with Math.toIntExact and rejects out-of-int outputs rather than wrapping. Candidate28 retains the all-match list and uses O(m+k) memory; a first-only KMP variant can avoid those k entries.

All are local implementations and checks, **not online accepted submissions**. Current official numbers/titles/difficulties, constraints and premium/access state remain unverified; [metadata provenance](../../problems.json). [Separate worked answers](../SOLUTIONS.md).

# Center expansion and Manacher palindrome radii

## A — Every palindrome has a center

A contiguous palindrome has either a unit center (odd length) or a gap center (even length). Center expansion checks these cases directly. Manacher reuses mirrored radii within a previously proved palindrome to avoid repeated interior comparisons. These methods operate on UTF-16 units; they can return partial surrogate sequences. Use a separately designed point/grapheme algorithm for a different text contract.

We return the leftmost longest palindrome on ties. Empty input returns empty. `odd[i]` includes the center (at least1); `even[i]` counts pairs around the gap immediately before i (possibly0). Arrays returned by the record are mutable caller-owned results; the record is not a deeply immutable collection.

## B — Proofs

Expansion compares equal-distance units and stops only on mismatch or boundary. Every palindrome with that center is encountered before the maximal one, and every possible center is visited, so the maximum is global.

Manacher maintains an inclusive rightmost palindrome[left,right]. For odd center i inside it, mirror=left+(right−i); copy min(odd[mirror],right−i+1). For an even gap before i, mirror=left+(right−i+1), copy min(even[mirror],right−i+1). Mirrored interior equality is justified by the containing palindrome; anything beyond its boundary must be tested. Expand to maximal radius and replace the window if it extends farther right. Induction proves each radius exact. Left/right conventions differ from half-open Z windows and some reference implementations; do not interchange formulas.

Each odd radius r represents r palindromes of lengths1,3,...,2r−1; each even radius r represents r of lengths2,4,...,2r. Every nonempty palindrome has exactly one center, so summing all radii counts all occurrences without duplication.

## C — Diagram

```text
abba: units a b | b a, gap before index2
      even[2]=2 -> lengths2 (bb),4 (abba)
ababa: center2 radius3 -> a b [a] b a
       odd lengths1,3,5
```

## D — Steps

Center baseline expands `(i,i)` and `(i,i+1)` for each i and records strict longer lengths. Manacher runs separate odd/even passes with initially right=−1. Initialize from a clipped mirror or radius1/0 outside the window, compare new boundary pairs, save, extend the inclusive window. Convert radius to length/start and compare best length then leftmost start. Sum radii into long, not int.

## E — Java

[StringAlgorithms.java](../examples/StringAlgorithms.java) implements center expansion. [PalindromeAlgorithms.java](../examples/PalindromeAlgorithms.java) implements radii, longest palindrome and count. [StringSearchChecks.java](../tests/StringSearchChecks.java) independently enumerates every short palindromic range, checks every radius and both longest methods, and counts5,000,050,000 palindromes in100,000 repeated a's using long.

## F — Two dry runs per algorithm

Expansion normal `abba`: center0 odd `a` best1, even a/b fails. Center1 odd `b` length1; even1/2 matches b/b then0/3 a/a, stops at boundary, length4/start0 wins. Later centers cannot exceed4. Return `abba`.

Expansion tricky `babad`: odd center1 expands `bab` length3/start0; odd center2 expands `aba` length3/start1 but strict improvement rejects the tie. Return `bab`. Empty input executes no expansion and returns empty.

Manacher normal `ababa`, odd pass:

| i | initial radius | final radius | inclusive window after |
|---:|---:|---:|---|
| 0 | 1 | 1 | [0,0] |
| 1 | 1 | 2 | [0,2] |
| 2 | min(odd[0],1)=1 | 3 | [0,4] |
| 3 | min(odd[1],2)=2 | 2 | [0,4] |
| 4 | min(odd[0],1)=1 | 1 | [0,4] |

Even radii are all0. Sum odd1+2+3+2+1=9 palindromic occurrences; longest length5 at0.

Manacher tricky `abba`: odd=[1,1,1,1]. Even i0 radius0/window[0,−1]; i1 radius0/window[1,0]; i2 starts0, b/b then a/a expand to2/window[0,3]; i3 starts min(even[1]=0,1)=0, a/b mismatch. even=[0,0,2,0]. Total count4+2=6. Longest even length4/start0. A singleton has odd[1], even[0], count1; empty arrays sum0.

## G — Approaches

Enumerating all ranges and checking each gives O(n³) time/O(1) workspace; dynamic palindrome tables give O(n²) time/space. Center expansion gives O(n²) time/O(1) auxiliary space. Manacher gives O(n) time/O(n) radii space, with greater indexing complexity. A palindromic tree solves online distinct-palindrome questions, a different output from counting all occurrences.

## H — Complexity

Manacher's right boundary advances only O(n) times; comparisons extending outside it are charged to those advances and each center has at most a final failed comparison. Both passes are O(n). Longest/count add O(n) scans; output substring copying is O(best length). Radius storage is O(n). All-a input has n(n+1)/2 palindromic occurrences, so explicitly enumerating them cannot take O(n) output time even though computing compact radii/count can. Long safely holds the count for int-indexed Java strings.

## I — Recognition

“Longest palindromic substring” calls for contiguous centers, not longest palindromic subsequence DP. Many palindrome range queries can be answered from precomputed radii by testing the range's center and required radius. Distinct palindromes and substring occurrences are different counting questions.

## J — Mistakes

Mixing inclusive and exclusive right bounds causes off-by-one mirrors. Even center means gap before i, not after. odd radius includes its center, so length is2r−1. Empty input needs no special fake center. `StringBuilder.reverse()` preserves surrogate pairs and is not an independent raw-unit reversal oracle. An int count overflows on sufficiently long repeated input.

## K — Practice

[5. Longest Palindromic Substring](https://leetcode.com/problems/longest-palindromic-substring/) (reported Medium), [647. Palindromic Substrings](https://leetcode.com/problems/palindromic-substrings/) (Medium). Official metadata/access unverified. Must Do5, Recommended647;35 minutes each; Not Started. Begin with expansion and justify it before implementing the linear method.

## L — Worked task

For647's local summary `aaa`, odd=[1,2,1], even=[0,1,1]. Sum6 corresponds to three single a's, two aa's and one aaa. Distinct contents would count only3, which is not the occurrence task. For5 on `cbbd`, the even gap before index2 has radius1, giving `bb`; no odd center exceeds1.

## M — Exercises

1. Count all palindromic occurrences by summing radii and compare with exhaustive intervals.
2. Given precomputed radii, answer whether a valid half-open range is a palindrome in O(1); define the empty range as true and test every short range.

[Separate answers](../SOLUTIONS.md).

## N — Interview checks

**Why both passes?** Odd centers cannot represent even palindromes. **Why clipping?** Mirror equality is only proved inside the current containing window. **Why long count?** Quadratically many occurrences can exist. **Does linear radius construction imply linear enumeration?** No, output size may be quadratic.

## O — Revision and reference

Write radius-to-range equations, trace odd and even examples, and derive query centers without guessing. [CP Manacher source](https://github.com/cp-algorithms/cp-algorithms/blob/9392ad98aabadd2bc2feab65b91881918dfe560e/src/string/manacher.md), retrieved2026-12-09; [receipt](../../research/source-checks.json). This code deliberately uses the inclusive-window variant described above.

[Chapter home](../README.md) · [Exercises](../EXERCISES.md) · [Solutions](../SOLUTIONS.md) · [Handbook](../../README.md)

<!-- generated-navigation -->

## Related practice and hints

Exact canonical lesson mappings appear first; remaining entries are **chapter extension practice**, whose output/state requirements may need adaptations. Reported difficulty/tags are secondary metadata; official verification/access unknown.

| Problem | Reported difficulty | Pattern tags | Priority | Estimate | Hints | Learner status |
|---|---|---|---|---|---|---|
| [5. Longest Palindromic Substring](https://leetcode.com/problems/longest-palindromic-substring/) | Medium | Two Pointers, String, Dynamic Programming, Manacher | Must Do | 40 min | [Three prompts](../../PRACTICE_HINTS.md#5) | Not Started |
| [647. Palindromic Substrings](https://leetcode.com/problems/palindromic-substrings/) | Medium | Two Pointers, String, Dynamic Programming | Must Do | 40 min | [Three prompts](../../PRACTICE_HINTS.md#647) | Not Started |
| [125. Valid Palindrome](https://leetcode.com/problems/valid-palindrome/) | Easy | Two Pointers, String | Must Do | 25 min | [Three prompts](../../PRACTICE_HINTS.md#125) | Not Started |

[Previous lesson](../08-hashing-rabin-karp/README.md) · [Next lesson](../../03-hashing/01-tables-chaining/README.md) · [Chapter](../README.md) · [Chapter problems](../PROBLEMS.md) · [Main handbook](../../README.md)

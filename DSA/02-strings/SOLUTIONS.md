# Strings — separate worked answers

Attempt [EXERCISES.md](EXERCISES.md) first. Full compilable Java is linked per group; these links complement the reasoning rather than replacing it. Methods require non-null inputs and use the exact unit/point policies described in the lessons. Current online acceptance and official problem metadata remain unverified.

## 1–2. Text and construction

`String original="cat"; String changed=original.replace('c','b');` leaves original `cat`, returns `bat`. A builder initialized to `ab`, snapshotted, then appended with c has current value `abc`, while the snapshot remains `ab`. `StringBuffer` protects individual method calls; it does not automatically protect a compound multistep transaction.

For `a😀b`, validate surrogate pairs, extract points[97,128512,98], emit them in reverse with appendCodePoint, obtaining `b😀a`. A lone high surrogate is accepted as one raw unit by unit frequencies but rejected by point frequencies. A combining sequence may still reverse poorly for readers because code points and grapheme clusters differ. Complete answers: [StringBasics.java](examples/StringBasics.java), `isWellFormedUtf16`, `reverseCodePoints`, `unitFrequencies`, `codePointFrequencies` and main. Validation/reversal take O(n) time; reversal stores O(n) content.

## 3–4. Multiplicity and ordering

Map increments count every point. Anagram equality compares those full maps, not sets: `aab/abb` disagree at a and b and return false. Sorting integer point arrays supplies an independent O(n log n) alternative. Exact `é/é` returns false; applying a chosen NFC normalization first changes the question. The tested methods do not normalize implicitly.

For `😀`, unit palindrome is false (D83D differs from DE00), point palindrome true (one point). Against U+E000, Java unit order gives negative and point numeric order positive. Methods `isAnagramCodePoints`, `isAnagramBySorting`, `palindromeUnits`, `palindromeCodePoints`, `compareCodePoints` are in [StringBasics.java](examples/StringBasics.java). Unit palindrome needs O(1) extra space; point conversion uses O(n).

## 5–6. Sequence structure

Greedy matching `ace` in `abcde` takes positions0,2,4 and succeeds; `aec` cannot match c after the final e, so fails. An empty candidate succeeds. Choosing the earliest matching source position never leaves less suffix for later symbols than choosing a later occurrence.

For LCP `flower,flow,flight`, columns f and l agree; column2 fails, output fl. An empty word forces empty LCP. Rotation requires equal lengths and an occurrence in first+first: `abcde/cdeab` succeeds at2; `abc/acb` fails despite equal counts. Empty/empty succeeds. All-split comparison constructs `first.substring(k)+first.substring(0,k)` for each k and checks equality; it is an independent O(n²) reference.

Reverse `"  the sky\tis blue "` by extracting maximal Java-whitespace-delimited words, reversing their list and joining: `blue is sky the`. Full methods: [StringOperations.java](examples/StringOperations.java), `isSubsequence`, `longestCommonPrefix`, `isRotation`, `reverseWords`. Unit semantics are deliberate. Rotation and word reversal take O(n) time/space; subsequence O(n) time/O(1) space; LCP O(kL) worst-case comparisons.

## 7–8. Compression and framing

`aaabbc` writes a3b2c, returns5;123 a's write a123, return4. The unread run has been counted before writing, and each run's encoding is no longer than that run, so unread input is safe. Digits in original text make unconstrained run-length decoding ambiguous; do not mistake this judge representation for a general codec.

The framed list `["", "#", "😀", "12"]` encodes as `0#1##2#😀2#12`, using the emoji's two-unit length. Decode one checked length, consume delimiter, then exactly that many units. Empty encoding is an empty list; `0#` is a list containing one empty string. Missing digits/delimiter, int overflow or body length beyond remaining input rejects. Headers with leading zeros are accepted, though the encoder emits canonical decimal lengths. A stream/network protocol needs an explicit byte encoding and corresponding byte lengths rather than reusing these unit lengths.

Complete `compressRuns`, `encodeStrings`, `decodeStrings`: [StringOperations.java](examples/StringOperations.java). All scan linear total content; codec output requires linear space. Compression reuses its input and only constructs a bounded decimal-count token.

## 9–10. Grammar and nesting

| Input | Strict ASCII whole-token int | Clamped prefix |
|---|---|---|
| `  +12tail` | Reject whitespace/suffix | 12 |
| `-2147483648` | MIN_VALUE | MIN_VALUE |
| `+` | Reject: missing digits | 0 |
| `2147483648` | Reject overflow | MAX_VALUE |
| tab followed by42 | Reject | 0 (only ASCII spaces skipped) |

Strict parsing's nonpositive accumulator supports MIN_VALUE and checks before multiplication/subtraction. Prefix parsing uses a bounded long magnitude and stops at first nondigit, with sign-specific clamping. This is distinct from Java parseInt's broader Unicode-digit acceptance. Full `parseAsciiInt`/`parseClampedPrefix`: [StringOperations.java](examples/StringOperations.java); O(n) time/O(1) space.

For `([)]`, pushing expected closers yields[),]], then ) mismatches the top ]. Counts alone see equal opening/closing totals and miss order. `validBrackets` uses O(n) stack space, accepts empty, rejects leftover/openless closers and throws on encountered unsupported characters. It may return false before scanning later unsupported input.

## 11–12. Windows

On `abba`, last-seen updates produce left0,0,2,2 and best `ab`. At the final a, max(left,last[a]+1) prevents left moving back to1. The current earliest valid left maximizes length for each right; strict improvements preserve the first tie.

For `AAABBC/AABC`, initial requirements A2,B1,C1 become satisfied at right5. Remove A at0 while retaining A2; save AABBC at1..5, length5. Removing A at1 loses coverage and stops shrinking. Source `a`, target `aa` has no answer, returning empty; any source with empty target returns empty by definition.

Full code: [StringWindows.java](examples/StringWindows.java). Array initialization is included: O(n+65,536) unique-window time, O(n+m+65,536) cover time, O(65,536) auxiliary space. Exhaustive interval/set/map oracles in [StringOperationsChecks.java](tests/StringOperationsChecks.java) check the outputs independently.

## 13–14. Prefix borders, exact search and repetition

For `ababaca`, pi=[0,0,1,2,3,0,1]. At c the previous border3 fails, border1 fails, then0 fails. For `aaaa/aa`, pi=[0,1] and matches occur at0,1,2, because after a full match j falls back to1 rather than0. To return only the first index, stop at the first completion; the included judge adapter instead takes the first of the correct all-match list, which uses more output memory. [StringAlgorithms.java](examples/StringAlgorithms.java) is complete; [adapter28](leetcode-solutions/28/Solution.java) is independently compilable.

For repeated block, let b=pi[n−1], p=n−b. A border of length b means each symbol at i≥p equals the symbol p earlier, so p is a period. If b>0 and n%p=0, partition into at least two equal p-length blocks. Conversely, a repeated block supplies a proper border and the standard minimal-period border test detects whole-block repetition. `abab` gives b2,p2,true; `ababa` gives b3,p2 but remainder1,false; a singleton and empty text return false. Full `repeatedBlock`: [StringExercises.java](examples/StringExercises.java), O(n) time/O(n) pi space. Exhaustive all-block-size checks are in [StringExerciseChecks.java](tests/StringExerciseChecks.java).

## 15. Z borders and safe matching

For ababa, Z=[0,0,3,0,1]. A proper border ends at n, so i+z[i]=n for i≥1. Those positions give lengths3 and1. Scanning positions in increasing order gives decreasing lengths; reverse the result to[1,3]. The full `properBorders` method in [StringExercises.java](examples/StringExercises.java) takes O(n) time/O(n) space. Empty/singleton inputs have no proper borders.

For pattern/text matching use integer sequence pattern,−1,text. Every Java char is0..65,535, so−1 cannot appear in either payload. This is safe even if they contain NUL, # or surrogate units. [StringSearch.java](examples/StringSearch.java) gives exact Z matching; its tests compare all outputs to direct startsWith.

## 16. Exact equality with hash rejection

Check both ranges, compare lengths, then compare hash fingerprints, then use `regionMatches` if hashes agree. Any different length/hash rejects; only exact comparison accepts. This proves correctness even for deliberate collisions. For `af`, base2/mod5, both one-unit ranges hash3; exact verification still returns false. Same-content ranges always pass. Full `equalRanges`: [StringExercises.java](examples/StringExercises.java). It assumes the supplied hash belongs to the same unchanged text. Cost O(1) rejection or O(length) verification, not guaranteed O(1) exact equality.

The range formula is H[r]−H[l]B^(r−l) modulo M. Rolling removes outgoing*B^(m−1), then multiplies by B and adds incoming. Default Java long safety relies on the enforced modulus/base bound. [Hash lesson](08-hashing-rabin-karp/README.md) has two numerical traces and the verified search's O(nm) deterministic worst-case bound.

## 17–18. Palindrome radii and queries

For aaa, odd=[1,2,1], even=[0,1,1]; sum6 counts three singles, two aa and one aaa. Count is long because100,000 repeated units have5,000,050,000 occurrences. For babad both expansion and Manacher return leftmost bab; for abba the even gap at2 radius2 gives the entire string. Complete algorithms: [StringAlgorithms.java](examples/StringAlgorithms.java), [PalindromeAlgorithms.java](examples/PalindromeAlgorithms.java).

For a valid half-open interval[left,right), length=right−left. Empty is true. Odd length has center left+length/2 and needs odd radius≥length/2+1. Even length uses the gap at left+length/2 and needs even radius≥length/2. This follows immediately from the radius-to-range definition. `palindromeRange` in [StringExercises.java](examples/StringExercises.java) validates indices and radii lengths, then answers in O(1). It assumes unmodified radii computed for the text being queried; it cannot verify that ownership in O(1). Preprocessing is O(n) time/space. Tests independently compare every short range with direct mirrored units.

## Judge adapters

[Fourteen standalone adapters](leetcode-solutions/README.md) exercise conventional problem interfaces. They are original implementations with local checks, not accepted-submission claims. Full metadata provenance and unknown access state remain in [problems.json](../problems.json).

[Chapter](README.md) · [Exercises](EXERCISES.md) · [Revision](REVISION.md)

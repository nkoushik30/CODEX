# Java text, immutability, builders and Unicode

## A — The text model comes first

A Java `String` is an immutable sequence indexed by UTF-16 code units. Its `length()` and `charAt()` describe units, not necessarily Unicode characters. U+1F600 is encoded by two units, a high and a low surrogate. A code point is a numeric Unicode value; a grapheme cluster is a user-perceived text element and may contain several code points, such as `e` plus a combining accent. These are three different indexing models.

Use unit algorithms for exact Java substring offsets and judge tasks that define a small alphabet. Use well-formed code-point algorithms when supplementary symbols must stay together. User-facing segmentation, language collation and emoji clusters need additional Unicode policies beyond this chapter. Every method here requires non-null arguments. Code-point methods in `StringBasics` reject unpaired surrogates; unit methods permit any Java string, including malformed UTF-16.

## B — Why immutability matters

`String original="cat"; String changed=original.replace('c','b');` leaves original as `cat`. Other references to original observe the same sequence. Immutability makes sharing and stable hash-map keys possible. A final reference alone would not make an arbitrary mutable object's contents immutable.

A builder stores mutable construction state. Calling `toString()` creates an immutable snapshot independent of later builder edits. A `StringBuilder` is intended for local construction without method synchronization. `StringBuffer` synchronizes its methods; a compound read-then-write sequence still needs an appropriate shared synchronization policy. Do not infer that a whole multistep algorithm is atomic merely because its buffer has synchronized methods.

For well-formed iteration: a nonsurrogate unit consumes one position; a high surrogate must be followed by a low surrogate and consumes two. Reject a lone low surrogate. This invariant ensures every consumed piece decodes to one scalar value. It does not normalize text.

## C — Representation diagram

```text
Java units:    'A'     D83D DE00    'e'  0301
unit offsets:    0       1    2      3     4
code points:     A       1F600       e   combining acute
point offsets:   0         1         2     3
possible clusters: [A] [😀] [é]
```

OpenJDK 17 may use compact byte storage internally. The public UTF-16 indexing contract does not require a `char[]` physical representation.

## D — Construction and iteration steps

Accumulate pieces in a builder, then take a final string. For code-point traversal first validate surrogate pairs, read `codePointAt(i)`, then advance `Character.charCount(point)`. For reversal, materialize the point sequence and append it backward with `appendCodePoint`; reversing raw units would separate supplementary pairs. Never mutate a builder while using assumptions about a previous snapshot's identity.

## E — Runnable Java

[StringBasics.java](../examples/StringBasics.java) demonstrates immutable replacement, builder snapshots, a local buffer, unit counts, code-point counts, validation and reversal. Run `javac --release 17 StringBasics.java && java StringBasics` from its examples directory. [StringOperationsChecks.java](../tests/StringOperationsChecks.java) includes supplementary pairs, lone surrogates, normalization and snapshot checks.

## F — Two dry runs

Normal snapshot: builder `ab`; `snapshot=toString()` gives `ab`; append `c` gives builder `abc`; snapshot stays `ab`. Replacing `c` with `b` in `cat` returns `bat` while the original remains `cat`. No operation changes a previously published string.

Tricky Unicode: `A😀` has units `[0041,D83D,DE00]`, length3. The validator consumes i0 as one unit, i1+i2 as a valid pair, then finishes. Code-point iteration yields `[65,128512]`, count2, and reversal yields `😀A`. Input `[D83D,'A']` fails at i0 because the next unit is not low. `String.codePoints()` alone does not enforce this rejection policy.

## G — Approaches

Repeated immutable concatenation of k fixed-size pieces may recopy a growing prefix, summing Θ(k²) copied units. A builder avoids repeated whole-prefix reconstruction; copying the final output still costs Θ(n). Compiler optimization of a single concatenation expression does not promise that an arbitrary loop becomes linear. A presized builder can reduce growth copies if a trustworthy bound is known. For traversal, a code-point stream is concise, while a manual loop makes original unit offsets explicit.

## H — Complexity

Validation Θ(n) time/O(1) space. Point reversal Θ(n) time and O(n) point/builder/output space. OpenJDK growth provides amortized efficient append for ordinary successful allocations; individual capacity expansion copies storage. Appending a length-k string costs O(k), not constant. A builder snapshot costs O(n) and produces separate string content. No claim that these buffers are persistent data structures is intended.

## I — Recognition

Ask “what counts as a character?” before choosing arrays or offsets. ASCII-only tasks can use small counters after validating the alphabet. File formats and search APIs often use unit offsets. Names and natural language require an explicit normalization, casing and segmentation decision.

## J — Common mistakes

`==` compares references; `equals` compares string contents. `length()` is not code-point count. Reversing points is still not grapheme-cluster reversal. `é` and `e\u0301` are different sequences until a chosen normalization is applied. Never silently lowercase with an unspecified locale. Do not describe StringBuffer's per-method locking as full transaction safety.

## K — Practice

Candidate [344. Reverse String](https://leetcode.com/problems/reverse-string/) (reported Easy) practices unit-array reversal. Candidate [541. Reverse String II](https://leetcode.com/problems/reverse-string-ii/) (reported Easy) adds bounded segments. Metadata and current access are unverified; see [central provenance](../../problems.json). Use the original point-reversal exercise below to expose the wider Unicode contract. Target20–30 minutes; status Not Started.

## L — Worked task

Reverse the well-formed point sequence `A😀B`. Raw-unit reversal gives low/high surrogate order and is invalid. Extract `[65,128512,66]`, emit66,128512,65 with `appendCodePoint`, yielding `B😀A`. The implementation and test use that exact policy. This is an original Unicode extension, not an assertion about a judge's alphabet.

## M — Exercises

1. Explain and run the snapshot example, then reverse `a😀b` without breaking its pair.
2. Construct a malformed surrogate input and show that unit frequency counting accepts its units while code-point frequency counting rejects it.

Separate answers: [SOLUTIONS.md](../SOLUTIONS.md).

## N — Interview checks

**Why immutable keys?** Mutating a key's equality/hash state can make a hash-table entry unreachable. **Does final imply immutable?** Only the reference cannot be reassigned. **Does StringBuffer make a check-then-append atomic?** Separate method calls still form a compound operation. **What is a grapheme?** A segmentation concept potentially spanning multiple code points.

## O — Revision and references

State the alphabet, unit model, null/malformed policy and output offsets. Predict `length`, point count and reversal before running code. Read source snapshots for OpenJDK `String`, `AbstractStringBuilder` and `StringBuffer` in [source receipts](../../research/source-checks.json), retrieved2026-12-09; [references](../../REFERENCES.md). These support implementation observations, not a promise about every JVM's internal layout.

[Chapter home](../README.md) · [Exercises](../EXERCISES.md) · [Solutions](../SOLUTIONS.md) · [Handbook](../../README.md)

<!-- generated-navigation -->

## Related practice and hints

Exact canonical lesson mappings appear first; remaining entries are **chapter extension practice**, whose output/state requirements may need adaptations. Reported difficulty/tags are secondary metadata; official verification/access unknown.

| Problem | Reported difficulty | Pattern tags | Priority | Estimate | Hints | Learner status |
|---|---|---|---|---|---|---|
| [541. Reverse String II](https://leetcode.com/problems/reverse-string-ii/) | Easy | Two Pointers, String | Recommended | 25 min | [Three prompts](../../PRACTICE_HINTS.md#541) | Not Started |
| [125. Valid Palindrome](https://leetcode.com/problems/valid-palindrome/) | Easy | Two Pointers, String | Must Do | 25 min | [Three prompts](../../PRACTICE_HINTS.md#125) | Not Started |
| [242. Valid Anagram](https://leetcode.com/problems/valid-anagram/) | Easy | Hash Table, String, Sorting | Must Do | 25 min | [Three prompts](../../PRACTICE_HINTS.md#242) | Not Started |

[Previous lesson](../../01-arrays/09-matrices/README.md) · [Next lesson](../02-frequency-order/README.md) · [Chapter](../README.md) · [Chapter problems](../PROBLEMS.md) · [Main handbook](../../README.md)

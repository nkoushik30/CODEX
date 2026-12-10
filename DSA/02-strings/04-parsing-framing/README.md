# Compression, framed encoding, integer parsing and balanced brackets

## A — Structure before content

Run-length compression replaces a maximal run by its unit and decimal count when count>1. It is a compact judge format, not an unambiguous general serialization: digits may be original payloads. For lists of arbitrary strings use length framing, `length#body`, with length measured in UTF-16 units. The receiver reads exactly that many units, so `#` inside a body needs no escaping.

Parsing requires a grammar. `parseAsciiInt` accepts an optional sign followed by at least one ASCII digit and consumes the entire token; overflow throws. `parseClampedPrefix` skips only leading ASCII spaces, reads one optional sign and a maximal ASCII digit prefix, clamps overflow to int bounds and returns0 if there are no digits. These are deliberately different tasks. Bracket validation accepts only `()[]{}` as its alphabet and checks matching nesting.

## B — Invariants and proofs

Compression maintains an unread suffix at read and an encoded prefix before write. Each run is counted before writing. Its encoding length is no larger than the run length, so writes cannot overwrite unread input. Framing maintains index at the next length's start; checked digits define a nonnegative int, `#` ends the header, and the body range is consumed exactly. Induction gives `decode(encode(words))=words`, including empty entries.

Strict integer parsing accumulates a nonpositive result because MIN_VALUE has no positive int counterpart. Before multiplying by10 check `result >= limit/10`, then before subtracting digit check `result >= limit+digit`. No intermediate int overflows. Prefix parsing instead uses long magnitude with bound2147483647 or2147483648 and checks `(limit-digit)/10` before extending.

The stack contains expected closing brackets for all unmatched openings, innermost on top. A closer must equal the top. Matching and popping preserves nesting; leftover entries imply missing closers, and a closer with no expected entry is invalid.

## C — Diagram

```text
list ["", "a#b", "12"] -> 0#3#a#b2#12
                                  ^ body may contain '#'
([]): expected stack after '(' [)] ; '[' [),]] ; ']' [)] ; ')' []
```

## D — Implementation steps

Compress by count-run then write symbol/count digits. Encode each length and raw body. Decode with checked decimal arithmetic, mandatory digit/delimiter, subtraction-based remaining-length check, then substring. Parse by grammar rather than catching arbitrary exceptions. Validate brackets with `ArrayDeque<Character>`, pushing the expected closer to simplify comparison.

## E — Java and validation

[StringOperations.java](../examples/StringOperations.java) provides all six routines and a runnable example. [StringOperationsChecks.java](../tests/StringOperationsChecks.java) round-trips arbitrary raw unit strings, checks malformed/truncated headers and int boundaries, compares20,000 random exact ints and prefix parses, and exercises bracket order. These are local tests, not online judge submissions.

## F — Two dry runs per major routine

Compression normal `aaabbc`: read0/end3 writes `a3`, read3/end5 writes `b2`, read5/end6 writes `c`; returned length5 and meaningful prefix `a3b2c`. Boundary `a` writes just a and returns1; empty returns0. Twelve a's write `a12`, length3. Ignore stale suffix cells beyond returned length.

Framing normal `["","a#b","12"]`: read header0 at indices0..1, body empty; next3# body a#b; next2# body12; cursor reaches end. Tricky `2#a` declares two units but one remains, so reject before slicing. `""` decodes to empty list, whereas `0#` decodes to a one-element empty-string list.

Strict parse normal `-42`: negative limit MIN, result0→−4→−42, return−42. Boundary `2147483648`: before final subtraction result is−2147483640, but limit+digit=−2147483639, so reject. `-2147483648` uses the wider negative limit and succeeds. A sign alone has no digits and rejects.

Prefix parse normal `  -42tail`: skip two spaces, consume minus, magnitude0→4→42, stop at t, return−42. Boundary `2147483648suffix`: before the final8 the bound test fails, return MAX_VALUE2147483647. `\t42` returns0 because tab is outside this parser's skip grammar; `+-12` has no digit prefix and returns0.

Bracket normal `([])`: push), push], pop] on], pop) on), stack empty→true. Tricky `([)]`: push), push], then ) differs from expected], false immediately. `(` ends with unmatched), false; empty input true. An unsupported symbol encountered by the scan throws; false may return earlier on a mismatch, so validation is not a promise to inspect every later character.

## G — Alternatives

Building compressed output separately costs O(n) extra space but simplifies the invariant. Delimiter-only serialization fails if payloads contain the delimiter; escaping or length framing solves that ambiguity. `Integer.parseInt` is suitable when its accepted grammar matches requirements, but accepts Unicode digits that our explicit ASCII grammar excludes. A single balance counter validates one parenthesis type; several bracket types require remembering order, so a stack is appropriate.

## H — Complexity

Compression Θ(n) scan time, O(log n) transient decimal-count string (at most10 units for int-sized input), O(1) fixed-machine-word workspace; the output reuses the array. Encoding/decoding O(N+headers) time and output space for N payload units. Strict parsing O(t) time/O(1) space. Prefix parsing O(t) worst-case, possibly stops early on overflow or suffix, O(1) space. Brackets O(n) time/O(n) worst-case stack.

## I — Recognition

Repeated adjacent units suggest run compression; arbitrary embedded separators suggest framing. A numeric conversion question must specify overflow, whitespace, sign and suffix behavior. Properly nested delimiters suggest a stack. Serialized string length is not byte length for a UTF-8 network protocol; adapt the format rather than mixing units.

## J — Failure modes

Never negate MIN_VALUE into a positive int. `value*10+digit` before checking overflow is too late. A decoder must check missing headers, overflow and truncated bodies. Do not split framed data on every `#`. Bracket counts alone accept `([)]` incorrectly. Do not call run-length output a reversible arbitrary-text codec without a grammar for payload digits.

## K — Practice

[443. String Compression](https://leetcode.com/problems/string-compression/) (reported Medium), [8. String to Integer (atoi)](https://leetcode.com/problems/string-to-integer-atoi/) (Medium), [20. Valid Parentheses](https://leetcode.com/problems/valid-parentheses/) (Easy). Official metadata/access unverified; Recommended443/8, Must Do20, targets35/35/20 minutes; Not Started. Length-framed serialization is an original exercise, with no premium accessibility claim.

## L — Worked task

For the local8 summary, `4193 with words` yields4193 because parsing stops at the first space after digits, while `words and 987` yields0 because the first non-leading-space character cannot begin a number. Our strict parser rejects both as whole numeric tokens. Choose the prefix parser for this task; conflating the contracts is a correctness bug, not just an API preference.

## M — Exercises

1. Round-trip `["", "#", "😀", "12"]` and reject `999999999999#x` safely.
2. Compare strict and prefix parsing for `"  +12tail"`, `"-2147483648"`, `"+"`; justify every acceptance/rejection. Show why counting brackets fails for `([)]`.

[Separate answers](../SOLUTIONS.md).

## N — Interview checks

**Why negative accumulation?** It represents the full signed-int range. **Why frame lengths?** Content delimiters no longer affect boundaries. **Can in-place compression grow?** This format never writes more units than the consumed runs. **What does synchronization change?** Nothing about a parser's grammar or overflow correctness.

## O — Revision

State the accepted language first. Track read/write or parse cursor, check before arithmetic, and distinguish malformed input from valid empty output. [OpenJDK String sources](../../research/source-checks.json) retrieved2026-12-09; grammar, proofs and code here are original. [References](../../REFERENCES.md).

[Chapter home](../README.md) · [Exercises](../EXERCISES.md) · [Solutions](../SOLUTIONS.md) · [Handbook](../../README.md)

<!-- generated-navigation -->

## Related practice and hints

Exact canonical lesson mappings appear first; remaining entries are **chapter extension practice**, whose output/state requirements may need adaptations. Reported difficulty/tags are secondary metadata; official verification/access unknown.

| Problem | Reported difficulty | Pattern tags | Priority | Estimate | Hints | Learner status |
|---|---|---|---|---|---|---|
| [8. String to Integer (atoi)](https://leetcode.com/problems/string-to-integer-atoi/) | Medium | String | Recommended | 40 min | [Three prompts](../../PRACTICE_HINTS.md#8) | Not Started |
| [443. String Compression](https://leetcode.com/problems/string-compression/) | Medium | Two Pointers, String | Recommended | 40 min | [Three prompts](../../PRACTICE_HINTS.md#443) | Not Started |
| [125. Valid Palindrome](https://leetcode.com/problems/valid-palindrome/) | Easy | Two Pointers, String | Must Do | 25 min | [Three prompts](../../PRACTICE_HINTS.md#125) | Not Started |

[Previous lesson](../03-sequences-transformations/README.md) · [Next lesson](../05-sliding-windows/README.md) · [Chapter](../README.md) · [Chapter problems](../PROBLEMS.md) · [Main handbook](../../README.md)

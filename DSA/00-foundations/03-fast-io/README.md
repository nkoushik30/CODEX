# Fast ASCII input and buffered output

## A — Why a parser is part of correctness

Many algorithm inputs contain large sequences of decimal integers separated by whitespace. A buffered parser amortizes calls to the underlying stream, but it must still define signs, EOF, malformed tokens and numeric limits. Scanner is convenient for many tasks; use a custom parser when input volume and measured/expected overhead justify it. This is not a claim that Scanner always fails time limits.

The supplied reader accepts ASCII decimal digits, optional +/−, and separators space/tab/newline/carriage-return/form-feed/vertical-tab. It rejects non-ASCII digits, punctuation and sign-only tokens. EOF before a token throws EOFException; EOF immediately after digits successfully terminates that token. Once EOF is observed, later reads remain EOF. The class does not close a caller-owned stream.

Prerequisites are byte streams, signed integer ranges and checked exceptions. For full Unicode text or locale-specific numbers, choose a different parser/normalization contract.

## B — Internal arithmetic and invariant

Digits are accumulated as a **negative** value so Long.MIN_VALUE (−9223372036854775808) can be represented directly; its positive magnitude cannot be held in a long. For a negative token use limit=Long.MIN_VALUE; for positive use limit=−Long.MAX_VALUE. Before multiplying by10 require result≥limit/10. After multiplication and before subtracting digit d require result≥limit+d. These checks prove the next negative prefix remains in range.

At every loop boundary result is the negation of the already-read decimal prefix. Each digit extends that prefix by base10 place value. Token termination either returns result for negative sign or negates it for positive sign, whose limit excluded MIN. Non-digit non-whitespace input raises NumberFormatException. Rejecting malformed input does not promise recovery/rewinding: callers should terminate or implement an explicit recovery policy.

## C — Data path

```text
blocking InputStream -> byte[4096] buffer -> ASCII/sign checks
                    -> negative long accumulator -> range-checked int if requested
long sum -> decimal string -> BufferedWriter -> flush
```

Only unread bytes remain in the buffer; refill when exhausted. Store EOF state rather than letting another call read stale buffer contents.

## D — Parser algorithm

1. Skip supported ASCII whitespace; reject missing token at EOF.
2. Read optional sign and require at least one digit.
3. Check multiplication limit, multiply by10, check subtraction limit, subtract digit.
4. Continue to whitespace or EOF; reject other characters.
5. Return signed value. For nextInt, reject long values outside int range before casting.
6. For output, write buffered decimal values and flush at the end of the batch.

## E — Complete runnable Java

[FastIO.java](../examples/FastIO.java) contains Reader, imports and a runnable sum program. By default it uses a small deterministic byte-array example so the verification script never waits for terminal input. To read actual standard input after compilation, run `java FastIO --stdin`. The format is a nonnegative count followed by that many signed-long values. Sum uses Math.addExact and throws if the total does not fit long. The reader is for blocking streams and is not a nonblocking networking protocol parser.

## F — Two dry runs

### Ordinary signs and whitespace

Input token sequence: `5 1 2 -3 4 5`.

| Token | Sign | Negative accumulator progression | Returned value | Program sum |
|---|---|---|---:|---:|
| 5 | positive | 0→−5 | count5 | 0 |
| 1 | positive | 0→−1 | 1 | 1 |
| 2 | positive | 0→−2 | 2 | 3 |
| -3 | negative | 0→−3 | −3 | 0 |
| 4 | positive | 0→−4 | 4 | 4 |
| 5 | positive | 0→−5 | 5 | 9 |

Output is `9` plus newline. Supported whitespace may span arbitrary buffer refill boundaries.

### Signed-long boundary

For `-9223372036854775808`, after18 digits result=−922337203685477580. The last digit8 passes result≥MIN/10; multiplication gives−9223372036854775800, equal to MIN+8; subtract8 reaches MIN exactly. Positive `9223372036854775808` uses limit=−MAX instead: after multiplication, −9223372036854775800 is less than limit+8=−9223372036854775799, so overflow is rejected. EOF after valid digits ends the token; the next nextLong throws EOFException on every repeat.

## G — Alternatives

Scanner handles richer tokenization but adds abstraction/regex overhead. BufferedReader with StringTokenizer is often a good simple middle ground for line-based contest input. The byte parser avoids creating a string per number but implements more edge behavior itself. None is universally optimal without input format and scale. Reading all input at once can simplify indexing but uses O(total input bytes) memory.

## H — Complexity

For B input bytes, parsing the whole stream is Θ(B) work: each byte is consumed once and each digit performs constant fixed-width arithmetic. Buffer space is O(4096)=O(1) with respect to input size. nextLong costs O(token bytes + skipped whitespace). nextInt adds an O(1) range check. The sum example retains constant data-space beyond buffers and output formatting. Buffered output does not make unlimited StringBuilder accumulation free; large batches should be bounded if memory matters.

## I — Pattern recognition

Use this template for large ASCII numeric datasets with known contracts. Use text readers for names, lines, Unicode or variable grammars. If input is interactive, timely output flushing matters; a contest batch template that waits to flush everything may violate an interactive protocol.

## J — Mistakes

Unchecked positive accumulation cannot represent MIN's magnitude. EOF must be distinct from byte0, and after EOF the buffer must not be reused accidentally. A sign alone is not zero. Narrowing to int without checking wraps/truncates. Scanner and a byte reader should not compete over the same underlying stream because buffering can consume bytes unexpectedly. Closing System.out/System.in in a reusable helper surprises callers; this example flushes output but leaves caller-owned streams open.

## K — Practice

Use the format-specific tasks below and local supplied inputs; attaching unrelated LeetCode problems to byte parsing would not teach this contract. For algorithm practice, use the shared index after reading inputs correctly.

## L — Worked program

Read N and N longs, calculate an exact long sum and print it. The example in F returns9. N<0 is rejected; premature EOF is an error; a malformed token or overflowing sum is an error. Correctness follows from the token invariant plus the loop invariant that sum equals the exact sum of the first i values if no checked overflow has occurred. n values are streamed without storing them all.

## M — Exercises

1. Test the sum program with mixed ASCII whitespace and `+0`, `-0`, and an EOF directly after the last digit. Expected sum of `3 +0 -0 7` is7.
2. Create an input longer than4096 bytes containing boundary long values and verify round-trip parsing across buffer refills; then test a sign-only final token and repeated reads after EOF.

The [separate solutions](../SOLUTIONS.md) explain expected behavior and point to executable tests.

## N — Interview questions

**Why negative accumulation?** MIN's magnitude is one larger than MAX. **Is buffer space input-sized?** The fixed buffer is not; storing all tokens would be. **Why explicit EOF state?** Subsequent calls must not read stale bytes. **Follow-up:** define behavior for trailing garbage and whether the parser may recover after an error.

## O — Revision

Define grammar/sign/EOF rules, prove range checks, separate parsing from algorithm logic, flush appropriately. Five checks: parse MIN, reject MAX+1, read a token crossing a refill, reject lone sign, and distinguish EOF after digits from missing token.

References: [Java17 InputStream API](https://docs.oracle.com/en/java/javase/17/docs/api/java.base/java/io/InputStream.html) is a reference target; direct Oracle web access is proxy-blocked. The actual APIs used here compile and execute on Temurin17; [validation record](../../VALIDATION_REPORT.md).

[Previous: Java essentials](../02-java-collections/README.md) · [Chapter home](../README.md) · [Main handbook](../../README.md) · [Next: problem-solving method](../04-problem-solving/README.md) · [Practice](../PROBLEMS.md)

<!-- generated-navigation -->

## Related practice and hints

This topic uses the original chapter exercises rather than assigning unrelated judge problems. Use [mixed collections](../../collections/MIXED.md) for transfer practice and [separate hints](../../PRACTICE_HINTS.md) after identifying the relevant pattern.

[Previous lesson](../02-java-collections/README.md) · [Next lesson](../04-problem-solving/README.md) · [Chapter](../README.md) · [Chapter problems](../PROBLEMS.md) · [Main handbook](../../README.md)

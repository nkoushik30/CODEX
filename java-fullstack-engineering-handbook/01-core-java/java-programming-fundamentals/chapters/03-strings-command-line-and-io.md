# Java strings, command-line arguments and input/output

**Prerequisite:** [control flow, methods and arrays](02-control-flow-methods-and-arrays.md). **Outcome:** distinguish byte, UTF-16 unit and Unicode code point; design a deterministic CLI; and stream a bounded input without confusing corrupted data with end of file. The shipment example accepts a deliberately small TSV grammar. It is not a general CSV or TSV parser.

## String values and indexes

`String` represents immutable text. Operations such as `replace`, `strip`, `substring` and concatenation do not mutate the original; assign or return the result when needed. A variable can still be rebound to a new string. Use `equals` for exact string contents, and avoid comparing text by `==` even when literals happen to share an identity. Hash-based collections rely on equality. If two inputs encode different Unicode sequences that look alike, exact equality can be false. Canonical normalization, case policy and locale are domain decisions. A product key, security identity and display label may have different rules. For a display label `"Caf\u00e9"` and `"Cafe\u0301"` can look the same, while `equals` only returns true after a suitable agreed normalization. Do not silently normalize keys in only one part of a system.

Java exposes UTF-16 indexing for `String.length()`, `charAt()` and substring offsets. A supplementary code point needs a surrogate pair. For `"A🚀"` the UTF-16 length is 3, the code point count is 2, and explicit UTF-8 serialization uses 5 bytes. A displayed grapheme may combine several code points. Check which unit a UI, API or storage contract actually bounds. `substring(begin,end)` includes `begin` and excludes `end`, but using arbitrary UTF-16 bounds can split a surrogate pair. Use `offsetByCodePoints` or domain-appropriate segmentation when you need complete characters under a defined unit contract. The JDK may optimize storage internally. That implementation detail does not change the API's UTF-16 behavior. [TextProbe](../examples/src/handbook/fundamentals/TextProbe.java) demonstrates these distinctions.

| Operation | Meaning | Boundary condition |
|---|---|---|
| `length()` | Number of UTF-16 units | Not necessarily code points or bytes. |
| `codePointCount(0, text.length())` | Code points under Java's traversal rules | Reject isolated surrogates if your data contract requires scalar values. |
| `equals()` | Exact sequence equality | Normalization or locale-aware collation has a different purpose. |
| `isEmpty()` | Length exactly zero | `" "` is not empty. |
| `isBlank()` and `strip()` | Whitespace policy based on Unicode-aware Java classification | NBSP and some other characters may differ from product definitions of whitespace. |
| `split("\\t", -1)` | Regex tab split retaining trailing empty fields | No escaping or quoting rules. |

`StringBuilder` is a mutable character buffer appropriate for one owner assembling output or a bounded line. `append` avoids creating a new complete string for each appended fragment. A single simple concatenation expression can already be optimized by the compiler/runtime; measure hot functions rather than replacing every `+`. `StringBuffer` provides synchronized operations, but multiple calls do not form an atomic compound transaction just because each owns a lock. When there is no shared ownership, prefer `StringBuilder` for this kind of local buffer. `toString()` returns an immutable string. Changes to the builder after that point do not change the returned value.

## The shell and the Java entry point

The shell tokenizes and expands a command before the Java application receives `main(String[] args)`. Quotes in shell syntax group a filename containing spaces; those grouping quotes are not part of the resulting value. Avoid splitting an argument on spaces again when it is already one filename. Use `--` if your option parser supports it to distinguish filenames and options, and document special values. This CLI accepts exactly one argument: a file path or literal `-` meaning standard input. It does not invoke a shell or treat the path as executable text. Validate grammar before dispatch. `Path` APIs handle paths better than converting backslashes or slashes by hand.

The entry point sends successful records to stdout and diagnostics to stderr. It returns 0 on success, 2 for an invalid invocation or record, and 1 for I/O, malformed bytes or overflow. `run` takes streams as parameters for deterministic tests. Only the entry point maps status to process exit. A filename or raw damaged record need not be printed in an error. Here row number and category are sufficient. An input file is owned by the CLI; standard input is borrowed and isn't closed by the helper. A caller should inspect exit status as well as stdout. Unix pipelines may only expose the last process's status unless the shell is configured to detect earlier failures.

## Decode bytes before interpreting fields

An `InputStream` yields bytes; an `InputStreamReader` decodes bytes into characters using an explicit charset or decoder. Never assume a filename extension, platform locale or shell setting determines file encoding. The JDK CLI fixture specifies UTF-8 and configures a `CharsetDecoder` to report malformed or unmappable data. This prevents accidental replacement characters from becoming accepted keys. Canonical normalization solves a different problem and cannot repair broken UTF-8. End of stream is different from a decode error or an I/O exception. A file with a UTF-8 BOM would begin with an extra code point for this decoder and this contract rejects it as part of the first SKU. If upstream uses a BOM, explicitly accept it only where specified and test it.

`BufferedReader` amortizes I/O and offers a `readLine()` API that distinguishes an empty line from null end of input. `readLine()` alone does not cap line length. The lab's [bounded reader](../examples/src/handbook/fundamentals/ShipmentReader.java) accumulates at most 128 UTF-16 units and detects LF, CRLF and lone CR. It uses a one-character mark/reset to peek after CR without losing the next record. End-of-file without a trailing newline still emits the final nonempty line. Reject an oversized record when the extra character arrives, rather than materializing an arbitrary-length line and checking later. In a network service, also define maximum total bytes, record count, time limit and admission policy. This local CLI checks line length but has no network or deadline contract.

`Scanner` tokenizes an input using a delimiter pattern (whitespace by default) and provides convenience methods such as `nextInt()`. It applies locale and radix rules, which can differ from a strict serialized integer grammar. `nextInt()` consumes an integer token, while `nextLine()` reads to the next line ending from the current location. Mixing them can expose a residual empty or partial line. For a small interactive (or in-memory) example, use an explicit locale and handle `hasNextInt()` or validation deliberately. For reproducible imports with line numbers and separation of fields, a buffered line parser gives more control. Some `Scanner` I/O errors are recorded for `ioException()` rather than being thrown through token methods, so check its reporting contract when using a file source. `try` with resources closes owned streams whether parsing succeeds or throws.

## Worked shipment pipeline

Input is strict UTF-8. Nonblank records contain exactly three tab-separated fields: ASCII SKU beginning with `A–Z`, a nonblank label of up to 32 code points with no ISO controls or isolated surrogates and no leading or trailing `strip()` whitespace, and one to six plain ASCII quantity digits whose integer value is positive. Only exactly empty lines are skipped. Label normalization is not enabled, because it is display data rather than a lookup key in this exercise. Status precedence matters: decoded data is buffered, so an input-byte failure can appear before a nearby earlier row is otherwise validated. No success summary is written until all consumed input has passed checks.

```mermaid
flowchart LR
    Bytes[File bytes or borrowed stdin] --> UTF[Strict UTF-8 decoder]
    UTF --> Line[Bounded line read]
    Line --> Parse[Validate SKU, label and quantity]
    Parse --> Sum[Checked accumulators]
    Sum --> Out[Print only after EOF]
    UTF -.-> Error[Status 1 or 2 and stderr]
    Parse -.-> Error
```

**Beginner:** compare length for `A🚀` in UTF-16, code points and bytes. **Intermediate:** run a fixture containing CRLF, an actual blank line and no trailing newline. Verify the skipped and summary counts. **Advanced:** corrupt a byte or put an invalid last row after valid rows. Verify failure status and that stdout stays empty. The tested example includes owned file mode and stdin. Run `./verify.sh` from the [module directory](../README.md). A direct run after `javac -encoding UTF-8 -d out examples/src/handbook/fundamentals/*.java` looks like `java -cp out handbook.fundamentals.ShipmentCli "shipment list.tsv"`. In exploratory code, use a scratch directory for `out`.

The parser runs in O(total decoded input length) time and O(max supported line size) auxiliary space beyond reader buffers and fixed counters. It does not retain labels or rows. Checked accumulation guards supported numeric range. Avoid claiming that the character cap equals a byte cap. Stable byte bounds depend on encoding and where the cap is applied. Troubleshoot by comparing declared encoding, first bytes of a synthetic fixture, actual field count and newline convention. Do not start by changing charset until the source contract is understood.

## Study next

Use the [practice set](../io-practical-tasks.md), [workplace scenarios](../io-scenarios.md), and [assessment](../io-assessment.md) to demonstrate each boundary independently.

## Research notes

Checked on 2026-12-08 against OpenJDK 21 update sources and the executed JDK 21 lab. The initially attempted `CharsetDecoder.java` path did not resolve in that upstream tree; decoder behavior was verified through its [`Charset` API](https://github.com/openjdk/jdk21u/blob/master/src/java.base/share/classes/java/nio/charset/Charset.java), [`InputStreamReader`](https://github.com/openjdk/jdk21u/blob/master/src/java.base/share/classes/java/io/InputStreamReader.java) and malformed-byte regression test. [String](https://github.com/openjdk/jdk21u/blob/master/src/java.base/share/classes/java/lang/String.java) · [StringBuilder](https://github.com/openjdk/jdk21u/blob/master/src/java.base/share/classes/java/lang/StringBuilder.java) · [StringBuffer](https://github.com/openjdk/jdk21u/blob/master/src/java.base/share/classes/java/lang/StringBuffer.java) · [Scanner](https://github.com/openjdk/jdk21u/blob/master/src/java.base/share/classes/java/util/Scanner.java) · [BufferedReader](https://github.com/openjdk/jdk21u/blob/master/src/java.base/share/classes/java/io/BufferedReader.java)

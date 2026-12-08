# Practice: Java strings, command line and I/O

Use a scratch directory, local synthetic files and a full JDK 21. Run `./verify.sh` in the module, then the beginner exercises. Compare independent work with the [solutions](solutions/io-practical-tasks.md).

## Immutable strings and equality

**JAVA-TXT-01 · Guided.** Compare `new String("Book")` with `"Book"` using identity and value equality. Demonstrate that `strip()` does not rewrite its receiver. Use `"Cafe\u0301"` and `"Caf\u00e9"` to show exact equality before and after a deliberate NFC transformation.

**JAVA-TXT-02 · Independent.** Design duplicate display-label detection with explicit NFC and a stable whitespace rule, while leaving ASCII SKU lookup unchanged. Build a small alias index and test a raw decomposed label plus a composed one. Explain whether normalization merges all visually indistinguishable values.

## Code units, bytes and buffers

**JAVA-UNIT-01 · Guided.** Run `TextProbe`, then compute UTF-16 length and UTF-8 byte length for `A🚀`. Build the original label with `appendCodePoint`. Show that changing a builder after building a string does not mutate the prior string.

**JAVA-UNIT-02 · Independent.** Write `prefixCodePoints(String,int)` that returns a prefix on code-point boundaries and rejects negative requested counts. Test empty string, count 0, a request larger than input, and `A🚀Z` with count 2. Say whether it preserves user-perceived grapheme groups.

## Command-line arguments and owning streams

**JAVA-CLI-01 · Guided.** Create a UTF-8 scratch file named `shipment list.tsv`. Run with the quoted filename and then pipe its same contents to `ShipmentCli -`. Compare output and statuses. Remove quoting in a scratch invocation and identify where tokenization happened.

**JAVA-CLI-02 · Independent.** Build `WordCount` accepting one explicit file or `-`, refusing extra args, and printing newline-delimited line count including empty lines. Borrow `stdin` and close only an owned file. Ensure a failed decoder or late I/O read prints no successful count. Test missing args, invalid path and end-of-file without newline.

## Scanner tokens and buffered lines

**JAVA-READ-01 · Guided.** Run a scratch `Scanner` on `"17\ntag\n"` with `nextInt()` then `nextLine()` twice. Explain the first residual line. Read the same content with buffered logical lines and record distinct EOF and empty lines.

**JAVA-READ-02 · Independent.** For TSV `key<TAB>name<TAB>count`, implement boundary parsing with an explicit field count and trailing empty behavior. Show the effect of default `split("\\t")` on `"A\tlabel\t"`. Reject a blank count, reserved tab in a label and Unicode digits in ASCII count fields.

## Decoder, newline and record bounds

**JAVA-DEC-01 · Guided.** Construct bytes `C3 28` in a scratch test. Use replacement and report policies separately and compare. Run the shipment checks for CRLF, bare CR, empty lines and EOF ending. Identify whether a byte, UTF-16 unit or code point is bounded by each check.

**JAVA-DEC-02 · Independent.** Extend the line-reader rule to accept exactly 256 UTF-16 units and fail on the first extra unit without creating a full unbounded string. Retain empty-line/EOF distinctions, preserve CR-only lookahead, and test a supplementary code point at the boundary.

## Validation, diagnostics and performance

**JAVA-DAT-01 · Guided.** Put a valid row before an invalid last quantity and verify that successful output remains empty. Compare valid rows 32 and 33 supplementary characters in the label. Record exit category and line number without dumping raw content.

**JAVA-DAT-02 · Independent.** Design a scanner for very large inputs with a byte budget, record count budget and checked sum, while still producing a single all-or-nothing summary. Decide where to enforce each budget and create deterministic fixtures for overflow and read failure after earlier good rows.

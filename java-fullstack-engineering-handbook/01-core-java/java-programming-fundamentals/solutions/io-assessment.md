# Java text and I/O assessment answers

1. String original content doesn't change; StringBuilder edits mutable buffer and emits immutable String snapshots.
2. Buffer operations are synchronized individually. A sequence of operations can interleave unless additionally coordinated.
3. UTF-16 element, Unicode point and encoded storage/transmission octet are different accounting units.
4. Exact equality compares sequence. Canonically equivalent sequences can differ in their representation.
5. It can unify canonical forms under supported policy. It doesn't prove user identity or merge every lookalike.
6. Shell quotes are parsed before Java and preserve the path as one argument; don't split that value again.
7. `main` owns process boundary. Delegate parsing and validation through callable methods and return stable status.
8. Stdout is accepted data/summary; stderr carries diagnostics so a parser doesn't count failures as data.
9. InputStream reads bytes; decoder translates to characters; BufferedReader provides buffering and a logical line API.
10. Reporting surfaces a read error. Replacement inserts a substitute character that could conceal an invalid record.
11. BufferedReader works with line terminators; Scanner tokenizes by delimiter and parses according to locale/radix.
12. Clean EOF is normal completion. Read/decoder failure can leave incomplete work and must block summary.
13. Reject before accumulating an arbitrarily long decoded record. Handle line terminators, EOF and cap independently.
14. Close resources you open. Honor borrower lifetime and read-ahead contract for stdin or caller-owned streams.
15. Bytes and UTF-16 units aren't generally equal, and a per-line cap does not control the whole file.
16. 3, 2, 5 respectively.
17. `equals` true. The constructed object and literal are distinct references so `==` false.
18. Three fields, with third empty.
19. Empty string, then null.
20. Three logical rows, a, b and c.
21. Quote filename in shell and inspect argv length. Java doesn't reconstruct missing grouping.
22. Configure a strict UTF-8 decoder with REPORT and fail before publication.
23. A token read can leave the line delimiter. `nextLine()` reads rest of current line first. Use line-only parsing when line shape matters.
24. Accumulate within a defined cap while reading or use a trusted outer size limit before readLine.
25. Wait for validated EOF before printing summary and record failure status in regression test.
26. Retain trailing empty values with negative split limit, require three fields, validate syntax and report blank separately if needed.
27. Mark one unit at CR, read once, keep LF consumed or reset when the read returns other input.
28. Count and offset by code points before substring. Grapheme segmentation requires a different contract and algorithm.
29. Missing args 2 and stderr, invalid record 2 and stderr, missing input 1 and stderr. All have empty successful stdout.
30. Use UTF-8 record with Euro and rocket in label, no ending newline on last row, and a count such as empty or 0. Confirm labels first in a valid separate fixture and that invalid final record suppresses summary.

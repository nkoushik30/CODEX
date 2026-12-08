# Java text and I/O interview bank

| # | Question | Short answer and reasoning | Common mistake | Follow-up |
|---:|---|---|---|---|
| 1 | What is String immutability? | Operations yield values without mutating the original. Reference variable can still rebind. | Assume strip changes receiver. | How show this in one test? |
| 2 | `equals` vs `==` for text? | Content equality vs reference identity. | Depend on literal interning. | When are equivalent-looking strings unequal? |
| 3 | What does length count? | UTF-16 code units. | Equal to bytes or glyph count. | Give a supplementary example. |
| 4 | `charAt` and surrogate pairs? | It can return one UTF-16 unit of a supplementary character. | Treat char as full code point. | Use code point iteration instead. |
| 5 | How bound UTF-8 byte length? | Measure or restrict serialized bytes under an explicit charset. | `length()` is byte count. | Count `A🚀`. |
| 6 | What does NFC normalize? | Canonically equivalent Unicode forms according to normalization rules. | Merge all visually similar strings. | When not to normalize identifiers? |
| 7 | Blank or empty? | Empty has zero units; blank tests whitespace under declared API classification. | Treat individual spaces as no input unnoticed. | How does shipment grammar treat spaces? |
| 8 | Why use a StringBuilder? | Mutable local accumulation can avoid repeated full intermediate strings. | Shared concurrent access assumed safe. | Does toString preserve immutability? |
| 9 | When choose StringBuffer? | Method synchronization can help when intended shared operations fit it. | Multiple calls collectively atomic. | Need a wider lock? |
| 10 | Is `+` always inefficient? | No. Single expression and loop concatenation differ and compilers optimize some forms. | Replace every concatenation blindly. | What would you measure? |
| 11 | Who splits CLI fields? | Shell or caller constructs args before Java starts. | Split a quoted path again. | How receive literal spaces? |
| 12 | What belongs on stdout? | Contract-defined successful machine-readable output. | Mix printed errors into success. | Test late failure. |
| 13 | Why expose `run` separately? | Allows testing input, outputs and status without terminating the process. | Deep helper calls System.exit. | Who owns file cleanup? |
| 14 | What does InputStream yield? | Bytes. | Assume Unicode characters. | Why wrap a Reader? |
| 15 | What is Reader decoding? | Translate bytes into characters under specified charset and policy. | Infer from extension or locale. | How handle truncated bytes? |
| 16 | Reporting versus replacement? | Reporting fails on invalid encoding; replacement can conceal corruption. | Treat replacement as original data. | Where is policy configured? |
| 17 | Why use BufferedReader? | Buffers character I/O and supports reading logical lines. | Assuming readLine caps length. | How build a cap? |
| 18 | Empty line versus EOF? | Empty string versus null from readLine. | Stop iteration at empty content. | What about absent final newline? |
| 19 | Why retain trailing split fields? | Distinguishes blank last field from absent column. | Default split sufficient for TSV validation. | Test `A<TAB>label<TAB>`. |
| 20 | What are Scanner tokens? | Parsed values split by delimiter/locale/radix rules. | Ignore scanner locale. | Why mixes nextInt and nextLine poorly? |
| 21 | Does `Scanner` expose I/O failure? | It can record failure for `ioException()` and treat input as ended. | Assume all token failures throw same I/O exception. | How distinguish EOF? |
| 22 | Who closes stdin? | Owner of the process stream according to contract; borrowed helpers shouldn't close it. | Same try-with-resources policy for borrowed vs owned input. | What if reader prefetched data? |
| 23 | How handle CRLF read-ahead? | Consume LF after CR, reset on non-LF so next row starts correctly. | Drop first char after each CR. | Fixture for CR-only? |
| 24 | How verify all-or-nothing summary? | Do not print content until EOF and successful validation. Assert status and both streams after invalid suffix. | Successful output followed by ignored diagnostic. | Test decode failure after a prefix. |
| 25 | Is the line cap a file cap? | No. Unit bound per decoded line differs from bytes and records across whole file. | Claim constant elapsed cost for infinite input. | Add total limits where needed. |

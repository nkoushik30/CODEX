# Java text and I/O assessment

Complete without running code first, then verify select fixtures and consult the [answer key](solutions/io-assessment.md).

## Concepts

1. Explain immutable String versus mutable builder.
2. Describe StringBuffer synchronization scope.
3. Distinguish code unit, code point and UTF-8 byte.
4. Why can similar-looking labels compare not equal?
5. When does an NFC mapping help and when does it not establish identity?
6. Explain shell argument grouping with a filename containing spaces.
7. Separate a program's argument check and process status from record parsing.
8. Discuss stdout versus stderr in a data pipeline.
9. Explain InputStream, decoder and BufferedReader in order.
10. Contrast decoder report and replacement policies.
11. How do BufferedReader logical lines differ from Scanner tokens?
12. Why handle an I/O error separately from EOF?
13. Define the role of a bounded-line reader.
14. Distinguish owned resource from borrowed stream.
15. Why keep a decoded line cap and total byte budget separate?

## Predict

16. Give UTF-16 length, code points and UTF-8 bytes of `A🚀`.
17. Explain output of `new String("abc").equals("abc")` and `==`.
18. *For input containing an actual tab*, what is split count for `"A\tlabel\t".split("\t", -1)`?
19. What does `readLine()` return first on an input containing only `\n`, and next?
20. Estimate the number of logical rows in `"a\r\nb\rc"`.

## Debugging

21. A CLI file with spaces is expanded into several args unexpectedly.
22. A damaged UTF-8 sequence is silently imported with replacement.
23. A Scanner returns an unexpected empty line immediately following `nextInt()`.
24. A reader checks max length only after `readLine()` created a huge string.
25. An importer prints `success` before catching a bad last row.

## Applied

26. Design format checks for a TSV row with a required trailing field.
27. Implement logic to peek after CR without consuming a non-LF value.
28. Explain how to return a code-point prefix safely without treating it as grapheme-limited.
29. Set expected statuses and streams for missing args, invalid record and missing input file under the chapter contract.
30. Design a regression fixture combining Euro sign, supplementary character, EOF without newline and an invalid final count.

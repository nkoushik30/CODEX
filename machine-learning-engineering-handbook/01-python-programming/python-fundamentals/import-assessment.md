# Python feature import assessment

Complete each group and keep evidence from your work. Compare with the [answer key](solutions/import-assessment.md) after finishing.

## Concepts

1. Where can a Python syntax error arise?
2. When use a typed domain exception?
3. Why use a narrow try block?
4. When does try-else run?
5. What does a finally suite contribute?
6. What is the cost of returning from finally?
7. What is an explicit exception cause?
8. How do text and binary reads differ?
9. Why specify UTF-8 and strict decoding?
10. Why inspect JSON pairs rather than a decoded dictionary for duplicates?
11. Why distinguish boolean and numeric JSON values?
12. How does a sibling staging file support publication?
13. What shapes are module exports meant to stabilize?
14. Why test both normal imports and `-m`?
15. Why distinguish durable publication and atomic visibility?

## Resource calculations

16. Compute data rows remaining after accepting 9,995 under a 10,000-record cap.
17. A valid logical row has exactly 4,096 decoded characters plus one LF. What length is returned and how many characters count toward the cap?
18. If a segment has 40 ASCII characters and three UTF-8 code points encoded in two bytes each, give byte and character lengths.
19. A staged file of 4 MiB replaces an old file of 2 MiB. Roughly how much file content can coexist before replacement finishes?
20. If an input has 500 rows and the last fails, how many rows can have been written to staging and how many new rows become visible at the destination?

## Output prediction

21. What is the shell exit code of `python -m feature_import` with no operands?
22. What happens for one row `{"id":"A","value":0}` with no final newline?
23. What does `type(json.loads("true")).__name__` evaluate to?
24. For a bad row whose first parser exception is JSONDecodeError, what does `type(error.__cause__).__name__` give on the translated exception?
25. What process data is emitted by `python -c 'import feature_import'` under the supported import path?

## Data and pipeline diagnosis

26. Late JSON syntax failures erase the existing output. Which stage is misordered?
27. A controller silently trains on fewer records because it catches UnicodeDecodeError and treats it as EOF. What should change?
28. Why did checking for duplicates after standard json.loads find none?
29. A packaged script raises an attempted relative import error when called by filename. Fix the invocation.
30. Feature ingestion accepts NaN and bool because it checks only conversion to float. Fix the policy.

## Design scenarios

31. How would you certify dataset publication for a separate downstream engine?
32. How would you handle multiple producers racing to replace the same destination?
33. An analyst wants to save all rejected raw rows in job logs. What structured signal can replace that?
34. A job must retain old permissions after publication. How would you test the change?
35. A customer requires recovery after power loss. What is needed beyond the current case?

## Completion test and self-assessment

- Demonstrate silent import, successful module execution and distinction among usage, validation and I/O failures.
- Verify strict decoding, feature bounds, duplicate fields, same-file protection and staged cleanup.
- Build and test a new schema rule with valid, invalid, late failure and preservation cases. Explain the guarantees under the local filesystem assumptions.

Use this scale. Level 0 is unfamiliar. Level 1 identifies the terms. Level 2 explains the concepts with examples. Level 3 implements or designs with guidance. Level 4 independently implements or designs, tests and diagnoses failures.

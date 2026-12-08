# Python types and control flow assessment

Work independently and verify with CPython 3.12. See the [answer key](solutions/numeric-assessment.md) after completing all sections.

## Concepts

1. Distinguish name, object, type and identity.
2. How can an annotated variable still receive an invalid external value?
3. Why can booleans join an int-only feature column unintentionally?
4. Which numeric representations are source literals rather than portable text protocols?
5. Why distinguish `None`, zero and empty strings?
6. Why is there no implicit meaningful numeric ordering over complex values?
7. What can happen converting a huge int to float?
8. How do `int()` and `//` handle negative values?
9. Why is validating finiteness necessary after parsing float text?
10. Define lazy operand evaluation for Python `or`.
11. Why choose exact types rather than `isinstance` in this chapter's schema?
12. What does an iterable guarantee about reuse?
13. Explain a pattern guard's role.
14. When does `for ... else` execute?
15. What part of the batch classifier's memory grows with row count?

## Calculation and output prediction

16. Predict `-2**2`, `(-2)**2`.
17. Predict `divmod(-1001,1000)` and reconstruct the original.
18. Compute `0x2A + 0b100`.
19. Predict `0 or 5` and `None if 0 else True`.
20. Compute accepted, rejected and skipped counts in the demo.
21. Predict `False in {0}` and the length of `{1: 'one', True: 'yes'}`.
22. Predict `bool('false')` and `float('nan') == float('nan')`.
23. Predict `2 < 3 < 3` and `int(-3.9)`.
24. Predict behavior of `[1,2][True]` and explain why.
25. Track next output when `g=iter([0]); list(g); list(g)`.

## Debug

26. Training code overwrites valid zeros with its default using `or`.
27. Numeric scoring sometimes raises an overflow converting a large integer.
28. Strict JSON serialization fails after model preprocessing.
29. A nested search keeps running beyond the desired first match.
30. A stream reports ten samples and zero events after a second pass.

## Applied design

31. Write a strict contract for a percent feature encoded as integer text.
32. Propose error statuses and logs for values outside supported feature magnitude.
33. Design a verification plan comparing online and offline parser behavior.
34. Preserve source row position when skipping heartbeat and rejecting malformed record kinds.
35. Decide whether an all-heartbeat batch should publish a successful model input array. State an alternative supportable under a different API.

## Practical check

Run the numeric batch fixture and replace one valid measurement with a nonfinite value in a scratch copy. Assert error reason and counts, then produce a passing test for valid zero. Passing requires explaining why these inputs trigger different branches and which behavior you expect if the input source is exhausted.

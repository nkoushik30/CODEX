# Java fundamentals assessment

Attempt without executing the snippets, then verify short programs and compare with the [answer key](solutions/assessment.md).

## Concepts

1. Explain source file, package, output directory and runtime classpath in the examples.
2. What does an import do and what does a launcher do?
3. What code should a CLI `main` own and what code should it delegate?
4. Give a keyword, a literal and a contextually inferred variable.
5. What is the difference between an unassigned local and a default-initialized field?
6. What is shallow immutability and why can `final` allow mutation?
7. Describe value pass-by-copy for an object argument.
8. Compare `char` and a Unicode code point.
9. Why is `Integer` nullable while `int` is not?
10. How do wrapper reference comparison and value comparison differ?
11. Why may writing a long destination still let int overflow happen?
12. How do casting and checked conversion differ?
13. In what contexts do short-circuit and bitwise operators behave differently?
14. State storage and rounding assumptions for integer minor units.
15. Give one reason to choose `BigDecimal` instead of fixed-width checked integer arithmetic.

## Predict results

16. `long x = Integer.MAX_VALUE + 1;`
17. `int x = 1 << 32;`
18. `int x = -7 / 3; int y = -7 % 3;`
19. `Integer x = null; boolean b = x != null && x > 0;`
20. `String x = "total=" + (1 + 3);`

## Debug and repair

21. A CLI named `handbook.Quote` is started with classpath pointed at `out/handbook`.
22. `boolean valid = boxed != null & boxed > 0;` fails on missing values.
23. `short calories = (short) input;` accepts a huge integer as a small positive one.
24. Stock flags are decoded as signed bytes and `128` looks like `-128`.
25. A configured public compile-time constant changed, but an older caller produces the prior value.

## Design and calculation

26. Compute discount and tax for a subtotal 3,597 at 1,000 discount bps then 825 tax bps, rounding at each step.
27. Design validation for a quantity that must accept plain text digits from 0 to 1000.
28. Give one failing input value for `long cents = amount * quantity`, where both operands are int.
29. Explain expected CLI statuses for missing input, unknown flags and overflow and how you would test them.
30. Design a pre-release test proving same-prefix input and enterprise test formatting cannot hide a one-cent error.

## Performance task

Use a scratch project to implement your own minor-unit calculation with checked arithmetic, explicit flags and one error code for invalid quantities. Compile with warnings treated as errors and verify a hand-calculated case plus rejected inputs. Passing means predicting evaluation and documenting the supported range, not memorizing operators.

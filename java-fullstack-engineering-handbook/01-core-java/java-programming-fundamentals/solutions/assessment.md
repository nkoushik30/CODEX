# Java fundamentals assessment answers

1. Java sources declare a package. `javac -d out` places class files in package paths under `out`, which is the classpath root for the launcher.
2. Imports allow simple source names. The launcher finds the compiled class and enters `main`.
3. `main` owns argument and process boundary. Shared arithmetic and validation live in callable methods.
4. `return` is a keyword, `false` is a literal, and `var count=1` infers int.
5. Local reads require definite assignment. Primitive and reference fields have defined defaults when applicable.
6. A final reference cannot point somewhere else, but reachable mutable state may still change.
7. Copies of references can reach the same object. Callee reassignment leaves caller binding unchanged.
8. `char` is a UTF-16 unit, and supplementary code points need a surrogate pair.
9. A wrapper is an object reference and can hold null. A primitive always has a primitive value when assigned.
10. With two wrapper references `==` means identity. `equals` checks the class's value contract.
11. Binary expression types determine arithmetic before assignment. Use a long operand before the operation.
12. Narrowing can discard information. Checked conversion raises on an out-of-range destination.
13. Logical short-circuiting can suppress evaluation of the right side. Integral bitwise operators combine bits, and boolean `&` and `|` evaluate both sides.
14. State unit, valid bound, sign and where the declared rounding applies. Check final results on every operation that can overflow.
15. Decimal fractional requirements or amounts outside a fixed minor-unit format may need decimal arithmetic with an explicit precision policy.
16. `-2147483648` widened to long.
17. `1` since only the lowest five bits of 32 select distance.
18. `x=-2`, `y=-1`.
19. `false`; the right comparison is skipped.
20. `total=4`.
21. Use `java -cp out handbook.Quote`.
22. Use `&&` so null unboxing is skipped.
23. Validate the full permitted input range before casting, or use checked conversion.
24. `Byte.toUnsignedInt` interprets the eight bits as `0..255`. Validate the typing at the input boundary.
25. Recompile client and producer or use a dynamic/configuration API. Verify what the packaged client actually uses.
26. Discount rounds to `360`, tax rounds to `267` on `3,237`, total `3,504`.
27. Define length and grammar, parse after rejecting other characters, check integer bound, and test `1000`, `1001`, blank, sign and Unicode.
28. With amount `Integer.MAX_VALUE` and quantity 2, int wraps to `-2` then widens. Widen before multiplying or call `Math.multiplyExact((long) amount, quantity)`.
29. Missing and unknown flag use 2, overflow 1. Compare numeric exit and empty stdout on each failure, and familiar nonempty stdout on success.
30. Use an independent decimal implementation with explicit rounding, include half-cent and multiple-rate cases, and compare all components rather than only a formatted string or prefix.

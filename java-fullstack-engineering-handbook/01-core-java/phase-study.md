# Java values, control flow and small programs

Java primitive values have language-defined operations. `int` arithmetic can overflow, integer division rounds toward zero and `double` cannot exactly represent most decimal fractions. Use integer minor units or `BigDecimal` with a rounding rule for money. A reference can be null. Passing a reference argument passes its value, so a method can mutate the object it references but assigning a different reference does not rebind the caller's variable. Wrapper unboxing of `null` throws `NullPointerException`. Compare object values with `equals` where appropriate and use `==` for identity or primitive equality.

`if`, `switch` and loops express decision and repetition. Use `switch` expressions for exhaustive value selection when the domain is closed. `break` ends a loop or switch context, while `continue` advances iteration. Array indices range from zero through length minus one, and multidimensional arrays can have rows of different lengths. `String` is immutable and `StringBuilder` supports efficient incremental construction when you own one buffer. Overloads are selected by compile-time argument types. Keep methods narrow, declare package names explicitly and separate I/O from testable calculation.

## Interview and revision

Predict `7/2`, `(double) (7/2)` and `7/2.0`. Explain where numeric conversion occurs. Each prints `3`, `3.0`, and `3.5` respectively.

## Practice

Complete the [guided and independent exercises](PRACTICE.md), then compare with the [worked solution](SOLUTIONS.md).

## References

Supporting source locations accessed on 2026-12-08. Reference versions support the cited mechanism areas and do not constitute a verified compatibility matrix for later integration exercises.

- [OpenJDK ArrayList API and implementation](https://raw.githubusercontent.com/openjdk/jdk21u/master/src/java.base/share/classes/java/util/ArrayList.java)

# Java exception handling

This topic covers the Java exception hierarchy, checked and unchecked exceptions, errors, `try`, `catch`, `finally`, `throw`, `throws`, custom failures, propagation, try-with-resources, chaining and handling practice. It uses a synthetic import reader. Compile with Java 21 using `./verify.sh`.

## Failure types and contracts

`Throwable` branches into `Error` and `Exception`. Application operations generally propagate or handle anticipated exceptions. `RuntimeException` and its subclasses are unchecked. Other exception classes are checked, which requires a catch or `throws` declaration. This rule is a compiler constraint, not a substitute for deciding which caller can recover. Use `IllegalArgumentException` for malformed call arguments, `IOException` for file access and a domain exception for rejected rows. Avoid catching `Error` as routine application control flow.

`throw` raises an exception instance. `throws` declares possible checked failures. Catch a specific failure where the code can recover meaningfully or translate it with added context. Keep the cause with `new RowException(row, message, cause)`. At the application boundary, map known failures to a stable nonzero status. Let unexpected defects remain visible. Avoid an empty catch or broad catch-and-continue block that marks a failed import successful.

## Cleanup and exception chaining

A `finally` block executes while leaving its associated try under ordinary control flow, but returning or throwing from it can obscure an earlier result. Prefer try-with-resources for `AutoCloseable` resources. Resources close in reverse declaration order. When the main operation fails and close also fails, the main failure remains primary and close failures are available through `getSuppressed()`. Catch the layer-specific failure at a boundary that understands it.

```mermaid
flowchart TD
  R[Read row] --> P[Parse integer]
  P -->|valid| V[Add value]
  P -->|invalid| C[RowException with cause]
  C --> B[Boundary reports failed import]
  R --> T[Try-with-resources closes reader]
```

The fixture checks valid rows, a chained parse error and propagated I/O failure. It passed three focused checks. To extend the Java evidence, create an AutoCloseable scratch resource that throws during close while the body throws a distinct exception, then verify the primary cause and suppressed failure. No resource exception is silently converted to success.

## Sources

[Java Language Specification, exceptions](https://docs.oracle.com/javase/specs/jls/se21/html/jls-11.html) · [Throwable API](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/lang/Throwable.html) · [AutoCloseable API](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/lang/AutoCloseable.html)

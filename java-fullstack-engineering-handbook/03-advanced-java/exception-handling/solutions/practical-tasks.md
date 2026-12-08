# Worked exception practice

1. Reading 12 and 18 produces immutable list [12, 18].
2. The malformed second line raises RowException with row 2 and NumberFormatException as cause.
3. Catch NumberFormatException only around parsing. Raise a row error with a separate range reason for out-of-bound values.
4. Propagate IOException or translate with path context for a caller that can select remediation.
5. A recording AutoCloseable must be closed exactly once on both successful read and parse failure.
6. Try-with-resources retains the body exception as primary and exposes close failure via getSuppressed().
7. A return in finally overrides the pending failure. Remove control flow from finally.
8. Catch IOException at the application boundary and return a documented nonzero status.
9. Catch narrow parser and I/O failures. Preserve unexpected runtime defects.
10. Assert failed import status and that no success result is returned after rejection.

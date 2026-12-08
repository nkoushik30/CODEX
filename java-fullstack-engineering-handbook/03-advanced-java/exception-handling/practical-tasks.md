# Java exception handling practice

Compile Java exercises at release 21 and compare with [solutions](solutions/practical-tasks.md).

1. Trace the synthetic reader's valid path and report accepted values.
2. Feed an invalid second integer and inspect row number and cause type.
3. Extend the reader to distinguish out-of-range values from malformed integers.
4. Write a checked exception for a missing required input file.
5. Add a try-with-resources reader that records its close call.
6. Cause both the body and close operation to throw, then inspect suppressed failures.
7. Show how a finally return changes a pending exception in a scratch program.
8. Propagate IOException to a boundary that maps it to an exit status.
9. Replace catch-all handling with specific parsing and I/O cases.
10. Verify an invalid row does not report an accepted import result.

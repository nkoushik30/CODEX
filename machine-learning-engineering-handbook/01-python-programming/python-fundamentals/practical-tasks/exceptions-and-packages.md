# Exceptions, files, modules and packages practice

Run from the Python fundamentals directory and use scratch data. Compare with [worked answers](../solutions/exceptions-and-packages.md).

1. **Classify three errors.** Identify syntax, validation, and I/O errors in a missing colon, a bool feature value, and a missing source file.
2. **Run the happy path.** Publish one record holding zero and one holding negative 1.25. Check exit status and re-read each output line.
3. **Test a late failure.** Stage an initial valid row followed by an invalid record. Begin with a known output and check both contents and temporary file cleanup.
4. **Inspect exception chaining.** Use malformed JSON after one valid line, catch only the domain error at the library boundary and print its row and cause type.
5. **Detect duplicate fields.** Compare ordinary JSON decoding and the package for a repeated value key.
6. **Exercise source decoding.** Add an invalid UTF-8 sequence to a source fixture. Verify failure class through the CLI and preservation of prior result.
7. **Check module entry.** Verify a plain package import emits nothing and compare it with `python -m feature_import` using no arguments.
8. **Reach both resource caps.** Test a decoded overlong row and then an input with 10,001 individually valid records.
9. **Guard input ownership.** Pass the same path through two spellings and, on a supporting system, a hard link. Compare errors and source bytes.
10. **Inject failed publication.** Patch `os.replace` with a simulated `OSError`. Check that validation occurred, the destination remains stable and staging is removed.
11. **Audit a broad handler.** Refactor a sketch that catches every `Exception` around load, transform, and publish. Assign expected failure classes and preserve unexpected errors.
12. **Publish a producer contract.** Write the file encoding, duplicate key, feature value and invocation rules. Add a consumer acceptance case and a precise statement of the filesystem guarantees.

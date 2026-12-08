# TypeScript for Full Stack Applications practical task solutions

1. **Expected approach:** Accept unknown and validate the value before domain use.
2. **Expected approach:** Use a discriminated union tagged by status and exhaustive handling.
3. **Expected approach:** Fix boundary types and handle absence explicitly instead of blanket assertions.
4. **Expected approach:** Preserve item type through a generic readonly collection plus page metadata.
5. **Expected approach:** Check object shape, discriminant and variant fields before narrowing.
6. **Expected approach:** A type assertion affects compiler belief only; it validates no runtime data.
7. **Expected approach:** Check for null and report/fallback when the required node is missing.
8. **Expected approach:** Validate required contract and intentionally ignore or reject unknown properties.
9. **Expected approach:** Use readonly in interfaces but document that it is compile-time and possibly shallow.
10. **Expected approach:** Add a never assertion after all union variants and compile with strict settings.
11. **Expected approach:** Run compiler no-emit check independently from bundler and runtime tests.
12. **Expected approach:** It demonstrates static narrowing and page bounds, not runtime API validation or authorization.

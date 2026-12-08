# TypeScript for Full Stack Applications interview questions and answers

1. **Question:** What does TypeScript erase?
   **Answer:** Most type annotations and type-level constructs; runtime JavaScript remains.

2. **Question:** What is structural typing?
   **Answer:** Compatibility based on required member shape rather than declared nominal identity.

3. **Question:** Why use unknown instead of any?
   **Answer:** Unknown requires validation/narrowing; any disables checks.

4. **Question:** Does a type assertion validate input?
   **Answer:** No, it only changes the checker’s view.

5. **Question:** What is a discriminated union?
   **Answer:** A union whose variants share a literal tag for reliable narrowing.

6. **Question:** What does strictNullChecks do?
   **Answer:** Makes null and undefined explicit types that must be handled.

7. **Question:** What does never mean?
   **Answer:** An impossible value, useful for exhaustive checks.

8. **Question:** What is a type guard?
   **Answer:** A runtime check that narrows a value’s static type.

9. **Question:** What is a generic constraint?
   **Answer:** A requirement that a type parameter expose selected capabilities.

10. **Question:** Does readonly freeze an object?
   **Answer:** No; it is a compile-time restriction and may be shallow.

11. **Question:** What is a mapped type?
   **Answer:** A transformation over properties of an existing type.

12. **Question:** What does `satisfies` do?
   **Answer:** Checks compatibility while preserving a specific inferred type.

13. **Question:** Why separate typecheck and transpilation?
   **Answer:** A bundler may emit code without enforcing the project type contract.

14. **Question:** When use an interface?
   **Answer:** For object contracts that benefit from extension under team convention.

15. **Question:** When use a union alias?
   **Answer:** To represent alternatives or compose object states.

16. **Question:** What does a non-null assertion add at runtime?
   **Answer:** Nothing.

17. **Question:** How handle external API data?
   **Answer:** Accept unknown, validate and map to domain types.

18. **Question:** Why use noUncheckedIndexedAccess?
   **Answer:** Potentially missing indexed values become visible to the type system.

19. **Question:** Does TypeScript guarantee authorization?
   **Answer:** No; trusted server code must enforce it.

20. **Question:** Why use a type predicate?
   **Answer:** It connects a runtime check to a narrowed type.

21. **Question:** What is excess property checking?
   **Answer:** A contextual check that can flag extra keys on fresh object literals.

22. **Question:** What does module resolution control?
   **Answer:** How imports map to source/output modules.

23. **Question:** Can TypeScript prevent all invalid states?
   **Answer:** No; runtime data, casts, mutation and environment behavior remain.

24. **Question:** Why test runtime and types separately?
   **Answer:** Static contracts and executed behavior catch different failures.

25. **Question:** What should CI compile against?
   **Answer:** The same strict tsconfig and module settings as the application.

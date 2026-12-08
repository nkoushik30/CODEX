# Generics assessment key

1. Compile-time type safety and reusable APIs with fewer casts.
2. A named placeholder selected by parameterized use.
3. `T extends Number` restricts T and exposes Number operations.
4. No; invariance prevents inserting an incompatible Number through an alias.
5. They are covariant for compatibility; runtime store checks can throw `ArrayStoreException`.
6. Read Object, remove existing elements, clear, and add null; do not add an arbitrary typed value.
7. Read from producer `extends`; write to consumer `super`.
8. `<T> void copy(List<? extends T> src, List<? super T> dst)`.
9. Only null as a value; the exact element subtype is unknown.
10. Object; the list can safely accept Integer.
11. A class declares parameters for instances; a method can independently declare parameters at invocation.
12. Compiler chooses type arguments from constraints; it cannot violate bounds or make incompatible arguments safe.
13. They bypass parameter checks and can defer type failures to runtime.
14. Type variables are compiled to bound/Object representations with casts/bridges where needed.
15. No runtime constructor for unknown T is available.
16. Arrays reify component types but generic arguments erase, making stores unsound.
17. Only that the value is a List of some element type; it says nothing about element contents.
18. A parameterized reference observes a value of an incompatible element type.
19. One static member is shared by all parameterizations.
20. It preserves polymorphic overriding after erasure changes the JVM-level signature.
21. T can be compared with itself or a supertype defining Comparable.
22. A wildcard capture is treated as a fresh hidden type in a helper's local reasoning.
23. The represented raw class, not nested generic arguments.
24. Distinct type arguments may erase to the same JVM signature.
25. When the API both reads and writes the same exact T or variance adds no caller benefit.
26. Iterate as Object, validate, convert to a fresh typed collection, and report invalid records.
27. Compile representative assignments and a deliberate compile-fail case; also run runtime contract tests.
28. It can create a value that violates the declared element type and fail later far from the cast.
29. Compile supported source clients and run binary compatibility tooling against the released artifact.
30. Evidence is a reproducible Java 21 compile and assertion run; for public API claims add source and binary client checks. A local fixture alone is not production compatibility evidence.

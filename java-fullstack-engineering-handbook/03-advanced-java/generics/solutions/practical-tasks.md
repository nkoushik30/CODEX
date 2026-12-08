# Generics practical task answers

1. `record Pair<L,R>(L left, R right) {}` preserves each side's independent type.
2. Return `T` from a non-empty `List<T>`; use `Optional<T>` or a documented exception for empty input.
3. A Number bound permits `doubleValue`; it does not promise numeric precision or prevent overflow.
4. `static <T> void copy(List<? extends T> src, List<? super T> dst)` expresses the read/write directions.
5. Allowing the assignment would let a `Double` enter a `List<Integer>` through the Number alias.
6. Arrays allow subtype assignment but check each store at runtime; a typed collection rejects incompatible additions at compile time.
7. `static <T extends Comparable<? super T>> T min(...)` accepts values comparable to a supertype; test empty behavior too.
8. `var xs = new ArrayList<String>()` uses diamond inference; a method target can infer T from both arguments, subject to bounds.
9. A raw assignment removes static element checking and triggers unchecked diagnostics. Use `List<?>` for unknown typed content or validate and convert at the legacy boundary.
10. Erasure replaces the type parameter by its first bound; bridge methods preserve overriding after erased signatures are compared. `javap` output depends on compiler and declaration.
11. Generic arguments are erased, so runtime can test `List<?>` but cannot test the String argument. Validate each element when decoding external data.
12. `Class<T>.cast(value)` checks the represented raw class. It cannot inspect nested generic arguments; a type token plus explicit validation is needed for that.

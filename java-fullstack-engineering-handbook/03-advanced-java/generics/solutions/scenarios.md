# Generics scenario solutions

## GEN-01
Use `record Page<T>(List<T> items, String cursor, boolean hasMore)` with a defensive immutable copy and `<R> Page<R> map(Function<? super T,? extends R>)`. Keep cursor semantics separate from entity type. Test empty and mapped pages.

## GEN-02
Use a typed registration method with `Class<E>` and `Handler<? super E>`; a dispatch implementation may require one localized cast because the heterogeneous map erases relationships. Encapsulate and document its proof, or use a visitor/sealed event hierarchy where feasible. Class tokens only check raw runtime classes.

## GEN-03
Iterate as `Object`, validate each element's runtime class, and construct a fresh `List<T>`. Choose fail-fast rejection or an explicit result containing invalid records; do not silently cast. Log counts and safe identifiers, not sensitive payloads.

## GEN-04
Both signatures erase to `List`, so erasure usually remains the same JVM descriptor, but source-level overload/name clashes and behavioral contract changes still matter. Recompile source consumers and run binary compatibility checks for the actual published artifact.

## GEN-05
First preserve a minimal compile-fail example. Supply explicit `<T>` only if the type contract is genuinely ambiguous; otherwise simplify overloads and avoid unrelated generic parameters. Assert inferred return types via assignments in compile-time tests.

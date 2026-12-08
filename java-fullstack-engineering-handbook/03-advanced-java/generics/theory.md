# Java generics: type-safe reusable APIs

Generics let classes, interfaces and methods parameterize types while preserving compile-time checks. They eliminate many casts at call sites and make APIs state which values are accepted and returned. Compile examples with Java 21 using `./verify.sh`. This chapter covers type parameters, bounds, wildcards, inference, invariance, erasure, restrictions and API design; it does not replace the Java Language Specification.

## Type parameters and inference

`List<String>` says the list's elements are strings. A generic declaration such as `record Box<T>(T value) {}` introduces `T`; clients use `new Box<>("x")` and let the compiler infer the diamond type. A method can declare its own parameter: `<T> T first(List<T> values)`. Inference uses invocation arguments and target context, but it cannot make incompatible types safe. Raw types such as `List values` bypass checks and produce unchecked warnings; isolate legacy boundaries and validate inputs rather than spreading raw types.

Generic types are invariant: `List<Integer>` is not a subtype of `List<Number>`, because otherwise adding a `Double` through the latter reference would corrupt the former. Arrays are covariant (`Integer[]` is a `Number[]`) and therefore use runtime store checks, which can throw `ArrayStoreException`. Prefer generic collections for typed APIs.

## Bounds, wildcards and PECS

`<T extends Number>` constrains a type parameter and enables Number operations. Multiple bounds use `&`, with a class bound first. A wildcard describes an unknown type: `List<?>` can safely be read as `Object`, but cannot accept a non-null specific value. `? extends T` is a producer of T: read T values, avoid adding them. `? super T` is a consumer of T: add T values, read only Object. This producer-extends/consumer-super rule helps APIs accept useful subtypes without weakening their type guarantees.

For example, `copy(List<? extends T> source, List<? super T> target)` reads from the source and writes to the destination. Capture conversion lets a helper operate consistently on an unknown wildcard type. Do not add wildcards mechanically: invariant `List<T>` is often clearest when both reading and writing the same T are required.

## Erasure and limitations

Java implements generics mostly through erasure: type variables are replaced by bounds (or Object), with compiler-inserted casts and bridge methods where needed. Consequently, `new T()`, `new List<String>[n]`, `instanceof List<String>`, and overloads that erase to the same signature are illegal. Runtime checks can ask `instanceof List<?>`, not recover the parameterized element type. Use a `Class<T>`, factory, or explicit type token when runtime type information is part of the contract. Static members cannot use a class's type parameter because one static field is shared by all instantiations.

Unchecked casts deserve a narrow, documented proof. Prefer `List.copyOf`, immutable values, bounded interfaces and type-safe factories. Do not claim that a generic signature validates untrusted serialized or reflective input at runtime.

## Worked implementation and review checklist

The lab implements an immutable `Box<T>`, a `first` helper, a bounded numeric sum and a PECS copy. Its checks include empty input and read/write variance. Review an API by asking: what type owns the parameter; which values can flow in and out; is the bound necessary; can callers infer the type; does erasure create collisions; and is any unchecked operation locally justified? Run `./verify.sh` to compile with `-Xlint:all -Werror` and execute assertions. This validates the fixture, not binary compatibility for an arbitrary library.

References: [Java Language Specification, type parameters](https://docs.oracle.com/javase/specs/jls/se21/html/jls-4.html), [JLS type erasure](https://docs.oracle.com/javase/specs/jls/se21/html/jls-4.html#jls-4.6), [Java tutorials, generics](https://docs.oracle.com/javase/tutorial/java/generics/).

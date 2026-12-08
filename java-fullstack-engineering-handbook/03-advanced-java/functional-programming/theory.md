# Functional programming in Java

Java supports functional-style composition alongside object-oriented design. Lambdas and method references implement functional interfaces; Streams express a data-processing pipeline; collectors materialize results. Prefer this style when it makes transformations and side-effect boundaries clearer, and use ordinary loops when control flow, resource management or debugging is clearer there. This Java 21 chapter covers behavior parameters, capture, stream stages, collectors, Optional, parallelism and common pitfalls.

## Lambdas and functional interfaces

A functional interface has one abstract method (default and static methods do not count). `Predicate<T>`, `Function<T,R>`, `Consumer<T>`, `Supplier<T>` and `UnaryOperator<T>` cover common shapes. A lambda such as `x -> x * 2` supplies behavior where a compatible target type is known. A method reference is shorthand when an existing method has a compatible signature. `@FunctionalInterface` asks the compiler to enforce the intended shape. Checked exceptions do not disappear inside a lambda; adapt them explicitly or keep the boundary outside the pipeline.

Captured local variables must be final or effectively final. This does not make a referenced mutable object immutable or thread-safe. Prefer pure functions without externally visible mutation; where side effects are required, make ownership and ordering explicit. A lambda closing over request or transaction state must not outlive that scope.

## Streams: source, intermediate operations, terminal operations

A stream pipeline has a source, zero or more intermediate operations such as `filter`, `map`, `flatMap`, `sorted` and `distinct`, and a terminal operation such as `toList`, `collect`, `reduce`, `count` or `forEach`. Intermediate operations are lazy. A stream is single-use. `map` transforms one element; `flatMap` maps to streams and flattens them. `peek` is primarily diagnostic and should not carry required application side effects. Avoid modifying the source while traversing it.

Use `reduce` for associative combination into one value; use collectors for structured mutable reduction. `groupingBy` and `toMap` need collision policies when keys repeat. `Collectors.toList` does not promise a particular implementation or mutability contract. In Java 16+, `Stream.toList()` returns an unmodifiable list. Preserve deterministic ordering intentionally, and do not depend on HashMap iteration order.

## Optional and parallel streams

Optional represents a possibly absent return value, not a universal replacement for nullable fields, parameters or collections. Use `map`, `flatMap`, `orElseGet` and explicit fallback semantics. `orElse` evaluates its fallback eagerly. Avoid `Optional.get` without a presence proof and avoid nested Optional wrappers.

Parallel streams split work and combine results, but introduce scheduling, ordering, shared-pool contention and overhead. They are not automatically faster. Stateful lambdas and shared mutable accumulation are common bugs. Parallel reduction requires associative and compatible combiners. Benchmark realistic workloads and thread-pool interactions before choosing parallel execution. Do not perform blocking I/O in the common pool without an explicit capacity strategy.

## Worked example and validation

The fixture selects active orders, computes normalized customer totals with a collector, and returns a stable sorted snapshot. It checks empty input, duplicate customers and immutability of the produced list. Run `./verify.sh` using Java 21. The local cases validate the fixture contract, not stream performance. For performance use JMH with representative data, warm-up, forks and allocation profiling; for concurrency test observable outcomes under contention. [Java Stream API](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/util/stream/package-summary.html) · [JLS lambdas](https://docs.oracle.com/javase/specs/jls/se21/html/jls-15.html#jls-15.27) · [Java functional interfaces](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/util/function/package-summary.html).

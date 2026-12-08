# Generics scenarios

For each case, state invariants, compile a small fixture and describe the compatibility impact. See [reference solutions](solutions/scenarios.md).

## GEN-01 · Typed page API
A service returns pages of users or invoices. Design a reusable page wrapper and map function that preserves the item type and metadata. Verify callers cannot mix entity types.

## GEN-02 · Plugin registry
A registry maps event classes to handlers. Model the class-to-handler relation without unchecked casts leaking to callers. Explain limitations of erased type arguments and how runtime class tokens constrain the design.

## GEN-03 · Legacy raw integration
A raw `List` from a legacy library contains malformed values. Define the narrow validation/conversion boundary and behavior for rejected elements. Do not claim a cast validates contents.

## GEN-04 · Generic method evolution
A published method changes from `List<T>` to `List<? extends T>`. Assess source usability, erasure and binary compatibility. Identify what needs compilation against supported client versions.

## GEN-05 · Inference failure
A fluent builder has chained generic methods and javac infers an overly broad type or reports ambiguity. Reduce the example and compare explicit type witnesses, target typing and a simpler API.

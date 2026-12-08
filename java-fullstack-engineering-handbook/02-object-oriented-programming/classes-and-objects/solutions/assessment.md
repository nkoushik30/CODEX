# Java classes and objects assessment answer key

Compare answers with the [assessment](../assessment.md). Give equivalent answers credit when the reasoning and assumptions are sound.

## Concepts

1. A class defines fields, methods, constructors and contract. An object is an instance with particular state and identity.
2. It lets operations govern representation and state transitions at the class boundary.
3. SKU, zone and quantity.
4. 0 ≤ quantity ≤ 10,000.
5. The field values at observation time, detached from later lot mutations for the integer and string representation.
6. The compiler may supply a default constructor in the absence of declarations. A declared no-arg constructor is programmer-supplied.
7. Static class association makes the rule shared for the loaded class. Every instance holds its own instance fields.
8. They are available within the constructor scope and can shadow a like-named field, which can be qualified with `this`.
9. Construction and other mutations can produce invalid state unless each path maintains the invariant.
10. When a Java 21 constructor omits an explicit invocation, superclass construction begins with an implicit accessible no-argument call where applicable.
11. No. Constructor selection and chaining use declarations and signatures, independent of virtual method overriding.
12. Its constructor can pass `this` to a callback, registry or thread before initialization completes.
13. Only if the references identify the same receiver, because the lot retains Object equality.
14. The declaring class/nest controls access under Java rules, letting owned behavior govern transitions.
15. A caller can handle business denial such as low stock, while malformed input needs correction or explicit rejection.

## Output prediction

16. 0 via constructor delegation.
17. 4 because b is a separate receiver.
18. False and quantity 2.
19. before holds 2. A newly obtained snapshot holds 7.
20. Base constructor body, child instance block, child constructor body.

## Diagnosis

21. It assigns the parameter and leaves the blank final field unassigned. Use `this.sku = sku` on all normal exits.
22. A large positive int can produce a wrapped negative sum. Check against remaining capacity first.
23. The base now has no implicit no-arg constructor. Select the intended accessible base constructor explicitly.
24. Reference assignment may have aliased one receiver. Add a second explicit construction or adopt immutable snapshot values.
25. Final prevents rebinding the reference. The inner object can still be mutable or shared, so isolate the owner and project values.

## Design scenarios

26. Define the nonnegative contract, identify callers and data, validate on entry, convert or reject legacy records through a deliberate migration, and test both paths.
27. An immutable snapshot with required identity, values and captured time or version at approval. Pass it across boundaries instead of a live lot.
28. Use a transactional owner such as a database with compare/update under a constraint, stable request identity, retry semantics and audit of accepted and denied actions.
29. Define distinct outputs for permitted denial and malformed requests, preserve the quantity for both, and demonstrate states with exact tests.
30. Construct validated configuration via explicit startup, pass its values to the class, and make failures observable and retryable before publishing the usable instance.

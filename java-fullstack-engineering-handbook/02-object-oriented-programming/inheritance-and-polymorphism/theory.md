# Inheritance, overriding and polymorphism in Java

Start with [classes and objects](../classes-and-objects/theory.md). This chapter teaches where a subclass relationship is appropriate, which method a call selects, and how to verify a common contract across implementations. Use Java 21. The [routing fixture](examples/src/handbook/routing/RoutingLab.java) uses a carrier service hierarchy and illustrative whole credits.

## Model a valid subtype

A class extends one direct superclass. It can receive accessible behavior from that superclass and add or override members subject to the language rules. Every candidate subtype must preserve what existing base-type callers can rely on. Document valid arguments, guarantees on success, side effects and failure semantics before deciding to extend a class. In the example any valid Shipment can receive a nonnegative quote. ColdChainPolicy adds a service fee while keeping the accepted shipment set and return semantics. A new policy that fails on every third valid request would violate the documented contract even if it compiles.

```mermaid
classDiagram
    StandardPolicy <|-- ColdChainPolicy
    ColdChainPolicy <|-- UrgentColdChainPolicy
    StandardPolicy <|-- LockerPolicy
    Shipment <|-- ChilledShipment
    StandardPolicy ..> Shipment
```

**Single inheritance** describes one class extending one superclass, such as ColdChainPolicy extending StandardPolicy. **Multilevel inheritance** describes a chain, such as UrgentColdChainPolicy extending ColdChainPolicy and indirectly StandardPolicy. **Hierarchical inheritance** describes siblings such as LockerPolicy and ColdChainPolicy sharing a base. Java classes cannot extend multiple classes. A class can implement multiple interfaces and an interface can extend multiple interfaces. A later chapter will develop default-method conflict resolution and interface design. Prefer shallow policies when fee rules evolve independently. A service can instead hold a quote provider and compose steps for currency conversion, surcharges and validation without coupling their lifecycles.

This lab uses nested classes without an enclosing receiver so it can be read as one source file. A new ColdChainPolicy instance has one object identity with behavior inherited from StandardPolicy. A reference declared StandardPolicy can refer to this object. The reference does not contain a second StandardPolicy object. Use this logical source model to reason about state. Allocation details, field layout and JVM optimizations depend on the runtime.

## Method signatures and method bodies

Overloading declares methods with the same name and different parameter lists. The compiler selects an applicable, most-specific declaration from methods reachable through the compile-time types, taking conversions, generic inference where applicable and Java's applicability rules into account. Changing only the return type cannot define another overload. The simplest illustration is `explain(Shipment)` and `explain(ChilledShipment)`. In everyday code, a cast to a broader type can change overload resolution even though the referred object remains the same. Overloading is also sometimes called compile-time polymorphism.

Overriding supplies a compatible instance implementation in a subtype. Preserve the parameter signature, choose the same or covariantly narrower reference return type, keep access at least as broad and respect the checked-exception rules. Use `@Override` to catch misspellings or accidentally treating a parameter subtype as an override. Java dispatch chooses the overriding method body according to the receiver's runtime class after the compiler has chosen the signature. The call can inherit a body from a superclass if the receiver type does not override that signature. Runtime selection of overridable instance behavior is dynamic dispatch.

A static method is class-associated and can be hidden by a new class declaration. Qualify the intended declaring class explicitly. Fields are selected according to the accessible declarations and compile-time types and may also be hidden. Private superclass methods are independent of similarly named methods in a subclass and final methods cannot be overridden. A call to `super.quote(shipment)` explicitly uses the superclass method implementation in this chain. It still acts on the current receiver. If that method invokes a different overridable instance method, normal dynamic dispatch may apply to the inner call. Avoid relying on mutable representation or overridable methods during construction. [OpenJDK method handle dispatch](https://github.com/openjdk/jdk21u/blob/master/src/java.base/share/classes/java/lang/invoke/MethodHandle.java) · [OpenJDK overload resolution](https://github.com/openjdk/jdk21u/blob/master/src/jdk.compiler/share/classes/com/sun/tools/javac/comp/Resolve.java)

## Work a routing example

Assume `ChilledShipment chilled = new ChilledShipment(1_500)`, `Shipment general = chilled`, and `StandardPolicy policy = new ColdChainPolicy()`. Both shipment variables refer to the same object. For 1,500 g, the base quote is four credits plus two rounded-up kilograms, giving six. ColdChainPolicy calls the base implementation and adds eight.

| Call | Chosen signature | Runtime method body | Result |
|---|---|---|---|
| `policy.quote(general)` | `quote(Shipment)` | ColdChainPolicy | 14 |
| `policy.quote(chilled)` | `quote(Shipment)` | ColdChainPolicy | 14 |
| `policy.explain(general)` | `explain(Shipment)` | ColdChainPolicy | cold-chain shipment |
| `policy.explain(chilled)` | `explain(ChilledShipment)` | inherited StandardPolicy overload | standard chilled shipment |
| `policy.explain((Shipment) chilled)` | `explain(Shipment)` | ColdChainPolicy | cold-chain shipment |

The last outputs are intentionally surprising for instruction. In a service, a diagnostic can use distinct names or one method that reports the chosen policy clearly. Document whether argument type or argument value controls behavior. If behavior genuinely depends on two runtime types, model that dependency explicitly. Adding overloads can make a source call ambiguous or change selection when a caller recompiles. Compare a small public interface and verify a compatibility migration before changing a widely reused family.

```text
compile: call syntax + accessible signatures + static argument types -> signature
execute: selected instance signature + receiver's runtime class -> body
```

Contract tests through `StandardPolicy` should apply to every candidate policy. Then add subtype-specific assertions such as exact fees. For a 1,500 g shipment, the multilevel urgent policy adds five after the cold-chain fee and returns nineteen. LockerPolicy subtracts two from the base and returns four. The verifier compiles with Java 21 and checks nine targeted assertions plus 6,316 bounded calls under the nonnegative contract. This fixture exercises local dispatch and arithmetic. Currency precision, rate effective times and service eligibility would need separate production rules.

From this directory run `./verify.sh`. Then compare your dispatch predictions with the exact output. Review the constructor and method ordering against the language release for production code that targets a different Java version.

## Research evidence

Checked on 2026-12-08 against [OpenJDK method handles and virtual dispatch](https://github.com/openjdk/jdk21u/blob/master/src/java.base/share/classes/java/lang/invoke/MethodHandle.java) and [Java 21 compiler method resolution](https://github.com/openjdk/jdk21u/blob/master/src/jdk.compiler/share/classes/com/sun/tools/javac/comp/Resolve.java). Executed the example on JDK 21. The compiler and run provide evidence for the listed source cases.

# Abstraction, interfaces and composition in Java

This chapter completes selected OOP contracts after [classes and objects](../classes-and-objects/theory.md) and [inheritance](../inheritance-and-polymorphism/theory.md). A payment gateway adapter demonstrates interfaces, abstract classes, static and default interface methods, functional interfaces, multiple interface inheritance, sealed results, records, nested declarations and dependency injection. Run it on Java 21 with `./verify.sh`.

## Expose a contract at the boundary

The `PaymentGateway` interface declares one operation, `charge(PaymentRequest)`. Its clients depend on behavior and immutable input/output values rather than the provider implementation. `PaymentRequest` validates reference grammar and a one-to-ten-million-cent amount in its compact record constructor. A `PaymentGateway` reference can hold the `LocalGateway` instance. The variable does not create another payment object. This logical reference relation describes the source contract without claiming a physical memory layout.

`PaymentGateway.validated` is a static interface method. It composes a gateway with reference-consistency validation before returning a new implementation. The default `describe` method gives implementers a useful shared behavior. Interface static methods belong to the declaring interface and are called with its name. Default methods are inherited instance behaviors and can be overridden. A class method with a compatible signature takes precedence in the class hierarchy. Conflicting unrelated defaults require an explicit implementation that chooses or combines the behavior. Keep defaults cohesive and stable because adding them can change what an existing class inherits.

A functional interface has one abstract method. `PaymentGateway` has exactly one, so it can be implemented with a lambda. Its default and static methods do not add abstract requirements. `@FunctionalInterface` asks the compiler to enforce the intent. Use the interface type where a named contract and substitutions matter. A lambda or method reference works well for a small stateless operation, but cannot supply explanatory lifecycle or state on its own.

## Share lifecycle selectively

`RecordingGateway` is abstract because it implements the public operation while requiring each provider to decide `approves`. It owns a call counter and provider label. The public operation is final so a provider cannot accidentally skip input validation, count changes or result construction. The protected hook makes the intended point of variation explicit. An abstract class is useful when a group needs common state or guarded lifecycle. It consumes Java's single class-extension slot, so use it when the shared implementation has real ownership rather than only to group names.

Classes can implement multiple interfaces. `Result` is sealed and permits two record cases, `Accepted` and `Declined`. The caller uses type checks or a switch to handle the defined outcome family. Sealed types constrain direct implementers and make the domain alternatives visible. Records provide value oriented carriers with generated accessors and value methods. Record components should themselves be immutable or defensively owned when the domain requires deep immutability. `Receipt` contains strings, so this example's selected values are immutable.

```mermaid
classDiagram
    class PaymentGateway {
      <<interface>>
      +charge(request) Result
      +describe(request) String
      +validated(gateway) PaymentGateway
    }
    class RecordingGateway {
      <<abstract>>
      +charge(request) final Result
      #approves(request) boolean
    }
    class LocalGateway
    class PaymentRequest {
      <<record>>
      +reference String
      +cents long
    }
    PaymentGateway <|.. RecordingGateway
    RecordingGateway <|-- LocalGateway
    PaymentGateway ..> PaymentRequest
    PaymentGateway ..> Result
```

## Inject and verify the boundary

A caller can receive `PaymentGateway` through a constructor, then submit a request and inspect `Result`. The example uses a deterministic fake provider so the result can be reproduced. A real deployment would implement timeout, idempotency, authentication, currency, reconciliation, privacy and durable retry rules under an explicit provider contract. No live payment is made here. Do not infer money movement from a local Accepted result.

Association means one object knows another for some interaction. Aggregation is sometimes used for a whole that refers to separately owned parts. Composition describes a stronger ownership lifecycle in which the whole creates or controls its parts. In implementation reviews, state the concrete lifecycle, ownership, cardinality and replacement rules instead of relying only on labels. The validation wrapper holds a gateway collaborator while the caller owns the wrapper. This is dependency injection and composition. `LocalGateway` does not need to inherit a provider SDK class to satisfy the service contract.

From this directory run `./verify.sh`. It compiles with `--release 21 -Xlint:all -Werror` and checks an accepted charge, policy decline, call count, default method, inconsistent provider result and rejected invalid request. The implementation is a local demonstration and carries no security, transaction or provider integration guarantees.

## Sources

Checked 2026-12-08 against Java 21 language level and executed fixtures with the available JDK 21 compiler. See the [OpenJDK resolution implementation](https://github.com/openjdk/jdk21u/blob/master/src/jdk.compiler/share/classes/com/sun/tools/javac/comp/Resolve.java) for compiler method resolution. Language implementation is not a substitute for a payment provider contract.

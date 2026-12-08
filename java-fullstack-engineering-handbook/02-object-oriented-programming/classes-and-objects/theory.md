# Java classes, objects, construction and encapsulation

**Prerequisites:** Java methods, references, types and package declarations. **Outcome:** design an object that owns one invariant, explain where static and instance state live at the language level, trace constructor chaining on Java 21, and produce tests for validity, aliases and object lifecycles. This chapter covers the class and construction foundations of Phase 2. Overriding, abstract classes, interface contracts, object relationships and design principles have their own syllabus topics.

## From procedural steps to object behavior

A procedural inventory script might carry `sku`, `zone` and `quantity` as local variables and run several functions that accept and return those values. This works when state is small and transitions are simple. As more callers can add stock, take stock and read history, the responsibility for checking a valid count can spread across the application. A class binds related behavior and state under one contract. Create a `StockLot` to control how the quantity changes. Keep serialization, storage and orchestration at separate boundaries when they have different contracts. Pure procedural functions remain reasonable for small computations. Object orientation does not require making an object for every local variable or mixing every feature into one large domain class.

A class describes fields, methods and constructors, and an object is a particular instance with its own identity and field values. Two objects can have equal field values while mutations on one do not affect the other. A second variable assigned the same reference is an alias rather than a second object. Given `var later = first`, `later.add(2)` updates the object reachable through `first`. With `new StockLot("A", "B", 0)` in each statement there are two distinct lots. Be explicit about domain identity versus object identity. The fixture has SKU and zone fields. It does not override `equals` on `StockLot`, so two allocated lots are not equal merely because their labels and counts match. `Snapshot` is a record of immutable values, and its value equality supports clear assertions about behavior instead of forcing mutable lots to mean the same thing.

```mermaid
flowchart LR
    F[first reference] --> O[StockLot object: BK-1, A1, quantity 4]
    A[alias reference] --> O
    O --> S[Snapshot values: BK-1, A1, quantity 4]
    N[second new lot reference] --> P[StockLot object: BK-1, A2, quantity 0]
```

At the source level, a local holds a value, which may be an object reference, and instance fields belong to the receiver. Static fields are class-associated and are not multiplied by the number of objects. JDK implementations can choose the storage layout and optimize allocation where that preserves observable behavior; the diagram describes reachability and ownership, not a physical stack/heap proof. A field value that holds a reference can point to another object. A `final` reference prohibits reassignment but does not make its referent recursively immutable. This lesson's snapshot fields are integers and strings, which makes the returned state a detached value for these purposes.

## Specify a class invariant and protect transitions

An invariant is a condition that holds for every valid observable object state. For `StockLot`, the SKU and zone have a bounded grammar, and `0 <= quantity <= MAX_UNITS`. Validate at construction; maintain in every public mutation. `add(units)` first rejects a nonpositive quantity and checks `units > MAX_UNITS - quantity` before addition. That ordering avoids an overflowing `quantity + units` comparison. `take(units)` first rejects invalid arguments; insufficient valid requests return false without mutation. A failure that reflects business state is distinct from a malformed action. Use one clear policy for return values and exceptions. Constructor validation and private fields let callers use the object without memorizing every numeric proof.

| Member | Purpose | Contract to test |
|---|---|---|
| `private final String sku` | Stable declared identity component | Set by successful construction and never rebound. |
| `private int quantity` | Controlled mutable instance state | No negative or over-capacity observable value. |
| `public static final int MAX_UNITS` | Class rule constant | Same rule for every lot in this demonstration. |
| `public StockLot(String,String)` | Convenience constructor | Delegates to validated initialization with zero units. |
| `public boolean take(int)` | Guarded domain transition | True iff a valid request is satisfied. False leaves original count. |
| `public Snapshot snapshot()` | Read value for another boundary | Prior returned scalar data stays unchanged when lot mutates. |

Encapsulation is about hiding representation and protecting behavior, not mechanically writing one getter and setter for every field. A public `setQuantity` could preserve a range yet let callers bypass reservation reasons, auditing or ownership in a larger inventory system. Prefer domain operations named for their effects, and expose only the values other parts need. Access levels enforce Java-language visibility, not authentication, security role or cross-process authorization. `public` is accessible through the visible type; package access has no modifier and limits normal source access to the package. `protected` includes package access and grants specific subclass access, with rules on qualifying references across packages. `private` confines access as defined by the declaring class/nest context; it is not a data secrecy or process isolation mechanism. Top-level types in ordinary Java files are typically public or package-private. Choose the smallest API that allows testable collaboration. Test public contracts instead of using reflection to mutate private state.

## Constructors, `this` and `super`

A constructor has the class name and no result type. `void StockLot(...)` would be a method, not a constructor. A class receives a default constructor only where the language rules call for one when no constructor is declared. Adding your own constructor normally removes reliance on that generated no-arg option. Constructor overloads differ by parameter lists and are selected through ordinary applicability rules. In this Java 21 source level, an explicit `this(...)` or `super(...)` constructor invocation must come first when used, with restrictions on what the pre-initialization invocation can reference. If no constructor invocation is provided, the compiler can insert an accessible no-argument superclass invocation according to the language rules. Constructors aren't inherited instance methods and aren't dynamically overridden. If the superclass has no accessible no-arg constructor, explicitly use the correct `super(...)`. Cyclic `this` constructor delegation is rejected. Later Java releases can have different constructor-body rules, so use the declared `--release 21` in the lab.

Distinguish `this` as the current receiver from `this(...)` as constructor delegation. `this.sku = sku` assigns the field rather than merely reassigning the local parameter. `super(...)` selects a superclass constructor, and `super.member` can access a superclass implementation subject to normal visibility rules. Keep construction side effects small and avoid publishing `this` to callbacks, registries or threads before initialization completes. Avoid calling overridable methods from a constructor. Dynamic dispatch can reach a subclass whose fields still contain default values. Fail validation with an exception before exposing the object. In the demo, separate validation and later visible results make the tested contract easy to reason about.

## Initialization belongs to two lifecycles

Class loading, linking and initialization are related but different runtime steps. In this example, first active use via `new Child()` triggers the relevant class initialization, including superclass initialization first. Static field initializers and static blocks execute according to their declaration order within a class when its initialization occurs. A compile-time constant used by another class can be inlined without triggering initialization of its declaring class. A field initialized by a method call is not a constant expression even if `static final`. A new object receives default initial field values before the applicable superclass constructor chain and other initialization actions complete. For the simple constructors used here, the base instance field initializer and block run before the base constructor body, then the child field initializer and block run before the child constructor body. A delegating `this(...)` path runs that level's initializers once, with the delegating body's statements after the target constructor returns. Do not infer field access from an uninitialized subclass's callback.

```text
first construction
base.static.field, base.static.block
child.static.field, child.static.block
base.instance.field, base.instance.block, base.constructor
child.instance.field, child.instance.block, child.constructor.first
child.delegating.body
second construction
base and child instance stages again, with no static stages
```

[InitializationTrace.java](examples/src/handbook/objects/InitializationTrace.java) emits each stage on a separate line, and `verify.sh` checks that exact sequence. The second construction receives its own instance initialization while the same classes are already initialized for that loader. Static state can be different under another independent class loader or process. Never assume static means fleet-wide singleton or durable persistence. Keep static setup free of network and configuration work when it can be done explicitly with observable startup and cleanup semantics.

## Evidence and limitations

Run `./verify.sh`. It compiles source and checks with JDK 21, runs [StockLotChecks](tests/handbook/objects/StockLotChecks.java), verifies the initializer trace and prints `accepted=true old=4 first=1 second=2`. The old snapshot still shows four; separate lots aren't aliased. A deterministic reference sequence exercises adds, withdrawals and refusal on capacity/quantity boundaries. The class explicitly models a single-threaded owner. `private` and `final` do not make its mutable state safe under simultaneous mutation. Real stock operations across requests need a separate concurrency and persistence design, such as database constraints, scoped operation identity and transactions. Avoid estimating production throughput from this check.

Use the [guided practice](practical-tasks.md) and [scenarios](scenarios.md) to inspect constructor failures, copy boundaries and initialization behavior.

## Sources

Verified on 2026-12-08 using [OpenJDK Object](https://github.com/openjdk/jdk21u/blob/master/src/java.base/share/classes/java/lang/Object.java), [Class initialization API documentation](https://github.com/openjdk/jdk21u/blob/master/src/java.base/share/classes/java/lang/Class.java), and [compiler definite-assignment analysis](https://github.com/openjdk/jdk21u/blob/master/src/jdk.compiler/share/classes/com/sun/tools/javac/comp/Flow.java). The [direct JLS execution chapter](https://docs.oracle.com/javase/specs/jls/se21/html/jls-12.html) was inaccessible in the environment; the stated Java 21 construction order was tested with the packaged trace.

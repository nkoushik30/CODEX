# Java inheritance and polymorphism interview bank

| # | Question | Short answer and reasoning | Common error | Follow-up |
|---:|---|---|---|---|
| 1 | Why extend a class? | The subtype supports the existing contract and shares behavior for a related role. | Extend merely to copy syntax. | How can composition reuse it? |
| 2 | What is direct single inheritance? | A Java class chooses one direct superclass. | Extend two concrete classes. | How are interfaces different? |
| 3 | Define multilevel inheritance. | The derived class extends a class that itself extends another class. | Skip the immediate superclass in reasoning. | Trace the urgent quote. |
| 4 | Define hierarchical inheritance. | Two or more sibling subclasses extend a base. | Assume siblings inherit each other. | Name two siblings in the fixture. |
| 5 | What is an upcast? | A reference to a subtype is used where a supertype is expected. | Assume construction of a second object. | Which identity stays? |
| 6 | What changes under a downcast? | Compile-time view narrows and runtime compatibility is checked. | Assume casts convert an incompatible object. | What happens with an unrelated instance? |
| 7 | What defines overload? | Same name with distinct parameter declarations. | Change return type only. | What does the compiler reject? |
| 8 | When is an overload selected? | Compilation using the statically visible declarations and argument types. | Dispatch using runtime argument type. | How does an explicit cast affect it? |
| 9 | Can an overload ambiguity appear after adding methods? | Yes. More candidates can change specificity or ambiguity on recompilation. | Assume adding is always source compatible. | What if both candidates accept null? |
| 10 | What is overriding? | A subclass supplies a compatible body for an inherited overridable method. | Narrow the parameter and assume override. | What annotation helps? |
| 11 | Why is access constrained when overriding? | Existing users of the base method can still call it on a subtype. | Make a public method private. | Can visibility increase? |
| 12 | What is covariant return? | A reference subtype return can satisfy a base return contract. | Assume numeric primitive widening works the same. | Can Number become Integer? |
| 13 | How can checked exceptions change? | The override may omit or narrow compatible checked exceptions. | Declare broader checked failure unconditionally. | How should clients handle variant failures? |
| 14 | What does dynamic dispatch use? | Runtime receiver type for the selected overridable instance signature. | Select the overload by runtime argument type. | Where was the signature chosen? |
| 15 | What does super calls do? | Selects applicable superclass behavior for the current instance. | Constructs a new superclass object. | Can inside methods still dispatch? |
| 16 | Can final methods be overridden? | Their declaration prohibits overriding. | Rely on annotation to bypass it. | How does a final class differ? |
| 17 | Can static methods dispatch virtually? | Static methods can be hidden by a declaration, resolved with class-associated rules. | Call relative to receiver identity. | Why use a class qualifier? |
| 18 | Do fields override? | Accessible fields can hide declarations, selected by compile-time rules. | Treat field access like an override. | How can a method expose behavior? |
| 19 | Are private base helpers inherited for overriding? | A private helper is independent of similarly named subclass methods. | Add Override to child's private helper. | Which helper does the base call use? |
| 20 | What makes a valid subtype? | It keeps relevant input, output and effects guarantees. | Restrict accepted inputs without changing API contract. | Design a shared test. |
| 21 | Can a subtype tighten allowed failure behavior? | It can offer stronger success guarantees while preserving the base contract. | Replace a specified safe rollback with mutation. | What can tests verify? |
| 22 | How does an overload differ across two aliases? | Static types can select different signatures, although both aliases have one object identity. | Assume identity determines overload. | Which two explain outputs occur? |
| 23 | What is dynamic dispatch good for? | A caller can depend on a behavior contract and vary implementations. | Add instanceof selection for every subtype in common use. | Can injection accomplish this? |
| 24 | When prefer composition? | Variable policy components can evolve and combine without deep hierarchy. | Introduce subclass per fee combination. | How did the lab amount split? |
| 25 | What can the contract verifier establish? | Selected paths preserve stated behavior in the JDK 21 fixture. | Infer complete production correctness. | What integration conditions remain? |

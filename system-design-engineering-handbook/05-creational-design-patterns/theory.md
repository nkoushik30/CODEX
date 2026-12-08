# Creational design patterns

Creational patterns control how objects are constructed when direct construction creates coupling, invalid states or repeated setup. Factory Method, Abstract Factory, Builder, Prototype and Singleton solve different problems and carry different costs. Use them when lifecycle/configuration complexity or variation justifies the indirection. The lab uses a small factory to select a notification formatter and a builder for validated immutable configuration; it does not imply every type needs a factory.

## Common patterns and boundaries

Factory Method delegates construction to an overridable/replaceable creator. Abstract Factory creates families of related products behind one contract. Builder assembles an object with many optional or validated settings while keeping the result immutable. Prototype copies an existing configured object; deep/shallow-copy semantics must be explicit. Singleton restricts instance creation but introduces global state, lifecycle and test coupling; dependency injection with one managed instance is often simpler.

## Choose the lightest construction mechanism

Use a constructor for simple required state. Use static factories for named alternatives or cached/validated construction. Use Builder when many optional parameters or staged validation make constructors unclear. Use DI/container wiring when application lifecycle owns shared resources. Avoid reflective plugin registries unless runtime extension is a real requirement. Define construction failure, resource ownership and thread safety.

The fixture demonstrates factory selection from a closed enum and builder validation. Tests check output and invalid configuration. This does not validate plugin loading, resource lifecycle or framework container behavior. [Effective Java factory methods/builders](https://www.pearson.com/en-us/subject-catalog/p/effective-java/P200000000138/9780134685991), [Refactoring Guru patterns](https://refactoring.guru/design-patterns/creational-patterns).

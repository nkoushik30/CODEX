# Object-oriented Java and domain invariants

An object owns a state and behavior contract. Encapsulation hides mutable details so invariants can be enforced in one place. A value object such as a SKU can validate during construction and compare by value. A record has final reference fields but may still refer to mutable children. Make defensive copies where ownership matters. An entity typically has identity across changing fields. A persistence entity and a network DTO have different change and security responsibilities.

Use interfaces for meaningful contracts, abstract classes when implementations genuinely share lifecycle or structure, and inheritance when a subtype preserves behavior promised by the base. Composition lets a domain object delegate policy without inheritance couples. Dynamic dispatch selects the overridden implementation based on receiver type. `static` methods are hidden and overloaded signatures selected at compile time. Explicit constructors protect creation invariants, and modifiers such as `private` express the scope of state. Implement `equals` and `hashCode` consistently, and avoid copying a mutable identity key into a map if it could change.

## Dedicated study

[Classes and objects](classes-and-objects/README.md) covers ownership, invariants and the Java 21 construction lifecycle with runnable code, practice and assessments.

[Inheritance and polymorphism](inheritance-and-polymorphism/README.md) traces Java's overload and override selection through a verified routing example.

## Interview and revision

Explain why a record containing a `List` is not deeply immutable and when `List.copyOf` is sufficient.

## Practice

Complete the [guided and independent exercises](PRACTICE.md), then compare with the [worked solution](SOLUTIONS.md).

## References

Supporting source locations accessed on 2026-12-08. Reference versions support the cited mechanism areas and do not constitute a verified compatibility matrix for later integration exercises.

- [OpenJDK ArrayList API and implementation](https://raw.githubusercontent.com/openjdk/jdk21u/master/src/java.base/share/classes/java/util/ArrayList.java)
- [Spring 6.2.15 IoC introduction](https://raw.githubusercontent.com/spring-projects/spring-framework/v6.2.15/framework-docs/modules/ROOT/pages/core/beans/introduction.adoc)

[Abstraction and interfaces](abstraction-and-interfaces/README.md) adds a Java 21 payment contract example, interface and abstract-class comparisons, and separate assessments.

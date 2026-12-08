# Domain modeling, SOLID and UML

Choose objects based on invariants and behavior. A booking aggregate owns the transitions from available slot to held or confirmed. Domain functions can return values that express the outcome without exposing internal collections. Class coupling is acceptable when concepts have genuine dependence. Composition is the default when interchangeable behavior varies independently. Inheritance requires clients to retain the behavioral guarantees of the base type, not just compile against it.

SOLID is a review vocabulary. Single responsibility asks which changes belong together. Open/closed asks where stable interfaces should absorb planned variation. Liskov requires realistic substitution of behavior. Interface segregation favors a client-specific contract instead of forcing unused operations. Dependency inversion puts business policy in control of boundaries and wires details at the composition root. These rules can conflict with simplicity. Survey likely changes before introducing an abstraction for every class. Use a UML class diagram to express dependencies, a sequence to express ordering, and a state diagram when legal transitions are central.

## Interview and revision

Discuss one tempting extra interface you would omit until another caller or implementation needs it.

## Practice

Complete the [guided and independent exercises](PRACTICE.md), then compare with the [worked solution](SOLUTIONS.md).

## References

Supporting source locations accessed on 2026-12-08. Reference versions support the cited mechanism areas and do not constitute a verified compatibility matrix for later integration exercises.

- [MADR decision record template](https://raw.githubusercontent.com/adr/madr/develop/template/adr-template.md)
- [OpenJDK ArrayList API and implementation](https://raw.githubusercontent.com/openjdk/jdk21u/master/src/java.base/share/classes/java/util/ArrayList.java)

# Java inheritance and polymorphism practice

Use the local exercise and scratch variants. Record observed behavior or calculations before checking the [worked solutions](solutions/practical-tasks.md).

1. Extend the policy hierarchy with StandardPolicy and two direct sibling policies in a sketch. Trace what a subtype inherits and which declaration supplies a quote.
2. Trace the multilevel urgent chain and verify the inherited contract.
3. Compile a return-type-only overload experiment. Record the Java 21 diagnostic and repair it.
4. Pass a ChilledShipment instance under two static types to explain. Record receiver type, selected signature and implementation.
5. Add an Override annotation to a scratch method taking only ChilledShipment. Explain the compiler's response on a base method taking Shipment.
6. Override a scratch method returning Number with one returning Integer and show what base callers can assign.
7. Compare a hidden static method and an overridable instance method using class-qualified static calls.
8. Demonstrate that a private base helper stays private when a child declares a same-named helper.
9. Add a final qualifier to a scratch base method and try overriding it.
10. Make a 1,500 g override throw for a subset of formerly valid shipments. Catch the contract regression through a base-typed test.
11. Sketch a fee extension using a delegate instead of another policy class. Write a simple equality check against the hierarchy.
12. Use a reference diagram to prove two aliases can select different overloads while sharing one shipment.

# Java inheritance and polymorphism assessment

Complete each group and keep evidence from your work. Compare with the [answer key](solutions/assessment.md) after finishing.

## Concepts

1. What is inheritance?
2. What makes a subtype substitutable?
3. Describe one instance viewed through two reference types.
4. What is multilevel inheritance?
5. What is hierarchical inheritance?
6. Can Java class inheritance have two direct class parents?
7. What selects a method overload?
8. What selects an override's method body?
9. Can two methods overload by return alone?
10. Why does a narrower parameter fail to override?
11. What is a covariant return?
12. What access constraint applies to an override?
13. Why annotate Override?
14. What is method hiding?
15. How does composition differ structurally from inheritance?

## Output prediction

16. Compute StandardPolicy.quote for 2,500 grams.
17. Compute urgent and locker quotes at 2,500 grams.
18. With StandardPolicy p holding a ColdChainPolicy and Shipment s holding ChilledShipment, what does p.explain(s) return?
19. What does p.explain((ChilledShipment) s) return for that same s?
20. What does p.quote((ChilledShipment) s) return for 2,500 g?

## Diagnosis

21. A declaration with @Override and quote(ChilledShipment) fails to compile. Why?
22. A private base helper is unaffected by a similarly named subclass helper. Why?
23. An inherited public method delegates to an overridable helper and a subclass accidentally changes it. How investigate?
24. A previously valid call is ambiguous after adding an overload for an unrelated reference type. Explain a reproduction.
25. A subclass throws checked IOException from a base method declaring no checked exception. How fix?

## Design scenarios

26. A sibling policy wants to reject a subset of all valid shipments. Preserve callers.
27. An adjustment must combine independently with urgent service and locker discounts. Sketch an alternative to subclass enumeration.
28. A developer returns the active policy's diagnostic based on argument type. Which API would make dynamic dispatch unambiguous?
29. Pricing can change weekly and needs auditability. Where does inheritance stop helping?
30. Name the release gate for adding a route implementation.

## Completion test and self-assessment

- Demonstrate overload selection with unchanged receiver and argument identity.
- Compile a scratch example where Override catches an accidental overload.
- Add a policy and compare both valid quotes and the shared invariants through a base reference. Run `./verify.sh`.

Use this scale. Level 0 is unfamiliar. Level 1 identifies the terms. Level 2 explains the concepts with examples. Level 3 implements or designs with guidance. Level 4 independently implements or designs, tests and diagnoses failures.

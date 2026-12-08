# Java classes and objects assessment

Complete each group and keep evidence from your work. Compare with the [answer key](solutions/assessment.md) after finishing.

## Concepts

1. Explain the difference between a class and an object.
2. What does encapsulation protect?
3. Name the three pieces of lot state.
4. Write the quantity invariant mathematically.
5. What does a separate snapshot capture?
6. Distinguish default from explicitly declared no-arg constructors.
7. What separates a class rule from a per-instance field?
8. Where do parameter names scope inside a constructor?
9. Why is validating only a setter incomplete?
10. What is implicit superclass invocation?
11. Do constructors participate in overriding?
12. How can an object become externally visible too early?
13. When do same-valued lots compare equal by default?
14. What does private mean for a field?
15. Why is a valid refusal represented separately from an invalid argument?

## Output prediction

16. What does `new StockLot("A","B").snapshot().quantity()` yield?
17. Two lots start with 4 each. After `a.take(1)`, what does `b.snapshot().quantity()` yield?
18. Given quantity 2, what does `take(3)` return and leave?
19. Starting at quantity 2, save `before = a.snapshot()`, then call `a.add(5)`. Give both snapshot quantities.
20. In InitializationTrace, which precedes the child constructor body, the base constructor body or the child instance block? Give their relative sequence.

## Diagnosis

21. A constructor contains `sku = sku` and a blank final field sku. Diagnose the compiler result.
22. Why does `quantity + units <= MAX_UNITS` allow some oversized adds?
23. A subclass of a scratch base gets a constructor resolution error following the addition of Base(int). What changed?
24. Two variables update one balance although the developer intended two lots. Which operation should be inspected?
25. Reports update when a final List field is mutated. Explain.

## Design scenarios

26. Draft a migration for a legacy constructor that accepted negative units.
27. A reader needs the value at approval time. What should the service retain?
28. What design changes support concurrently reserved remote stock?
29. How should a class expose denials to a reporting caller?
30. A static initializer reads inventory configuration from a network endpoint. Propose a clearer lifecycle.

## Completion test and self-assessment

- Demonstrate constructor checks, alias behavior, detached snapshots and safe boundary arithmetic.
- Run `./verify.sh`. Predict the initializer trace and explain one diagnostic you reproduced independently.
- Finish with a new valid domain operation and tests showing acceptance, denial and preserved state. Compare your implementation against the invariant.

Use this scale. Level 0 is unfamiliar. Level 1 identifies the terms. Level 2 explains the concepts with examples. Level 3 implements or designs with guidance. Level 4 independently implements or designs, tests and diagnoses failures.

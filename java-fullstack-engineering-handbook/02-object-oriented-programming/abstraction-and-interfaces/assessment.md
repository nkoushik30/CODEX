# Abstraction and interfaces assessment

Answer each question before reading the [separate answer key](solutions/assessment.md).

## Concepts

1. What should a payment client depend on?
2. What can an abstract class share?
3. How many functional abstract methods?
4. Do interface defaults count as abstract?
5. How call a static interface method?
6. How resolve conflicting defaults?
7. What does sealed permits constrain?
8. Does a record guarantee deep immutability?
9. Why inject a gateway?
10. What does a fake prove?
11. How represent an expected decline?
12. What response invariant does wrapper check?
13. Name a failure distinct from decline.
14. What does an adapter do?
15. Define interface segregation.

## Calculations or code output

16. Define dependency inversion.
17. LocalGateway on 2500 cents returns?
18. LocalGateway on 75000 cents returns?
19. Zero cents request behavior?
20. Wrong output reference behavior?

## Debugging or design

21. Can a functional interface have static methods?
22. Can a concrete class omit an abstract operation?
23. What happens if a result subtype is added?
24. Should provider timeouts be mapped to Declined?
25. What does Receipt record equality compare?

## Scenario decisions

26. Where should provider errors be sanitized?
27. Test real charge in unit test?
28. How add a dispute outcome?
29. SDK session lifecycle?
30. How protect retries?

## Completion check

Run the local fixture, explain one accepted and rejected case, and describe evidence still needed before deployment. Self-rate from 0 unfamiliar through 4 able to independently implement and diagnose.

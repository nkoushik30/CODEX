# Object-oriented Python assessment

Complete each group and keep evidence from your work. Compare with the [answer key](solutions/assessment.md) after finishing.

## Concepts

1. What roles do __new__ and __init__ play?
2. Why distinguish class attributes and per-instance attributes?
3. What is a bound instance method?
4. What does classmethod receive?
5. What does staticmethod receive implicitly?
6. What kind of encapsulation does _stages communicate?
7. What is the purpose of __post_init__?
8. Does frozen recursively protect members?
9. What does __len__ enable?
10. What does an abstract method declaration enforce?
11. How can an invalid implementation still satisfy ABC initialization?
12. How does an MRO help explain methods?
13. What does cooperative super do?
14. Why use composition for stage order?
15. State one SOLID design decision in this module.

## Calculations and invariants

16. With unchanged order, what does halve then unit clamp produce for (2, −6, 0)?
17. For (3, −1), compare halve then clamp with clamp then halve.
18. What is the width of a three-value row after three compatible stages?
19. Compute transformation with factor −0.5 for (−1, 8, 2) followed by a clamp.
20. Estimate stage visits across 2,000 rows and three stages, assuming no rejection.

## Output prediction

21. What does len(FeatureRow((2,3))) return?
22. What happens when instantiating abstract Transform directly?
23. What does Scale.halve(2).factor give?
24. What does AuditedSchema().steps() return?
25. Given a Pipeline with no stages, what does identity comparison of input and output give?

## Pipeline diagnosis

26. Why did adding events to one instance create changes in another?
27. A frozen dataclass containing a list shows evolving history. How fix?
28. Training metrics look normal but inference predictions differ after reorganizing preprocessing. What check is first?
29. A width-breaking stage passes the abstract-class check and fails in Pipeline. Explain.
30. The common ancestor runs twice in a diamond. Which implementation patterns may explain it?

## Design scenarios

31. Add an optional sign-flip transform without changing the pipeline.
32. A trainer wants to keep a cumulative model fit inside every Transform. What interface decision is appropriate?
33. Two teams want opposite audit/schema ordering. How make it reviewable?
34. Features include private customer signals. How design safe output and debugging?
35. A rollout needs old and new transforms available simultaneously. What does it preserve?

## Completion test and self-assessment

- Verify independent instance data, frozen feature rows and class-bound factory behavior.
- Demonstrate mixin MRO order and work a cooperative diamond test.
- Implement an additional transform and verify its shape, numerical result, ownership, and composition order through Pipeline.

Use this scale. Level 0 is unfamiliar. Level 1 identifies the terms. Level 2 explains the concepts with examples. Level 3 implements or designs with guidance. Level 4 independently implements or designs, tests and diagnoses failures.

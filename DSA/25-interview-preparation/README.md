# Chapter 25 — Coding Interview Preparation

> All18 interview topics now have dedicated A–O playbooks, concrete cases and separate exercises/answers. This is learner instruction; new generation-time testing remains waived.

## Learning outcomes

By the end of this chapter, explain when its structures and patterns apply, derive correctness from an invariant or recurrence, implement the core operations in Java 17, dry-run normal and boundary inputs, compare brute-force and optimized approaches, and justify time, auxiliary-space and recursion-stack costs.

## Complete minimum topic inventory

- [ ] Pattern recognition.
- [ ] Constraint interpretation.
- [ ] Clarifying requirements.
- [ ] Deriving brute-force solutions.
- [ ] Identifying bottlenecks.
- [ ] Optimizing solutions.
- [ ] Explaining solutions to interviewers.
- [ ] Writing clean Java code.
- [ ] Testing without an IDE.
- [ ] Handling edge cases.
- [ ] Complexity communication.
- [ ] Online assessment strategies.
- [ ] Timed coding practice.
- [ ] Mock coding interviews.
- [ ] Mixed-pattern problems.
- [ ] Data structure design problems.
- [ ] Debugging exercises.
- [ ] Behavioral expectations during coding interviews.

## Lesson workflow

1. **Model the problem.** Record input size, constraints, required output, mutation rules and edge behavior. Write a small example and draw its state.
2. **Establish a baseline.** Describe a direct solution first; identify the operation that dominates its cost.
3. **Choose an invariant.** State what must remain true before/after each loop, recursion step or data-structure operation. Prove termination and correctness.
4. **Implement and trace.** The `examples/` directory contains standalone Java 17 programs. Match every dry-run table to executable behavior.
5. **Validate.** Cover empty/singleton/duplicate/extreme cases and compare optimized code with a brute-force oracle on generated small inputs when practical.
6. **Practice and review.** Use [chapter problems](PROBLEMS.md), separate [worked solutions](SOLUTIONS.md), [cheat sheet](CHEAT_SHEET.md) and [revision prompts](REVISION.md).

## Correctness and complexity checklist

For each algorithm, state assumptions and a loop/recursion invariant; explain why every valid candidate is considered and why no invalid candidate is returned. Derive the runtime from loop counts or recurrence. Separate auxiliary storage from output storage and count recursive frames. Use `long` when intermediate integer operations can exceed the 32-bit range; do not compare integers by subtraction in a comparator.

## Practice and navigation

- [Problems](PROBLEMS.md) · [Solutions](SOLUTIONS.md) · [Cheat sheet](CHEAT_SHEET.md) · [Revision](REVISION.md)
- [Chapter home](README.md) · [Main handbook](../README.md)

## Interview playbooks

1. [Pattern recognition from invariants](01-pattern-recognition/README.md)
2. [Interpreting constraints and numeric ranges](02-constraints/README.md)
3. [Clarifying requirements with concrete examples](03-clarifying/README.md)
4. [Deriving a correct brute-force baseline](04-brute-force/README.md)
5. [Identifying repeated work and bottlenecks](05-bottlenecks/README.md)
6. [Optimizing while preserving a proof](06-optimization/README.md)
7. [Explaining an approach with precise checkpoints](07-explaining/README.md)
8. [Writing clean Java under time pressure](08-clean-java/README.md)
9. [Manual validation without an IDE](09-without-ide/README.md)
10. [Deriving edge cases from assumptions](10-edge-cases/README.md)
11. [Communicating time, auxiliary, output and stack costs](11-complexity/README.md)
12. [Online assessment planning and submission discipline](12-online-assessment/README.md)
13. [Timed practice with measurable feedback](13-timed-practice/README.md)
14. [Running a mock interview and scoring evidence](14-mock-interviews/README.md)
15. [Combining patterns without losing state](15-mixed-patterns/README.md)
16. [Designing a data structure from operation contracts](16-data-structure-design/README.md)
17. [Debugging with minimal counterexamples](17-debugging/README.md)
18. [Behavior and collaboration during coding interviews](18-collaboration/README.md)

[Java case studies](examples/InterviewCases.java) · [Mock rubric](SOLUTIONS.md)

<!-- generated-chapter-index -->

## Complete subtopic index

- [Pattern recognition from invariants](01-pattern-recognition/README.md)
- [Interpreting constraints and numeric ranges](02-constraints/README.md)
- [Clarifying requirements with concrete examples](03-clarifying/README.md)
- [Deriving a correct brute-force baseline](04-brute-force/README.md)
- [Identifying repeated work and bottlenecks](05-bottlenecks/README.md)
- [Optimizing while preserving a proof](06-optimization/README.md)
- [Explaining an approach with precise checkpoints](07-explaining/README.md)
- [Writing clean Java under time pressure](08-clean-java/README.md)
- [Manual validation without an IDE](09-without-ide/README.md)
- [Deriving edge cases from assumptions](10-edge-cases/README.md)
- [Communicating time, auxiliary, output and stack costs](11-complexity/README.md)
- [Online assessment planning and submission discipline](12-online-assessment/README.md)
- [Timed practice with measurable feedback](13-timed-practice/README.md)
- [Running a mock interview and scoring evidence](14-mock-interviews/README.md)
- [Combining patterns without losing state](15-mixed-patterns/README.md)
- [Designing a data structure from operation contracts](16-data-structure-design/README.md)
- [Debugging with minimal counterexamples](17-debugging/README.md)
- [Behavior and collaboration during coding interviews](18-collaboration/README.md)

## References and evidence

Original explanations and Java implementations accompany the [attributed research references](../REFERENCES.md) and [dated source receipts](../research/source-checks.json). External metadata/access is not verified by local code or index generation. New code after the user’s testing waiver is unexecuted. [Exercises](EXERCISES.md) · [Separate answers](SOLUTIONS.md) · [Practice hints](../PRACTICE_HINTS.md).

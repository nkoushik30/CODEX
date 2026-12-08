# Software Architecture for Java Engineers interview questions and answers

1. **Question:** What is software architecture?
   **Answer:** Structure, decisions and constraints shaping system qualities and evolution.

2. **Question:** What is a quality attribute?
   **Answer:** Measurable property such as latency, modifiability or availability.

3. **Question:** What is layered architecture?
   **Answer:** Separation into horizontal responsibilities.

4. **Question:** What is hexagonal architecture?
   **Answer:** Domain policy isolated behind ports/adapters.

5. **Question:** What is modular monolith?
   **Answer:** One deployable with enforced internal modules/ownership.

6. **Question:** What is architecture decision record?
   **Answer:** Documented decision with context, options and consequences.

7. **Question:** What is architecture fitness function?
   **Answer:** Automated/measured check that architectural property remains true.

8. **Question:** Why diagram deployment?
   **Answer:** Shows runtime placement, network and failure domains.

9. **Question:** What is coupling?
   **Answer:** Degree of dependency between components/change boundaries.

10. **Question:** What is cohesion?
   **Answer:** Related responsibilities grouped within a component.

11. **Question:** What is dependency inversion?
   **Answer:** High-level policy depends on abstraction rather than detail.

12. **Question:** Why avoid shared DB writes?
   **Answer:** Creates hidden cross-component coupling and unclear authority.

13. **Question:** When use async messaging?
   **Answer:** When buffering/time decoupling/fanout justify eventual consistency and ops.

14. **Question:** What is technical debt?
   **Answer:** Present shortcut imposing future change/risk cost.

15. **Question:** What is a trust boundary?
   **Answer:** Boundary where identity/data/control assumptions change.

16. **Question:** Why architecture evolves?
   **Answer:** Requirements, organization, scale, threats and technology change.

17. **Question:** What is fitness function example?
   **Answer:** Automated rule preventing forbidden module dependency.

18. **Question:** What does C4 model show?
   **Answer:** Context, container, component and code levels of system structure.

19. **Question:** Why constructor injection?
   **Answer:** Makes dependencies explicit and supports isolated testing.

20. **Question:** What is modifiability?
   **Answer:** Ease/safety of changing system behavior.

21. **Question:** How validate availability?
   **Answer:** Observe service-level outcomes under failure and recovery test.

22. **Question:** What is an adapter?
   **Answer:** Translation boundary around external technology/API.

23. **Question:** What is architecture review focus?
   **Answer:** Important decisions, quality scenarios, data/failure/security boundaries.

24. **Question:** Do diagrams prove correctness?
   **Answer:** No, validate implementation and runtime behavior.

25. **Question:** When revisit ADR?
   **Answer:** When recorded assumption or trigger changes.

# Low-Level Design for Java Engineers interview questions and answers

1. **Question:** What is encapsulation?
   **Answer:** Hiding internal representation while enforcing invariants through API.

2. **Question:** What is composition?
   **Answer:** Building behavior from collaborating components rather than inheritance.

3. **Question:** What is Single Responsibility?
   **Answer:** A module has one coherent reason to change.

4. **Question:** What is Liskov substitution?
   **Answer:** Subtype preserves behavioral contract of base abstraction.

5. **Question:** What is Dependency Inversion?
   **Answer:** High-level policy depends on abstraction, details implement abstraction.

6. **Question:** What is Strategy?
   **Answer:** Interchangeable behavior behind common contract.

7. **Question:** What is Adapter?
   **Answer:** Translates one interface/model into another.

8. **Question:** What is Decorator?
   **Answer:** Wraps component to add behavior while preserving interface.

9. **Question:** What is Factory?
   **Answer:** Encapsulates object construction choice.

10. **Question:** What is State pattern?
   **Answer:** Encapsulates behavior by explicit object/state transitions.

11. **Question:** What is value object?
   **Answer:** Value-equality object often immutable and without identity.

12. **Question:** What is entity?
   **Answer:** Object with identity and lifecycle.

13. **Question:** What is aggregate?
   **Answer:** Consistency boundary whose root enforces invariants.

14. **Question:** What is thread confinement?
   **Answer:** One thread owns mutable state, avoiding concurrent access.

15. **Question:** What is happens-before?
   **Answer:** Memory ordering relation guaranteeing visibility/order.

16. **Question:** Why bound executor queue?
   **Answer:** Prevent unbounded memory and latency accumulation.

17. **Question:** Why not lock during I/O?
   **Answer:** Unpredictable blocking holds scarce synchronization/resource.

18. **Question:** What is repository?
   **Answer:** Persistence boundary for aggregate/domain operations.

19. **Question:** When use typed result?
   **Answer:** Expected alternative outcome belongs to normal API contract.

20. **Question:** What is state transition guard?
   **Answer:** Condition required before state/event mutation.

21. **Question:** What is contract test?
   **Answer:** Verifies externally visible interface expectations.

22. **Question:** Why map ORM entities?
   **Answer:** Avoid persistence coupling/security leakage into API/domain.

23. **Question:** What is idempotent operation?
   **Answer:** Repeated same logical request has one intended effect.

24. **Question:** What makes diagram useful?
   **Answer:** Communicates behavior, ownership, dependencies and decisions accurately.

25. **Question:** Why avoid pattern overuse?
   **Answer:** Abstraction adds indirection without solving real change/complexity.

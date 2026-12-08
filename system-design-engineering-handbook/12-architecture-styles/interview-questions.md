# Architecture styles interview questions and answers

1. **Question:** What is architecture style?
   **Answer:** Constraints and conventions for component structure and interaction.

2. **Question:** What is layered architecture?
   **Answer:** Horizontal separation such as presentation, application/domain and infrastructure.

3. **Question:** What is modular monolith?
   **Answer:** Single deployable with explicit internal module boundaries.

4. **Question:** What is microservice tradeoff?
   **Answer:** Independent ownership/deployment at cost of network and operational complexity.

5. **Question:** What is hexagonal architecture?
   **Answer:** Domain core isolated from external adapters through ports.

6. **Question:** What is a port?
   **Answer:** Stable interface describing a domain-facing capability.

7. **Question:** What is an adapter?
   **Answer:** Implementation translating external technology to/from a port.

8. **Question:** What does event-driven architecture add?
   **Answer:** Asynchronous decoupling and fanout with eventual consistency and delivery concerns.

9. **Question:** What is CQRS?
   **Answer:** Separate command and query models/paths when justified.

10. **Question:** What is event sourcing?
   **Answer:** Persist domain events as canonical state history.

11. **Question:** Is event sourcing ordinary logging?
   **Answer:** No; events form the authoritative state transition history.

12. **Question:** What is projection lag?
   **Answer:** Delay before derived read model reflects committed events.

13. **Question:** What belongs in an ADR?
   **Answer:** Context, decision, alternatives, consequences, assumptions and revisit triggers.

14. **Question:** Why use a modular monolith?
   **Answer:** Enforceable module boundaries with simpler deployment and local transactions.

15. **Question:** When split a service?
   **Answer:** When independent change, scale, security or ownership outweighs distributed costs.

16. **Question:** What is a bounded context?
   **Answer:** Domain boundary with a consistent model and language.

17. **Question:** Why show deployment view?
   **Answer:** Reveals runtime units, networks, placement and operational boundaries.

18. **Question:** What is eventual consistency?
   **Answer:** Replicas/projections converge after asynchronous propagation, not immediately.

19. **Question:** What is architecture fitness function?
   **Answer:** Automated/measured check of an architectural property over time.

20. **Question:** Why avoid shared database writes?
   **Answer:** Creates hidden coupling and ambiguous ownership across modules/services.

21. **Question:** How validate style choice?
   **Answer:** Test risky quality attribute in measurable vertical slice/experiment.

22. **Question:** What is serverless style benefit?
   **Answer:** Managed scaling/execution for supported workload shapes.

23. **Question:** What can serverless complicate?
   **Answer:** Cold starts, state, quotas, observability and vendor-specific constraints.

24. **Question:** What is an architecture tradeoff?
   **Answer:** Improvement in one property with cost or degradation in another.

25. **Question:** What does the scoring lab prove?
   **Answer:** Only transparent weighted comparison arithmetic, not actual architecture quality.

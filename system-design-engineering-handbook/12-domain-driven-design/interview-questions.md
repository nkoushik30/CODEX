# Domain-Driven Design interview questions and answers

1. **Question:** What is DDD?
   **Answer:** Modeling approach aligning software with domain knowledge and language.

2. **Question:** What is ubiquitous language?
   **Answer:** Shared precise vocabulary used by experts and code within a context.

3. **Question:** What is bounded context?
   **Answer:** Boundary where a domain model and its language are consistent.

4. **Question:** What is context map?
   **Answer:** Description of relationships and integration between bounded contexts.

5. **Question:** What is an entity?
   **Answer:** Object with identity and lifecycle.

6. **Question:** What is value object?
   **Answer:** Concept defined by attributes, often immutable.

7. **Question:** What is aggregate?
   **Answer:** Consistency boundary whose root protects invariants.

8. **Question:** What is aggregate root?
   **Answer:** Entry point controlling aggregate mutation and identity.

9. **Question:** Why keep aggregate small?
   **Answer:** Reduce contention and transaction coupling.

10. **Question:** What is repository?
   **Answer:** Persistence abstraction for retrieving and storing aggregate roots.

11. **Question:** What is domain service?
   **Answer:** Domain operation that does not naturally belong to one entity/value.

12. **Question:** What is application service?
   **Answer:** Use-case coordinator for domain operations and transaction boundary.

13. **Question:** What is domain event?
   **Answer:** Statement of a domain fact that has occurred.

14. **Question:** What is integration event?
   **Answer:** Versioned message contract published across context boundary.

15. **Question:** What is anti-corruption layer?
   **Answer:** Translation boundary protecting local model from an external model.

16. **Question:** What is core domain?
   **Answer:** Capability that differentiates the business.

17. **Question:** What is supporting subdomain?
   **Answer:** Necessary capability that supports but does not differentiate core.

18. **Question:** What is conformist relationship?
   **Answer:** Downstream adopts upstream model rather than negotiating translation.

19. **Question:** What is shared kernel?
   **Answer:** Small jointly owned model shared across contexts.

20. **Question:** How model cross-aggregate transaction?
   **Answer:** Use eventual consistency/workflow when invariant does not require atomic aggregate update.

21. **Question:** What is event storming?
   **Answer:** Collaborative discovery of domain events, commands, policies and boundaries.

22. **Question:** Does bounded context require microservice?
   **Answer:** No, contexts can live in one deployable.

23. **Question:** What should a context map include?
   **Answer:** Owners, relationship, direction, contract, consistency, failure and migration.

24. **Question:** How test aggregate invariants?
   **Answer:** Exercise domain behavior with examples and persistence transaction tests.

25. **Question:** What is the lab intended to show?
   **Answer:** Simple context ownership mapping, not discovery of a real domain.

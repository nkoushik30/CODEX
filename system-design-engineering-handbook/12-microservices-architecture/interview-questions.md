# Microservices Architecture interview questions and answers

1. **Question:** What is microservice?
   **Answer:** Independently deployable, bounded service around capability/data ownership.

2. **Question:** What is service autonomy?
   **Answer:** Ability to change/deploy without coordinated releases, within compatible contracts.

3. **Question:** Why own data?
   **Answer:** Prevent shared table coupling and maintain clear authority/invariants.

4. **Question:** What is API composition?
   **Answer:** Combining service responses at request time for a cross-context view.

5. **Question:** What is CQRS projection?
   **Answer:** Asynchronous read model derived from events/changes.

6. **Question:** What is saga?
   **Answer:** Workflow of local transactions with explicit compensation/recovery.

7. **Question:** What is outbox?
   **Answer:** Atomic store of business change and event intent for reliable relay.

8. **Question:** What is service discovery?
   **Answer:** Mapping logical service names to dynamic endpoints.

9. **Question:** What is service mesh?
   **Answer:** Infrastructure layer managing service-to-service traffic concerns.

10. **Question:** Does mesh replace domain design?
   **Answer:** No, it does not choose ownership, consistency or business contracts.

11. **Question:** Why avoid long sync chains?
   **Answer:** Compounded latency, failure probability and capacity coupling.

12. **Question:** What is expand-contract?
   **Answer:** Compatible migration sequence allowing old and new clients during rollout.

13. **Question:** What is SLO?
   **Answer:** Targeted service-level objective measured over a defined window.

14. **Question:** What is bulkhead?
   **Answer:** Resource isolation preventing one failure from exhausting others.

15. **Question:** What is graceful degradation?
   **Answer:** Preserving core capability while optional behavior is reduced.

16. **Question:** What is authoritative writer?
   **Answer:** Owner allowed to commit canonical state for a fact.

17. **Question:** How query across services?
   **Answer:** Composition, projection or analytical store based on freshness/latency needs.

18. **Question:** What is deployment independence?
   **Answer:** Safe release/rollback without synchronized other-service deployment.

19. **Question:** Why cap autoscaling?
   **Answer:** Protect shared downstream and avoid overload amplification.

20. **Question:** What belongs in service ownership?
   **Answer:** Team, SLO, runbook, dependencies, data, escalation and release responsibility.

21. **Question:** What is contract test?
   **Answer:** Automated verification of provider/consumer interface expectations.

22. **Question:** When use modular monolith?
   **Answer:** When independent deployment benefit is lower than distributed system overhead.

23. **Question:** What makes service boundary bad?
   **Answer:** Frequent coordinated changes, shared data writes or remote chatty calls.

24. **Question:** What are golden signals?
   **Answer:** Latency, traffic, errors and saturation.

25. **Question:** How secure service calls?
   **Answer:** Authenticated workload identity, least privilege, secret management and audit.

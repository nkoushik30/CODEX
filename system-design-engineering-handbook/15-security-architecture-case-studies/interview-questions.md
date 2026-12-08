# Security Architecture Case Studies interview questions and answers

1. **Question:** What is a security architecture case study?
   **Answer:** Applied threat and control analysis for a concrete system and context.

2. **Question:** What makes a case study realistic?
   **Answer:** Explicit assets, flows, actors, trust boundaries, scale and operational constraints.

3. **Question:** What is residual risk?
   **Answer:** Risk remaining after planned controls are applied.

4. **Question:** What is tenant isolation?
   **Answer:** Controls preventing one customer from accessing or affecting another tenant.

5. **Question:** Why secure derived indexes?
   **Answer:** They copy sensitive source data and can leak it through search or cache.

6. **Question:** What is webhook replay?
   **Answer:** Reusing a previously valid signed event to repeat a side effect.

7. **Question:** How prevent webhook duplicates?
   **Answer:** Verify signature/time and enforce idempotency on event/action identifiers.

8. **Question:** What is privileged support access?
   **Answer:** Elevated internal access to customer resources requiring narrow approval/audit.

9. **Question:** What is blast radius?
   **Answer:** Scope of systems/data affected by a compromised identity or component.

10. **Question:** Why separate CI and runtime credentials?
   **Answer:** Limit build compromise from gaining production runtime authority.

11. **Question:** What is a residual risk decision?
   **Answer:** Explicit acceptance/mitigation of remaining threat by accountable owner.

12. **Question:** What is compensating control?
   **Answer:** Alternative measure reducing risk while primary fix is unavailable.

13. **Question:** Why test denied paths?
   **Answer:** Positive-path validation misses broken access control.

14. **Question:** What is security telemetry?
   **Answer:** Events enabling detection and investigation of security-relevant behavior.

15. **Question:** What is a security ADR?
   **Answer:** Decision record for controls, alternatives, risks, assumptions and owners.

16. **Question:** What is a recovery test?
   **Answer:** Exercise demonstrating restoration of access/data/service under stated conditions.

17. **Question:** What is data minimization?
   **Answer:** Restricting collection and retention to needed information.

18. **Question:** How verify audit integrity?
   **Answer:** Restrict write/delete and use protected storage/monitoring with retention controls.

19. **Question:** What is a signed artifact?
   **Answer:** Artifact cryptographically linked to trusted builder/source identity.

20. **Question:** Why enforce ACL in retrieval?
   **Answer:** Avoid derived search/cache exposing data beyond source permissions.

21. **Question:** What belongs in incident playbook?
   **Answer:** Trigger, containment, revocation, evidence, communications and recovery checks.

22. **Question:** What is abuse case?
   **Answer:** Description of malicious or unintended use path and expected safeguard.

23. **Question:** How prioritize threats?
   **Answer:** Assess impact, likelihood, exposure and control feasibility.

24. **Question:** Can case study prove control deployment?
   **Answer:** No; it provides design reasoning until implementation and evidence are tested.

25. **Question:** What makes acceptance criterion useful?
   **Answer:** Observable, repeatable expected outcome tied to a threat/control.

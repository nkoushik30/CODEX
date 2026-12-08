# Security Foundations interview questions and answers

1. **Question:** What is a threat model?
   **Answer:** Structured analysis of assets, actors, boundaries, threats and mitigations.

2. **Question:** What is STRIDE?
   **Answer:** Spoofing, tampering, repudiation, information disclosure, denial of service and elevation.

3. **Question:** What is attack surface?
   **Answer:** Interfaces and paths an attacker may influence.

4. **Question:** What is trust boundary?
   **Answer:** Boundary across which identity, data or authority assumptions change.

5. **Question:** Authentication versus authorization?
   **Answer:** Proving identity versus deciding permitted action.

6. **Question:** What is object-level authorization?
   **Answer:** Checking the principal may access the specific requested resource.

7. **Question:** What is least privilege?
   **Answer:** Granting only necessary actions/resources for minimum duration.

8. **Question:** What is workload identity?
   **Answer:** Machine identity used for scoped service access.

9. **Question:** What is SSRF?
   **Answer:** Attacker-controlled server request to unintended network destinations.

10. **Question:** How mitigate SSRF?
   **Answer:** Destination allowlists, IP/DNS validation, egress controls and metadata blocking.

11. **Question:** What is defense in depth?
   **Answer:** Multiple layers of independently useful safeguards.

12. **Question:** What is encryption at rest?
   **Answer:** Cryptographic protection for stored data under key management policy.

13. **Question:** Why rotate keys?
   **Answer:** Limit exposure duration and support response/lifecycle policy.

14. **Question:** What is an SBOM?
   **Answer:** Inventory of software components and dependency versions.

15. **Question:** What is artifact provenance?
   **Answer:** Evidence describing how and from what source an artifact was built.

16. **Question:** What is repudiation threat?
   **Answer:** An actor denies an action when adequate evidence is unavailable.

17. **Question:** What is a denial-of-service threat?
   **Answer:** Exhausting resources or preventing legitimate service.

18. **Question:** What is fail closed?
   **Answer:** Deny sensitive action when a required policy control is unavailable.

19. **Question:** Why require MFA for admins?
   **Answer:** Reduce risk from stolen/reused credentials.

20. **Question:** What is JIT access?
   **Answer:** Time-bounded privilege granted only when needed.

21. **Question:** What is secret rotation response?
   **Answer:** Revoke/replace, assess impact, audit access and fix exposure path.

22. **Question:** Why classify data?
   **Answer:** Apply controls proportional to sensitivity and obligations.

23. **Question:** How test tenant isolation?
   **Answer:** Attempt cross-tenant access across APIs, caches, indexes and background jobs.

24. **Question:** What is key separation?
   **Answer:** Limit authority by different keys/roles for services or data domains.

25. **Question:** Does encryption replace access control?
   **Answer:** No; authorized systems/users still need strict permission enforcement.

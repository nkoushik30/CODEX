# Address Security interview questions and answers

1. **Question:** What is threat model?
   **Answer:** Structured identification of assets, actors, boundaries, threats and controls.

2. **Question:** What is STRIDE?
   **Answer:** Spoofing, tampering, repudiation, information disclosure, denial of service, elevation.

3. **Question:** Authentication versus authorization?
   **Answer:** Identity verification versus permission decision.

4. **Question:** What is least privilege?
   **Answer:** Grant minimum actions/resources for needed duration.

5. **Question:** What is tenant isolation?
   **Answer:** Prevent cross-customer data access and interference.

6. **Question:** What is SSRF?
   **Answer:** Server-side request forgery to unintended network targets.

7. **Question:** What is CSRF?
   **Answer:** Cross-site request forgery using ambient credentials.

8. **Question:** What is output encoding?
   **Answer:** Contextual escaping to prevent content interpreted as executable markup/code.

9. **Question:** Why parameterized SQL?
   **Answer:** Separate data from query syntax to prevent injection.

10. **Question:** What is workload identity?
   **Answer:** Machine principal with scoped credentials for service-to-service access.

11. **Question:** Why short-lived credentials?
   **Answer:** Reduce exposure and simplify rotation/revocation.

12. **Question:** What is secret manager?
   **Answer:** Controlled secret storage/access/rotation service.

13. **Question:** What is encryption at rest?
   **Answer:** Protect stored data through cryptographic encryption.

14. **Question:** What is key rotation?
   **Answer:** Replacing cryptographic key according to policy.

15. **Question:** What is SBOM?
   **Answer:** Inventory of software components and dependencies.

16. **Question:** What is supply-chain risk?
   **Answer:** Compromised source/build/dependency/artifact introducing malicious code.

17. **Question:** Why validate uploads?
   **Answer:** Untrusted files can exploit parsers or be served as harmful content.

18. **Question:** What is fail-closed?
   **Answer:** Deny sensitive action when policy/identity check unavailable.

19. **Question:** What is data minimization?
   **Answer:** Collect/store only necessary information.

20. **Question:** Why audit log?
   **Answer:** Trace sensitive actions for investigation/accountability.

21. **Question:** What is defense in depth?
   **Answer:** Multiple independent safeguards across boundaries.

22. **Question:** What is zero trust?
   **Answer:** Verify identity/context for each access rather than implicit network trust.

23. **Question:** Why test cross-tenant access?
   **Answer:** Authorization bugs can expose another customer data.

24. **Question:** What does compliance prove?
   **Answer:** Evidence against a framework scope, not absence of vulnerabilities.

25. **Question:** What is incident containment?
   **Answer:** Limit attacker access/damage while preserving recovery evidence.

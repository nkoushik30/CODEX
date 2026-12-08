# Application and Infrastructure Security interview questions and answers

1. **Question:** What is secure by default?
   **Answer:** System begins with restrictive settings and requires explicit authorized enablement.

2. **Question:** What is attack surface reduction?
   **Answer:** Removing unnecessary interfaces, privileges, dependencies and reachable code.

3. **Question:** Why run containers nonroot?
   **Answer:** Limit impact if process or application is compromised.

4. **Question:** What is a read-only filesystem?
   **Answer:** Prevent runtime process from modifying image paths except explicit writable mounts.

5. **Question:** What is a secret?
   **Answer:** Credential or sensitive value granting access or revealing protected information.

6. **Question:** What is OIDC workload federation?
   **Answer:** Exchanging trusted workload identity for short-lived cloud credentials.

7. **Question:** Why isolate PR build jobs?
   **Answer:** Untrusted code should not access trusted secrets or production deployment permissions.

8. **Question:** What is SBOM?
   **Answer:** Machine-readable inventory of software components and versions.

9. **Question:** What is provenance?
   **Answer:** Evidence of source and build process that produced an artifact.

10. **Question:** What is egress control?
   **Answer:** Restricting outbound network destinations from workloads.

11. **Question:** What is cloud IAM least privilege?
   **Answer:** Grant only required actions/resources to scoped principals.

12. **Question:** Why separate deploy and runtime roles?
   **Answer:** Reduce compromise impact and prevent application from altering deployment control.

13. **Question:** What is defense in depth?
   **Answer:** Layered controls reducing reliance on any single safeguard.

14. **Question:** What belongs in security audit?
   **Answer:** Actor, action, target, result, time and correlation with protected integrity.

15. **Question:** Why scan dependencies?
   **Answer:** Identify known vulnerabilities and risky component versions.

16. **Question:** What is vulnerability triage?
   **Answer:** Prioritizing findings by exploitability, exposure, impact and available mitigation.

17. **Question:** What is a compensating control?
   **Answer:** Alternative safeguard when primary fix cannot be deployed immediately.

18. **Question:** Why cap upload sizes?
   **Answer:** Prevent storage, parser and decompression resource exhaustion.

19. **Question:** What is deserialization risk?
   **Answer:** Untrusted encoded objects can trigger unsafe behavior in parsers/runtime.

20. **Question:** How handle build compromise?
   **Answer:** Quarantine artifacts, revoke credentials, inspect provenance and redeploy verified builds.

21. **Question:** Why private endpoints?
   **Answer:** Reduce public network exposure for internal services.

22. **Question:** What is immutable infrastructure?
   **Answer:** Replace versioned instances rather than patching uncontrolled mutable hosts.

23. **Question:** What should security CI validate?
   **Answer:** Tests, dependency/artifact checks, configuration and policy gates with actionable ownership.

24. **Question:** Does a clean scan prove security?
   **Answer:** No; scanners cover limited signatures/configuration and require broader review.

25. **Question:** What is incident evidence preservation?
   **Answer:** Maintain logs/artifacts securely for investigation and response.

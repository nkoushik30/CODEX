# CI/CD for Java Applications interview questions and answers

1. **Question:** What is CI?
   **Answer:** Automated integration/build and validation of changes.

2. **Question:** What is continuous delivery?
   **Answer:** Maintaining tested release-ready artifacts for controlled deployment.

3. **Question:** What is continuous deployment?
   **Answer:** Automatically releasing qualifying changes to production.

4. **Question:** Why build once?
   **Answer:** Ensure the deployed artifact matches tested artifact identity.

5. **Question:** What is artifact digest?
   **Answer:** Immutable content identity for package/image.

6. **Question:** What is canary?
   **Answer:** Gradually expose limited traffic to new version and compare signals.

7. **Question:** What is blue-green?
   **Answer:** Switch traffic between separate old/new environments.

8. **Question:** What is feature flag?
   **Answer:** Runtime control separating deployment from feature exposure.

9. **Question:** Why pin actions/tools?
   **Answer:** Reproducibility and protection against mutable dependency changes.

10. **Question:** What is SBOM?
   **Answer:** Machine-readable inventory of software components.

11. **Question:** What is OIDC in pipeline?
   **Answer:** Federated short-lived identity exchange without long-lived cloud key.

12. **Question:** Why isolate fork jobs?
   **Answer:** Untrusted code can exfiltrate secrets or alter cache/artifacts.

13. **Question:** What is DORA change failure rate?
   **Answer:** Share of deployments causing degraded service or requiring remediation.

14. **Question:** What is flaky test?
   **Answer:** Test whose outcome varies without relevant code change.

15. **Question:** Why not silently rerun all failures?
   **Answer:** Masks instability and can hide real regressions.

16. **Question:** What is contract test?
   **Answer:** Checks provider/consumer interface compatibility.

17. **Question:** What is migration expand/contract?
   **Answer:** Add compatible schema, migrate clients/data, then remove old shape.

18. **Question:** What is rollback trigger?
   **Answer:** Observable condition causing safe revert/traffic shift.

19. **Question:** What is provenance?
   **Answer:** Evidence describing artifact source/build process.

20. **Question:** What is pipeline least privilege?
   **Answer:** Give each job only required credentials/actions.

21. **Question:** Why retain pipeline logs?
   **Answer:** Auditing, debugging and release evidence within defined retention.

22. **Question:** Does green CI guarantee safety?
   **Answer:** No, production conditions and coverage differ.

23. **Question:** How handle vulnerabilities?
   **Answer:** Triage severity/exposure, patch plan and documented exception.

24. **Question:** What is promotion?
   **Answer:** Moving same validated artifact through release environments.

25. **Question:** What is post-deploy verification?
   **Answer:** Check health and service-level signals after rollout.

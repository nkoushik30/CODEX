# Application and Infrastructure Security assessment answer key

1. **Expected answer:** System begins with restrictive settings and requires explicit authorized enablement.
2. **Expected answer:** Removing unnecessary interfaces, privileges, dependencies and reachable code.
3. **Expected answer:** Limit impact if process or application is compromised.
4. **Expected answer:** Prevent runtime process from modifying image paths except explicit writable mounts.
5. **Expected answer:** Credential or sensitive value granting access or revealing protected information.
6. **Expected answer:** Exchanging trusted workload identity for short-lived cloud credentials.
7. **Expected answer:** Untrusted code should not access trusted secrets or production deployment permissions.
8. **Expected answer:** Machine-readable inventory of software components and versions.
9. **Expected answer:** Evidence of source and build process that produced an artifact.
10. **Expected answer:** Restricting outbound network destinations from workloads.
11. **Expected answer:** Grant only required actions/resources to scoped principals.
12. **Expected answer:** Reduce compromise impact and prevent application from altering deployment control.
13. **Expected answer:** Layered controls reducing reliance on any single safeguard.
14. **Expected answer:** Actor, action, target, result, time and correlation with protected integrity.
15. **Expected answer:** Identify known vulnerabilities and risky component versions.
16. **Expected answer:** Prioritizing findings by exploitability, exposure, impact and available mitigation.
17. **Expected answer:** Alternative safeguard when primary fix cannot be deployed immediately.
18. **Expected answer:** Prevent storage, parser and decompression resource exhaustion.
19. **Expected answer:** Untrusted encoded objects can trigger unsafe behavior in parsers/runtime.
20. **Expected answer:** Quarantine artifacts, revoke credentials, inspect provenance and redeploy verified builds.
21. **Expected answer:** Reduce public network exposure for internal services.
22. **Expected answer:** Replace versioned instances rather than patching uncontrolled mutable hosts.
23. **Expected answer:** Tests, dependency/artifact checks, configuration and policy gates with actionable ownership.
24. **Expected answer:** No; scanners cover limited signatures/configuration and require broader review.
25. **Expected answer:** Maintain logs/artifacts securely for investigation and response.
26. **Expected answer:** Bound size/type, store outside web root, scan safely, isolate parser and authorize access to uploaded object.
27. **Expected answer:** Validate schema/length, parameterize queries, apply rate limits and bound CPU/memory/decompression.
28. **Expected answer:** Use short-lived federated credentials, secret scanning, protected environments and least privilege.
29. **Expected answer:** Use minimal pinned image, nonroot user, read-only filesystem, dropped capabilities and resource limits.
30. **Expected answer:** Restrict ingress/egress by service identity, private endpoints and explicit destination allowlists.

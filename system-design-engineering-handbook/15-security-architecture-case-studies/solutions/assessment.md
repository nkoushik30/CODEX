# Security Architecture Case Studies assessment answer key

1. **Expected answer:** Applied threat and control analysis for a concrete system and context.
2. **Expected answer:** Explicit assets, flows, actors, trust boundaries, scale and operational constraints.
3. **Expected answer:** Risk remaining after planned controls are applied.
4. **Expected answer:** Controls preventing one customer from accessing or affecting another tenant.
5. **Expected answer:** They copy sensitive source data and can leak it through search or cache.
6. **Expected answer:** Reusing a previously valid signed event to repeat a side effect.
7. **Expected answer:** Verify signature/time and enforce idempotency on event/action identifiers.
8. **Expected answer:** Elevated internal access to customer resources requiring narrow approval/audit.
9. **Expected answer:** Scope of systems/data affected by a compromised identity or component.
10. **Expected answer:** Limit build compromise from gaining production runtime authority.
11. **Expected answer:** Explicit acceptance/mitigation of remaining threat by accountable owner.
12. **Expected answer:** Alternative measure reducing risk while primary fix is unavailable.
13. **Expected answer:** Positive-path validation misses broken access control.
14. **Expected answer:** Events enabling detection and investigation of security-relevant behavior.
15. **Expected answer:** Decision record for controls, alternatives, risks, assumptions and owners.
16. **Expected answer:** Exercise demonstrating restoration of access/data/service under stated conditions.
17. **Expected answer:** Restricting collection and retention to needed information.
18. **Expected answer:** Restrict write/delete and use protected storage/monitoring with retention controls.
19. **Expected answer:** Artifact cryptographically linked to trusted builder/source identity.
20. **Expected answer:** Avoid derived search/cache exposing data beyond source permissions.
21. **Expected answer:** Trigger, containment, revocation, evidence, communications and recovery checks.
22. **Expected answer:** Description of malicious or unintended use path and expected safeguard.
23. **Expected answer:** Assess impact, likelihood, exposure and control feasibility.
24. **Expected answer:** No; it provides design reasoning until implementation and evidence are tested.
25. **Expected answer:** Observable, repeatable expected outcome tied to a threat/control.
26. **Expected answer:** Map tenant data and admin paths, test object-level isolation, cache/search filtering, support access and audit.
27. **Expected answer:** Define authn/authz, input bounds, rate limits, abuse controls, secret handling, telemetry and incident response.
28. **Expected answer:** Minimize sensitive scope, isolate payment credentials, authenticate callbacks, prevent replay and reconcile/audit transactions.
29. **Expected answer:** Separate accounts/projects, deploy/runtime identities, network, key permissions, logs and recovery.
30. **Expected answer:** Verify signed payload, timestamp/replay, idempotency, allowlist event types and isolate processing.

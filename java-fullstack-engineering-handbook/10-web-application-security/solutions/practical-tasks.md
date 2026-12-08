# Web Application Security practical task solutions

1. **Expected approach:** Identify asset, caller, trust boundary, object authorization, CSRF/XSS/injection risks and mitigations.
2. **Expected approach:** Use allowlisted formats/ranges and prepared statements; input validation does not replace parameterization.
3. **Expected approach:** Use context-specific encoding and safe templating; HTML escaping is insufficient for script contexts.
4. **Expected approach:** Try cross-user identifiers and assert server denies both reads and mutations.
5. **Expected approach:** Rotate on login/privilege change, set secure cookie attributes, expire server state and validate logout.
6. **Expected approach:** Use anti-CSRF token/origin checks and safe methods; test cross-site forged request.
7. **Expected approach:** Restrict destinations, validate DNS/IP after resolution and redirects, enforce egress rules and block private metadata targets.
8. **Expected approach:** Use policy appropriate to application assets; test report-only then enforce without relying on headers as sole XSS defense.
9. **Expected approach:** Use managed secret/key store, least privilege, audit and rotation; scrub logs/artifacts.
10. **Expected approach:** Bound body/headers/work and sensitive operation rate; return stable safe rejection and observe abuse.
11. **Expected approach:** Cover unauthenticated, unauthorized, malformed, expired, CSRF, redirect and sensitive error cases.
12. **Expected approach:** The return URL allowlist test is one narrow control, not an application security audit.

# Web Application Security

Web security protects identities, data and actions across browser, server and infrastructure boundaries. Apply defense in depth: secure defaults, least privilege, server-side validation, output encoding, authentication, authorization, CSRF defenses, safe sessions, dependency hygiene and logging. This chapter covers common OWASP risks including injection, XSS, CSRF, access control failures, SSRF, insecure deserialization and misconfiguration.

## Input, output and access control

Validate inputs by type, range, format, size and business context; validation is not a substitute for parameterized SQL or context-aware output encoding. Encode untrusted output for HTML, attribute, JavaScript, CSS or URL contexts. Enforce authorization on every server operation and object; hide/show UI controls is not security. Use CSRF tokens and origin controls for cookie-authenticated state changes. Use secure session IDs, rotation, expiry, HttpOnly/Secure/SameSite policy and safe logout.

## Network and deployment controls

Restrict CORS; it does not authorize. Defend SSRF with allowlisted destinations, resolved-address checks and egress policy; block metadata/private ranges where appropriate. Use TLS, security headers/CSP, request limits and safe error responses. Keep secrets out of source/logs and manage rotation. Pin and scan dependencies, patch runtimes and use least-privilege service identities. Rate-limit sensitive actions and detect abuse.

## Verification

Threat-model trust boundaries and assets. Test negative authorization, malformed input, encoding, CSRF, SSRF redirects/DNS rebinding, session fixation and error leakage. Run static/dynamic/dependency checks and review findings. The local fixture tests a return-URL allowlist only; it is not a security audit. References: [OWASP Top 10](https://owasp.org/www-project-top-ten/), [OWASP ASVS](https://owasp.org/www-project-application-security-verification-standard/), [OWASP Cheat Sheets](https://cheatsheetseries.owasp.org/).

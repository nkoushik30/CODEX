# Identity Systems practical task solutions

1. **Solution:** Choose OIDC/OAuth2/SAML per clients and trust; define issuer, audience, redirect, key rotation and lifecycle.
2. **Solution:** Use unique service principal, short-lived scoped token, audience restriction and automated rotation.
3. **Solution:** Define principal/resource/action/scope and inheritance; default deny and audit privilege changes.
4. **Solution:** Check action on concrete resource at service/data boundary using trusted claims and policy version.
5. **Solution:** Balance exposure window with refresh/revocation architecture; never rely only on client logout.
6. **Solution:** Use Secure, HttpOnly, SameSite, narrow domain/path, rotation and CSRF controls.
7. **Solution:** Publish overlapping keys, validate key IDs and issuer/audience, rotate with rollback and cache expiry.
8. **Solution:** Mutual TLS or signed tokens with workload identity, least privilege, replay bounds and audit.
9. **Solution:** Bind delegated authority/audience and resource context; do not reuse service-wide privilege for caller actions.
10. **Solution:** Record actor, target, scope, before/after, request correlation, time and protected storage.
11. **Solution:** Define bounded token/key cache, fail-closed sensitive paths and safe recovery; avoid insecure fallback.
12. **Solution:** Cover cross-tenant, privilege escalation, expired/revoked token, wrong audience and malformed claims.

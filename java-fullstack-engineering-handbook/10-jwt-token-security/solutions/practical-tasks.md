# JWT and Token Security practical task solutions

1. **Expected approach:** Use a maintained JWT library and explicit algorithm allowlist; verify signature and exact issuer/audience/token type.
2. **Expected approach:** Apply small bounded skew and validate exp/nbf/iat semantics; test boundary seconds.
3. **Expected approach:** Map known key IDs through trusted configuration/JWKS, overlap keys during rotation and reject unknown IDs.
4. **Expected approach:** Keep access tokens short-lived, rotate refresh tokens, detect reuse and store/revoke according to threat model.
5. **Expected approach:** Keep only minimal non-sensitive claims; signed payload is readable unless separately encrypted.
6. **Expected approach:** Treat subject as identity, then enforce current permissions and resource ownership.
7. **Expected approach:** Choose short expiry, denylist/session state or versioning from immediacy/security tradeoff.
8. **Expected approach:** Avoid URL/local storage exposure where possible; use secure HttpOnly cookies with CSRF defenses when cookie-based.
9. **Expected approach:** Cover invalid signature/alg, issuer/audience, expiry/not-before, unknown key and rotated-key overlap.
10. **Expected approach:** Use managed key service/secret binding with access audit, rotation and least privilege.
11. **Expected approach:** Use nonce/idempotency or server-side one-time token state; JWT signature alone does not prevent replay.
12. **Expected approach:** It validates claim values only and does not parse or cryptographically verify a JWT.

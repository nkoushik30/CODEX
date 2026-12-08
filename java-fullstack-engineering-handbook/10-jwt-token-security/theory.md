# JWT and Token Security

JSON Web Tokens (JWTs) are signed or encrypted representations of claims. A signed JWT is generally readable by its holder; signing provides integrity, not confidentiality. Token validation must check cryptographic algorithm, signature, issuer, audience, time claims and application-specific authorization. This chapter covers access/refresh tokens, key rotation, expiry, revocation, storage, replay and operational controls.

## Validation and key management

Use a maintained library and an explicit algorithm allowlist; never trust the token header to choose an arbitrary algorithm/key source. Validate signature, issuer, audience, not-before/expiry with bounded clock skew and expected token type. Use asymmetric signing or managed keys where appropriate; rotate keys with `kid` mapping and overlap window. Keep signing keys in a secret/key management service and audit use.

## Claims and lifecycle

Keep claims minimal and non-sensitive. Treat `sub` as identity, not proof of resource permission. Check authorization against current policy where revocation or role changes matter. Short access-token lifetime limits exposure but does not provide immediate revocation. Refresh-token rotation, reuse detection and revocation state need careful storage. Avoid putting bearer tokens in URLs or logs; use secure transport and appropriate cookie/header storage. Browser cookie authentication requires CSRF controls.

## Threats and testing

Defend against algorithm confusion, key substitution, issuer/audience confusion, replay, leakage, stale authorization and unsafe clock handling. Test malformed, expired, future, wrong-audience, wrong-issuer, unknown-key and rotated-key cases. The local fixture validates claim fields/expiry arithmetic only; it does not verify JWT signatures. References: [RFC 7519](https://www.rfc-editor.org/rfc/rfc7519), [RFC 8725 JWT Best Current Practices](https://www.rfc-editor.org/rfc/rfc8725), [OWASP JWT Cheat Sheet](https://cheatsheetseries.owasp.org/cheatsheets/JSON_Web_Token_for_Java_Cheat_Sheet.html).

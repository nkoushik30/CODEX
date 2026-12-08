# OAuth 2.0 and OpenID Connect practical task solutions

1. **Expected approach:** Use authorization code with PKCE, exact registered redirect, state and OIDC nonce; do not embed a client secret.
2. **Expected approach:** Use client credentials with scoped service identity and short-lived tokens; no user identity is implied.
3. **Expected approach:** Require exact registered URI and one-time unpredictable state bound to the browser session.
4. **Expected approach:** Check signature/algorithm, issuer, audience, expiry, nonce and token type via trusted issuer metadata/JWKS.
5. **Expected approach:** Use ID token for client authentication claims; resource server validates access token intended for its audience.
6. **Expected approach:** Issue new token on use, revoke prior token and detect reuse with protected server-side state.
7. **Expected approach:** Use secure transport, avoid URL/local storage leaks, and pair cookies with CSRF defenses if used.
8. **Expected approach:** Use trusted JWKS from configured issuer with bounded refresh; reject unknown/untrusted key source.
9. **Expected approach:** Ask only for operations needed and enforce current resource authorization independently.
10. **Expected approach:** Define local session clearing, provider end-session semantics, refresh revocation and access-token expiry/revocation window.
11. **Expected approach:** Use PKCE verifier/challenge and reject code exchange without matching verifier.
12. **Expected approach:** It tests exact redirect and one-time state only; no token issuance or signature validation occurs.

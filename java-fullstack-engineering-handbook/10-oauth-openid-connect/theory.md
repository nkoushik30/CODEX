# OAuth 2.0 and OpenID Connect

OAuth 2.0 is an authorization framework; OpenID Connect (OIDC) adds an identity layer. Tokens have roles and audiences: an ID token is for the client to learn authentication claims, while an access token authorizes calls to a resource server. This chapter covers authorization code with PKCE, client credentials, redirect validation, state/nonce, scopes, refresh tokens, discovery, JWKS, consent and threat boundaries.

## Select the flow

Use authorization code with PKCE for browser/native user sign-in; keep client secrets out of public clients. Use client credentials for service-to-service access when there is no user. Avoid implicit flow and resource-owner password credentials for new systems. Register exact redirect URIs, validate `state` against CSRF, and validate OIDC `nonce` in the ID token to bind the response to the authentication request.

## Tokens and identity

Validate issuer, audience, signature, expiration and token type. Do not accept an ID token as an API access token. Request least-privilege scopes and authorize current resource access separately. Keep refresh tokens protected, rotate/revoke them and detect reuse. Discovery/JWKS endpoints must be bound to a trusted issuer; never fetch a key URL chosen by an untrusted token. Provider metadata and key rotation need operational handling.

## Threats and implementation

Protect against redirect URI manipulation, state/nonce omission, open redirect, code interception, token leakage, mix-up and confused-deputy errors. Use TLS, secure storage and redacted logs. The local fixture validates exact redirect allowlisting and one-time state consumption only; it is not an OAuth client or OIDC verifier. References: [RFC 6749](https://www.rfc-editor.org/rfc/rfc6749), [RFC 7636 PKCE](https://www.rfc-editor.org/rfc/rfc7636), [OpenID Connect Core](https://openid.net/specs/openid-connect-core-1_0.html), [OAuth Security BCP](https://www.rfc-editor.org/rfc/rfc9700).

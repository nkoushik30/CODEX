# OAuth 2.0, OpenID Connect, SAML and token validation

OAuth 2.0 is an authorization framework: a client obtains limited access to a resource using an authorization grant. OpenID Connect adds an identity layer on top of OAuth 2.0, including an ID token and standardized identity claims. SAML is a federation protocol often used for browser-based enterprise single sign-on. These protocols have different artifacts and purposes; do not treat every bearer token as proof of identity.

```mermaid
sequenceDiagram
  participant U as User agent
  participant C as Client
  participant I as Identity provider
  participant A as API
  U->>C: Request sign-in
  C->>I: Authorization request (protected redirect flow)
  I->>U: Authenticate and obtain consent/policy decision
  U->>C: Authorization response
  C->>I: Exchange code using client authentication / PKCE
  I-->>C: Tokens
  C->>A: Access token for API
  A->>A: Validate issuer, audience, signature, time and scopes
```

Use current provider/library guidance for redirect URI matching, state, nonce, PKCE, client authentication, issuer/audience validation, key rotation and token lifetimes. An API must validate tokens and enforce object/function authorization on every request. A decoded JWT is only readable data; signature validation and claim checks are mandatory. Do not put secrets or unnecessary personal information in browser-visible tokens.

## Session and lifecycle

Refresh tokens are higher-value credentials and need rotation/reuse detection appropriate to the provider. Revoke sessions after account compromise. Cookie-based sessions need secure transport, HttpOnly, appropriate SameSite policy, unpredictable identifiers and server-side authorization. Logout UI alone may not revoke every issued token.

## Exercise

Draw a sign-in flow for an application and API. Mark the relying party, authorization server and resource server. List the exact token checks and what happens on expired issuer keys.

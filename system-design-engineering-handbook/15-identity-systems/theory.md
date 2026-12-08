# Identity Systems

Identity architecture establishes who or what is making a request and what it may do. Authentication and authorization are separate checks; possession of a valid token does not imply permission to every object or tenant. Identity flows must preserve trust boundaries across browser, API, service and data layers.

## Human identity and federation

Use established protocols such as OpenID Connect for authentication and OAuth 2.0 for delegated API access; integrate enterprise SAML where required. Validate signature, issuer, audience, expiry, nonce/state and redirect URI. Protect browser sessions with secure cookie flags, rotation and CSRF defenses. Scope tokens narrowly and keep secrets out of URLs/logs. Account provisioning/deprovisioning and role changes need lifecycle ownership and audit.

## Service identity and authorization

Give each workload a distinct identity. Prefer short-lived federated credentials, audience restriction and least privilege over shared long-lived keys. Enforce action on the concrete resource at trusted service/data boundaries. Derive tenant identity from verified claims, default deny and test cross-tenant access, privilege escalation and stale sessions. Avoid confused-deputy behavior by binding delegated authority to the caller, action and resource.

## Key lifecycle and incidents

Rotate signing keys with overlapping JWKS publication and bounded caches; validate key ID, issuer and audience. Plan revocation and refresh-token response, identity-provider outages and compromise recovery. Logs capture actor, resource, action, result and correlation while excluding tokens/secrets. Monitor failed authentication, privilege changes and anomalous service identity use.

## References

- [OAuth 2.0 Security Best Current Practice (RFC 9700)](https://www.rfc-editor.org/rfc/rfc9700.html)
- [OpenID Connect Core](https://openid.net/specs/openid-connect-core-1_0.html)
- [NIST SP 800-63B](https://pages.nist.gov/800-63-4/sp800-63b.html)
- [NIST SP 800-207](https://csrc.nist.gov/pubs/sp/800/207/final)

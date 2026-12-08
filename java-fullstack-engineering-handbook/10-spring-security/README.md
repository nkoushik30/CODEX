# Spring Security, tokens and resource authorization

An HTTP security filter chain applies authentication and authorization before MVC. Configure a default deny rule, authorize each operation and scope record reads and mutations to the authenticated actor or tenant. An access token audience identifies the resource it targets. Verify issuer and audience under your API's policy, signature, expiration and not-before, and convert narrow scopes to operation checks. OAuth authorization code with PKCE and OpenID Connect cover distinct delegated access and identity needs. Static demonstration tokens are suitable only for bounded local exercises. Real deployments use an identity provider and a revocation, expiration and rotation policy.

CSRF exploits browser state automatically attached to requests and matters for sessions or other ambient credentials. Sending a bearer header deliberately has different CSRF exposure, while XSS can still steal client-accessible secrets. CORS is a browser access policy and does not authorize requests from other clients. Use a narrow origin policy when needed, parameterized SQL for values, safe output encoding and dedicated authentication error tests. A key identifier is not itself authorization. Avoid logging passwords, full tokens or raw account records.

## Interview and revision

Explain which problem CORS, CSRF controls, token signatures and record authorization each address.

## Practice

Complete the [guided and independent exercises](PRACTICE.md), then compare with the [worked solution](SOLUTIONS.md).

## References

Supporting source locations accessed on 2026-12-08. Reference versions support the cited mechanism areas and do not constitute a verified compatibility matrix for later integration exercises.

- [Spring Security 6.5 Servlet architecture](https://raw.githubusercontent.com/spring-projects/spring-security/6.5.x/docs/modules/ROOT/pages/servlet/architecture.adoc)
- [OWASP authorization guidance](https://raw.githubusercontent.com/OWASP/CheatSheetSeries/master/cheatsheets/Authorization_Cheat_Sheet.md)
- [Microsoft Entra token audience and validation](https://raw.githubusercontent.com/MicrosoftDocs/entra-docs/main/docs/identity-platform/access-tokens.md)

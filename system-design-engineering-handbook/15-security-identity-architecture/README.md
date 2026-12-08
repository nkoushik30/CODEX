# Security boundaries, identity and cryptography

Identify assets, actor classes, data flows and trust boundaries. Authentication establishes identity, while authorization decides whether that identity can perform an operation on the named resource. Apply authorization at the service that owns the data. A gateway check helps reduce exposure but backend work can otherwise be invoked through internal paths or reused incorrectly. Deny by default, validate scope every time, and keep audit logs protected and limited to necessary data. Prevent confused deputy problems by using narrowly scoped downstream credentials and preserving the authorized tenant.

OAuth defines delegated access. OpenID Connect adds identity information for clients. An API that accepts tokens verifies signatures, trusted issuer, intended audience and valid time window and applies operation scopes separately. A JWT can contain readable claims. Encryption protects confidentiality, while hashing and MAC/signature schemes give distinct authenticity and integrity properties. Password storage needs a vetted adaptive password hashing algorithm and per-password salt. TLS secures traffic in transit. Key rotation requires overlap planning, bounded key caching and a recovery path.

## Interview and revision

Distinguish accepting a cryptographically valid token from checking that this endpoint and this resource are authorized.

## Practice

Complete the [guided and independent exercises](PRACTICE.md), then compare with the [worked solution](SOLUTIONS.md).

## References

Supporting source locations accessed on 2026-12-08. Reference versions support the cited mechanism areas and do not constitute a verified compatibility matrix for later integration exercises.

- [OWASP authorization guidance](https://raw.githubusercontent.com/OWASP/CheatSheetSeries/master/cheatsheets/Authorization_Cheat_Sheet.md)
- [Microsoft Entra token audience and validation](https://raw.githubusercontent.com/MicrosoftDocs/entra-docs/main/docs/identity-platform/access-tokens.md)
- [HTTP Semantics specification source](https://raw.githubusercontent.com/httpwg/http-core/main/rfc9110.xml)

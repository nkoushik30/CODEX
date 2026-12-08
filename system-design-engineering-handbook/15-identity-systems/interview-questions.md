# Identity Systems interview questions and answers

1. **Question:** What is authentication?
   **Answer:** Verifying an identity or principal.

2. **Question:** What is authorization?
   **Answer:** Deciding whether a principal may perform an action on a resource.

3. **Question:** What is OAuth 2.0?
   **Answer:** Delegated authorization framework for token-based access.

4. **Question:** What is OpenID Connect?
   **Answer:** Identity layer built on OAuth 2.0 for authentication.

5. **Question:** What is SAML?
   **Answer:** XML-based federation protocol commonly used for enterprise identity.

6. **Question:** What is an access token audience?
   **Answer:** Intended resource/service recipient of a token.

7. **Question:** Why validate issuer?
   **Answer:** Ensure token was issued by trusted identity authority.

8. **Question:** What is least privilege?
   **Answer:** Minimum permission necessary for a principal and duration.

9. **Question:** What is workload identity?
   **Answer:** Identity assigned to a software service/process.

10. **Question:** Why short-lived credentials?
   **Answer:** Reduce impact window and dependence on manual rotation.

11. **Question:** What is RBAC?
   **Answer:** Role-based access control mapping roles to permissions.

12. **Question:** What is ABAC?
   **Answer:** Attribute-based decisions using principal/resource/context attributes.

13. **Question:** What is default deny?
   **Answer:** Reject access unless policy explicitly allows it.

14. **Question:** What is token revocation challenge?
   **Answer:** Distributed resources may cache valid tokens/keys until expiry.

15. **Question:** What is confused deputy?
   **Answer:** Privileged service misuses its authority on behalf of an insufficiently authorized caller.

16. **Question:** What is mTLS?
   **Answer:** Mutual certificate-based authentication between both TLS endpoints.

17. **Question:** What is a refresh token?
   **Answer:** Credential used to obtain new access tokens under controlled policy.

18. **Question:** Why secure cookies?
   **Answer:** Reduce script access, transport exposure and cross-site request risk.

19. **Question:** What is SameSite?
   **Answer:** Cookie policy controlling cross-site sending behavior.

20. **Question:** What is a JWKS?
   **Answer:** Set of public keys used to validate signed tokens.

21. **Question:** How rotate signing keys?
   **Answer:** Publish/overlap trusted keys, migrate issuers, expire caches and retire old key safely.

22. **Question:** Why check object authorization?
   **Answer:** A valid user identity does not imply access to every resource.

23. **Question:** What is session fixation?
   **Answer:** Attacker causes victim to authenticate using an attacker-known session identifier.

24. **Question:** What should auth audit record?
   **Answer:** Actor, target, action, scope, outcome, time and correlation without exposing secrets.

25. **Question:** How handle IdP outage?
   **Answer:** Use explicit bounded safe policy; fail closed for sensitive authorization.

# JWT and Token Security assessment answer key

1. **Expected answer:** Integrity/authenticity under key trust, not payload confidentiality.
2. **Expected answer:** It prevents a token intended for another relying service from being accepted here.
3. **Expected answer:** Selecting a trusted verification key during rotation; do not trust arbitrary key URLs from token headers.
4. **Expected answer:** No; bearer tokens can be replayed until expiry/revocation unless additional controls apply.
5. **Expected answer:** Identity does not establish current action/resource permission.
6. **Expected answer:** Integrity/authenticity under key trust, not payload confidentiality.
7. **Expected answer:** It prevents a token intended for another relying service from being accepted here.
8. **Expected answer:** Selecting a trusted verification key during rotation; do not trust arbitrary key URLs from token headers.
9. **Expected answer:** No; bearer tokens can be replayed until expiry/revocation unless additional controls apply.
10. **Expected answer:** Identity does not establish current action/resource permission.
11. **Expected answer:** Integrity/authenticity under key trust, not payload confidentiality.
12. **Expected answer:** It prevents a token intended for another relying service from being accepted here.
13. **Expected answer:** Selecting a trusted verification key during rotation; do not trust arbitrary key URLs from token headers.
14. **Expected answer:** No; bearer tokens can be replayed until expiry/revocation unless additional controls apply.
15. **Expected answer:** Identity does not establish current action/resource permission.
16. **Expected answer:** Integrity/authenticity under key trust, not payload confidentiality.
17. **Expected answer:** It prevents a token intended for another relying service from being accepted here.
18. **Expected answer:** Selecting a trusted verification key during rotation; do not trust arbitrary key URLs from token headers.
19. **Expected answer:** No; bearer tokens can be replayed until expiry/revocation unless additional controls apply.
20. **Expected answer:** Identity does not establish current action/resource permission.
21. **Expected answer:** Integrity/authenticity under key trust, not payload confidentiality.
22. **Expected answer:** It prevents a token intended for another relying service from being accepted here.
23. **Expected answer:** Selecting a trusted verification key during rotation; do not trust arbitrary key URLs from token headers.
24. **Expected answer:** No; bearer tokens can be replayed until expiry/revocation unless additional controls apply.
25. **Expected answer:** Identity does not establish current action/resource permission.
26. **Expected answer:** Use a maintained JWT library and explicit algorithm allowlist; verify signature and exact issuer/audience/token type.
27. **Expected answer:** Apply small bounded skew and validate exp/nbf/iat semantics; test boundary seconds.
28. **Expected answer:** Map known key IDs through trusted configuration/JWKS, overlap keys during rotation and reject unknown IDs.
29. **Expected answer:** Keep access tokens short-lived, rotate refresh tokens, detect reuse and store/revoke according to threat model.
30. **Expected answer:** Keep only minimal non-sensitive claims; signed payload is readable unless separately encrypted.

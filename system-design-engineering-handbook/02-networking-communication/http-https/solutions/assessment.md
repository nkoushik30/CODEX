# HTTP and HTTPS assessment key

1. Method, target, version, fields and optional content.
2. Content-Type describes the representation; framing carries message boundaries/length.
3. Intended method semantics do not request a state change.
4. Repeating has the same intended effect, though response bytes can differ.
5. GET safe/idempotent; PUT and DELETE idempotent; POST not inherently; PATCH depends on contract.
6. Persist a unique key, request fingerprint and outcome atomically; replay same result and reject conflicting payload.
7. Resource created; accepted but possibly pending; successful response without content.
8. Cached representation remains valid after conditional request.
9. 401 needs valid authentication; 403 refuses the authenticated/understood request.
10. State conflict; rate limit.
11. Bad gateway; unavailable; gateway timeout.
12. Validate representation freshness/identity with conditional requests.
13. Request fields select separate response variants in cache.
14. no-store forbids storage; no-cache permits storage but requires validation before reuse.
15. It bounds combined connection, response, fan-out and retries within caller budget.
16. Transient classification, idempotency check, attempt cap, jittered backoff, deadline, Retry-After, concurrency limits and circuit breaking.
17. The server may have committed even if response did not arrive.
18. Honor within remaining deadline and retry budget; do not extend caller deadline unboundedly.
19. Confidentiality, integrity and server authentication when trust/hostname validation succeeds.
20. Connecting to an endpoint presenting a certificate for a different host.
21. No; application authorization is separate.
22. Backend traffic may be plaintext or peer identity may be lost; define and secure each hop.
23. Multiplexed streams over binary framing on a connection.
24. QUIC over UDP.
25. Incorrect keying or directives can reuse one user's response for another.
26. Authorization headers, cookies, tokens, secret query values and sensitive bodies.
27. Transport may retry delivery, but business side effects require idempotence/deduplication guarantees.
28. Atomically store and replay the original outcome for same key/payload; reject key reuse with different payload.
29. Real network, protocol framing, certificate validation, proxy/cache behavior and production latency.
30. Reproducible unit tests plus integration across client, proxy/cache and TLS endpoint, failure injection, privacy isolation and load/deadline evidence. Design-specific production claims need measured deployment evidence.

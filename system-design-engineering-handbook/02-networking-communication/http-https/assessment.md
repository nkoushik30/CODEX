# HTTP and HTTPS assessment

Answer before consulting the [key](solutions/assessment.md).

1. Name the main parts of an HTTP request.
2. Distinguish representation metadata from message framing.
3. Define safe semantics.
4. Define idempotent semantics.
5. Classify GET, PUT, DELETE, POST and PATCH at a high level.
6. Explain a durable idempotency-key contract.
7. Interpret 201, 202 and 204.
8. Interpret 304.
9. Distinguish 401 from 403.
10. Interpret 409 and 429.
11. Interpret 502, 503 and 504.
12. What is an ETag used for?
13. What does Vary change for caches?
14. Contrast no-store and no-cache.
15. Why is an overall deadline needed?
16. List retry controls that prevent amplification.
17. What ambiguity follows a write timeout?
18. How should clients treat Retry-After?
19. What security properties does TLS provide in a validated HTTPS connection?
20. What does certificate hostname verification prevent?
21. Does HTTPS authorize application access?
22. What risk follows TLS termination at a proxy?
23. State a key HTTP/2 characteristic.
24. State HTTP/3 transport.
25. How can private data leak through a shared cache?
26. Name secrets that should not appear in HTTP logs.
27. What distinguishes transport-level retry from business retry safety?
28. How should a payment service handle duplicate keyed requests?
29. What does the local policy fixture omit?
30. What evidence is required to validate this design?

## Completion check

Run the policy tests and design an integration test across a real client, proxy/cache and TLS endpoint. State the limits of unit policy checks.

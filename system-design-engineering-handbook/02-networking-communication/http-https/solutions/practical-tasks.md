# HTTP and HTTPS practical task answers

1. Request method/target/version and fields precede optional content; response version/status/reason and fields precede optional content. Framing is version-specific.
2. GET is safe/idempotent; PUT and DELETE are idempotent but not safe; POST and PATCH are not universally idempotent. Actual application contract matters.
3. Client generates a unique stable key per logical payment; server durably binds key to payload/result atomically and replays same outcome. Define retention, conflict response and payload mismatch behavior.
4. 201 created resource; 202 accepted async work; 204 success without body; 304 reuse validated cache; 401 authenticate; 403 deny; 409 resolve conflict; 429 back off; 503 retry cautiously; 504 dependency timed out with uncertain work outcome.
5. Bound DNS/connect, TLS handshake and first/complete response plus an overall deadline shorter than caller budget; propagate remaining time downstream.
6. Exponential capped delay plus random jitter, attempt/deadline cap, and valid Retry-After; avoid multiplying retries across layers.
7. Server may have committed before response loss. Reconcile by idempotency key or operation lookup before resubmitting non-idempotent work.
8. Include language selection in cache key via correct `Vary: Accept-Language`; use ETag and conditional requests. Verify CDN honors fields.
9. Default private/no-store unless explicit safe shared-cache contract, authorization handling and cache key prevent cross-user leakage.
10. Validate chain, hostname, validity and trust roots. Rotate with overlapping trust/served certs and monitor handshake failures across clients.
11. Mark each network segment; encrypt backend hops when threat model or policy requires it. Verify peer identity and avoid trusting forwarded headers from arbitrary sources.
12. Log trace ID, route template, status, durations, retry count and dependency name; redact tokens, cookies, query secrets and bodies.

# Production Frontend Development

Production frontend work balances responsiveness, reliability, security, accessibility and deployability. Optimize measured user journeys rather than isolated bundle statistics; a fast first paint followed by a frozen main thread is still a poor experience.

## Performance and resilience

Track Core Web Vitals and route-level budgets on representative devices and network conditions. Reduce unnecessary JavaScript, split code by route/interaction, compress assets and cache immutable versioned files. Defer noncritical work without delaying essential controls. Avoid long main-thread tasks; profile before moving work to workers. Use responsive images, explicit dimensions and font loading strategy to reduce layout shifts. Handle offline/slow networks with bounded requests, cancellation, retries appropriate to idempotency and clear user feedback.

## Security and privacy

Keep secrets out of bundles and source maps; treat every browser input and response as untrusted. Use framework escaping and safe DOM APIs. Apply CSP and security headers where supported, but do not treat them as substitutes for safe rendering. Protect cookie-authenticated mutations against CSRF and enforce authorization on the server. Avoid collecting/logging unnecessary personal data; configure telemetry, retention and consent intentionally.

## Delivery and operations

Deploy immutable assets with cache headers and compatible HTML/API versioning. Use staged rollout, health/error telemetry and rollback paths. Source maps can aid debugging but should follow a deliberate access policy. Test production build output, browser compatibility, accessibility, route refresh/deep links and failure paths. Measure real-user performance and error rates after release. References: [web.dev Core Web Vitals](https://web.dev/articles/vitals), [MDN performance](https://developer.mozilla.org/en-US/docs/Web/Performance), [OWASP CSP Cheat Sheet](https://cheatsheetseries.owasp.org/cheatsheets/Content_Security_Policy_Cheat_Sheet.html), [W3C WCAG 2.2](https://www.w3.org/TR/WCAG22/).

The lab compares numeric route metrics with explicit budgets. It is a policy check only; it does not measure a browser or determine user experience.

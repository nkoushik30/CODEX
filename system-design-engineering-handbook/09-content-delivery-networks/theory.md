# Content Delivery Networks

A CDN caches or proxies content near users to reduce latency and origin load. Correctness depends on cache key, TTL, invalidation, origin behavior, geography, security and stale-content tolerance. This chapter covers static/dynamic content, cache-control, origin shield, signed URLs/cookies, purge/versioning, edge functions, TLS, DDoS protection, cache fragmentation and observability.

## Cache key and freshness

Cache keys commonly include scheme/host/path and selected query/header/cookie values. Including too many dimensions fragments cache; omitting meaningful dimensions can leak personalized content. Define which cookies/headers affect representation. Use immutable versioned asset URLs for long TTL; use revalidation/short TTL/purge for mutable content. `Vary` and cache-control must match origin semantics.

## Security and origin protection

Restrict origin access to CDN paths or authenticated origin requests. Use signed URLs/cookies for private content and define expiry/key rotation. Prevent cache poisoning by normalizing inputs and ensuring origin and edge parse requests consistently. Do not cache user-specific responses publicly. Origin shield reduces duplicate misses but cannot replace capacity planning. Edge code needs bounded execution and secure secrets.

## Operations

Measure hit ratio by content class, origin offload, TTFB, stale errors, purge propagation, cache key cardinality, edge errors and origin saturation. Test bypasses, query variants, cookies, regional outage and purge delay. A high aggregate hit ratio can hide cache misses on expensive paths. The local fixture normalizes safe query keys only; it does not emulate a CDN. References: [MDN HTTP caching](https://developer.mozilla.org/en-US/docs/Web/HTTP/Caching), [CloudFront caching](https://docs.aws.amazon.com/AmazonCloudFront/latest/DeveloperGuide/Expiration.html), [RFC 9111 HTTP Caching](https://www.rfc-editor.org/rfc/rfc9111).

# System Design Case Studies for Java Engineers

Case studies practice applying requirements, APIs, models, architecture, reliability and operations to one domain. Each design must state workload assumptions and correctness invariants; diagrams alone are insufficient. The examples below are starting points, not universal blueprints.

## E-commerce checkout and order lifecycle

Separate catalog, cart, inventory, payment and order ownership. Checkout uses idempotency key and reserves inventory with conditional transaction/lease; payment authorization/capture and fulfillment coordinate as a durable saga. Outbox publishes order events; inbox deduplicates consumers. State transitions are explicit; reconciliation handles ambiguous provider outcomes. Use cache for catalog with freshness policy, not authoritative inventory. Monitor conversion, reservation expiry, payment mismatch, queue lag and order age. Protect card data through provider/tokenization and least privilege.

## Real-time collaboration/notification service

Define message semantics (accepted, delivered, read), per-conversation ordering, offline sync, retention and presence freshness. WebSocket gateways hold connections; durable message store is source of truth, pub/sub distributes live events, push notification handles disconnected users. Partition by conversation/user and protect hot rooms. Idempotent client sequence IDs and cursor-based sync reconcile reconnect. Backpressure slow consumers and bound fanout. Multi-region routing needs home-region or conflict policy.

## Media upload and processing

Client obtains scoped upload authorization, sends large object directly to object storage, and completion event starts asynchronous validation/transcode. Use multipart upload, checksum, size/type verification, malware scan, quarantine and lifecycle. Jobs are idempotent, versioned and monitored for backlog/age. CDN serves approved outputs with cache invalidation/privacy rules. Define retry/DLQ, source retention, deletion propagation and recovery. Avoid passing media through API tier unnecessarily.

## Interview deliverable

For each case: clarify scope; quantify read/write/size/peak; define API/data ownership; draw baseline; trace normal/failure; identify scale bottleneck; add security and operations; compare alternatives. Provide capacity ranges, SLOs, RTO/RPO, test plan and open questions.

## References

- [AWS prescriptive guidance: transactional outbox](https://docs.aws.amazon.com/prescriptive-guidance/latest/cloud-design-patterns/transactional-outbox.html)
- [RFC 6455 WebSocket](https://www.rfc-editor.org/rfc/rfc6455)
- [AWS S3 multipart upload](https://docs.aws.amazon.com/AmazonS3/latest/userguide/mpuoverview.html)

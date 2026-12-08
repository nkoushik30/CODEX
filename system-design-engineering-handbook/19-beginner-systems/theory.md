# Beginner-Level Systems

Beginner case studies teach a repeatable HLD method with small, familiar systems. State user-visible behavior, scale assumptions, read/write pattern, latency, availability, retention, privacy and abuse. Begin with a simple architecture, then add complexity only to satisfy a named requirement.

## Worked system patterns

- **URL shortener:** API, unique code generation, metadata store, redirect cache, expiry, analytics and abuse reporting.
- **Pastebin:** authenticated/anonymous create/read, object storage, metadata/TTL, content scanning, deletion and private origin.
- **Rate limiter:** token/leaky bucket, key scope, distributed consistency, burst and datastore failure policy.
- **Notification service:** event/queue, preference/consent, provider adapters, idempotency, retries, DLQ and delivery status.
- **Image upload:** signed upload, quarantine, scan/transcode, metadata, approved publish, object lifecycle and CDN.

## Required HLD sequence

Clarify requirements/non-goals; estimate traffic/storage; define APIs/data model; draw components and data flow; identify bottleneck and scaling; explain consistency/cache/queue; cover security/abuse/privacy; define failure/degradation/monitoring; state cost and trade-offs. Keep assumptions visible and revise estimates when they change.

## References

- [System Design Primer](https://github.com/donnemartin/system-design-primer)
- [AWS Architecture Center](https://aws.amazon.com/architecture/)
- [Google SRE Book](https://sre.google/sre-book/table-of-contents/)
- [OWASP ASVS](https://owasp.org/www-project-application-security-verification-standard/)

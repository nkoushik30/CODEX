# High-Level Design Interview Preparation

HLD rounds evaluate requirements discovery, scale estimates, architecture, deep technical reasoning and communication. Use the mandatory case structure: requirements, estimates, API/data model, architecture, workflow, scale, reliability, security, operations, cost/trade-offs and validation.

## Timed approach

Start by clarifying users, core use cases, scale, latency, availability, consistency, retention, security and non-goals. Estimate with explicit units and peak factors. Draw the simplest viable architecture and walk one write/read sequence. Identify likely bottleneck, then deepen the area with highest risk or interviewer interest. Close with failure behavior, trade-offs and validation.

## Practice set

URL shortener, rate limiter, news feed, notifications, video streaming, payment ledger, distributed cache, ride matching and object storage. For each, state invariants and scale; compare synchronous/async, SQL/NoSQL, cache/queue, partition and consistency options. Discuss hot keys, failure, security and operations.

## Interview behavior

Narrate diagram changes and assumptions. If scale or consistency changes, identify impacted components and recompute. Do not defend estimates as facts; expose ranges. If time is short, prioritize core path, one deep dive and one failure mode. Unknown provider guarantees should be called out and validated rather than guessed.

## References

- [System Design Primer](https://github.com/donnemartin/system-design-primer)
- [ByteByteGo system design resources](https://bytebytego.com/)
- [AWS Architecture Center](https://aws.amazon.com/architecture/)
- [Google SRE Workbook](https://sre.google/workbook/table-of-contents/)

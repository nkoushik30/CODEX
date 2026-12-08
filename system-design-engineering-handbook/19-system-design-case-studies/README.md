# Case studies: redirect, chat and reservation

A link redirect service is predominantly a keyed-read problem. Keep short code, target, owner and status in authoritative storage. A cache absorbs popular valid links. If revocation is time-sensitive, bound stale responses or require authority. A create key avoids duplicate short links on timeout. Track generated-code collisions and deletion visibility. Partition by code for reads and use a separate access path for owner listing. Estimate traffic with unique creates and total redirects separately.

Private group chat is more concerned with per-conversation ordering and reconnect. Accept message with a client-provided stable ID, authorize against membership, persist it and assign a server sequence per conversation before fanout. Devices resume from an observed sequence and deduplicate. A single hot group can saturate a partition. Large-group fanout-on-read trades storage and write traffic for read work. A removed member should not retrieve new history based on cached authorization. Delivery, persistence and read receipts are distinct facts.

Inventory reservation prioritizes correct mutation. A partition keyed by SKU can isolate unrelated inventory, but multi-SKU atomic purchase introduces cross-partition coordination. Use scoped replay and avoid confirming a pending operation. Protect hot items with admission. Define recovery policies for outcomes lost at failover. These are hypothetical educational architectures rather than descriptions of a named company's system.

## Interview and revision

For a new case, state one operation for which stale data is safe and one where it violates the product contract.

## Practice

Complete the [guided and independent exercises](PRACTICE.md), then compare with the [worked solution](SOLUTIONS.md).

## References

Supporting source locations accessed on 2026-12-08. Reference versions support the cited mechanism areas and do not constitute a verified compatibility matrix for later integration exercises.

- [HTTP Semantics specification source](https://raw.githubusercontent.com/httpwg/http-core/main/rfc9110.xml)
- [MADR decision record template](https://raw.githubusercontent.com/adr/madr/develop/template/adr-template.md)
- [PostgreSQL 17 transaction isolation](https://raw.githubusercontent.com/postgres/postgres/REL_17_STABLE/doc/src/sgml/mvcc.sgml)

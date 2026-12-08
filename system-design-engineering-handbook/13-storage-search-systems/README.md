# Storage, search and data processing

A filesystem provides hierarchical names and commonly supports random mutation. Object stores expose object keys and metadata through their service API. Block storage provides a device for a filesystem or database. Durability and availability depend on replication, acknowledgment and recovery semantics. Small references can live in a database while large content uses object storage. An authoritative record that points to uploaded content needs a two-stage publish and cleanup contract for abandoned uploads.

Search indexes transform content into postings keyed by normalized terms. Analyzer choices affect recall and precision. A tenant-filtered search should index necessary visibility metadata or verify results against authority, particularly after ACL changes. Pagination must be stable under updates if duplication and omission are material. Batch jobs optimize for bounded datasets. Streaming jobs use event time, watermarks and policies for late or duplicated events. A watermark is a claim about progress, not an assurance that no older event will ever arrive.

A Bloom filter checks probable membership. With `m` bits, `k` hash probes and `n` insertions, the usual false-positive approximation is `(1 − exp(−kn/m))^k` under independent uniform hashing assumptions. Standard inserts do not create false negatives, but deletion by clearing bits breaks that property. A positive result needs verification by authority. Never use a Bloom filter alone to approve an authorization decision.

## Interview and revision

Compare full-text lexical retrieval, prefix and exact ID search. Explain where reindex time and access boundaries influence design.

## Practice

Complete the [guided and independent exercises](PRACTICE.md), then compare with the [worked solution](SOLUTIONS.md).

## References

Supporting source locations accessed on 2026-12-08. Reference versions support the cited mechanism areas and do not constitute a verified compatibility matrix for later integration exercises.

- [Guava BloomFilter behavior](https://raw.githubusercontent.com/google/guava/master/guava/src/com/google/common/hash/BloomFilter.java)
- [PostgreSQL 17 transaction isolation](https://raw.githubusercontent.com/postgres/postgres/REL_17_STABLE/doc/src/sgml/mvcc.sgml)

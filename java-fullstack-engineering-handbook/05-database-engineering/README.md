# Database engineering for web applications

Design storage around integrity and planned queries. Unique keys and foreign keys enforce business relationships across concurrent clients. A normalized order header and item table support integrity, while reporting views or materialized projections can optimize selected reads. SQL joins multiply rows when the join relationship has multiple matches. Query semantics and null behavior matter before indexing. `WHERE` filters individual rows, `GROUP BY` forms groups and `HAVING` filters aggregated results. A window function preserves row granularity while exposing partition-relative statistics.

Transactional SQL protects compound changes. PostgreSQL Read Committed reads each statement's snapshot and permits different observations across statements. Verify isolation needs with a race test. Consult plans with representative table and parameter skew. B-trees support equality and ranges, but cover more writes and storage. PostgreSQL and MySQL differ in syntax, isolation and internal plans. MongoDB can model aggregate-shaped documents, with access patterns and atomic update scope driving embedding versus references. Redis fits ephemeral data and caching where expiry and eviction are explicit. Schema decisions should state what is authoritative.

## Interview and revision

Compare a transaction constraint with a record lock. Describe a case where indexing improves lookup without resolving a write race.

## Practice

Complete the [guided and independent exercises](PRACTICE.md), then compare with the [worked solution](SOLUTIONS.md).

## References

Supporting source locations accessed on 2026-12-08. Reference versions support the cited mechanism areas and do not constitute a verified compatibility matrix for later integration exercises.

- [PostgreSQL 17 transaction isolation](https://raw.githubusercontent.com/postgres/postgres/REL_17_STABLE/doc/src/sgml/mvcc.sgml)
- [PostgreSQL 17 query plan analysis](https://raw.githubusercontent.com/postgres/postgres/REL_17_STABLE/doc/src/sgml/perform.sgml)
- [Redis 7.2 eviction and configuration](https://raw.githubusercontent.com/redis/redis/7.2/redis.conf)

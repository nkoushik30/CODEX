# SQL, point-in-time features and data engineering

Relational queries need a defined grain and joins that preserve it. Use windows for time-relative counts, ranks, lag and rolling quantities. Date and timestamp types have timezone and granularity semantics. Materialize offline features based on information observable by the prediction cutoff. Joining labels or later observations directly can create leakage, even if rows come from a train split. When joining events, enforce event availability and choose the latest valid observation per entity and cutoff. Check timestamp ties, delayed ingestion and invalid records.

Pipeline design includes ingestion, validation, processing, publication and reproducible reprocessing. A stable source offset or object identity lets retries avoid duplicates. Partition by access and replay patterns rather than aesthetics. Track schema evolution, historical backfills and completeness. AWS S3, Glue catalog and orchestration choices should follow actual rates, data model and identity requirements. Local SQLite or PostgreSQL can exercise window behavior without cloud resources, while provider-specific settings require integration checks.

## Interview and revision

Explain why retrying a partition pipeline cannot blindly append rows and why event time alone can leak late data.

## Practice

Complete the [guided and independent exercises](PRACTICE.md), then compare with the [worked solution](SOLUTIONS.md).

## References

Supporting source locations accessed on 2026-12-08. Reference versions support the cited mechanism areas and do not constitute a verified compatibility matrix for later integration exercises.

- [PostgreSQL 17 transaction isolation](https://raw.githubusercontent.com/postgres/postgres/REL_17_STABLE/doc/src/sgml/mvcc.sgml)
- [Pandas 2.3.3 merging and join validation](https://raw.githubusercontent.com/pandas-dev/pandas/v2.3.3/doc/source/user_guide/merging.rst)
- [scikit-learn 1.7.2 common pitfalls and data leakage](https://raw.githubusercontent.com/scikit-learn/scikit-learn/1.7.2/doc/common_pitfalls.rst)

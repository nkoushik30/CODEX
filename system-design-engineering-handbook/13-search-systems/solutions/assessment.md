# Search Systems assessment answer key

1. **Expected answer:** Mapping from terms to documents and often positions.
2. **Expected answer:** Pipeline converting text into indexed/query tokens.
3. **Expected answer:** Lexical ranking function using term frequency, inverse document frequency and length normalization.
4. **Expected answer:** Partition of an index across storage/compute.
5. **Expected answer:** Copy supporting availability and read capacity.
6. **Expected answer:** Changes become query visible after refresh, not necessarily immediate commit.
7. **Expected answer:** Building a new index from source or old index into new schema/config.
8. **Expected answer:** Atomic logical pointer change to active index.
9. **Expected answer:** Retrieval by approximate similarity in embedding space.
10. **Expected answer:** Fraction of relevant items retrieved among top k under defined ground truth.
11. **Expected answer:** Discounted ranking quality normalized by ideal ranking.
12. **Expected answer:** Combining lexical and vector retrieval signals.
13. **Expected answer:** It is derived/rebuildable projection with freshness lag.
14. **Expected answer:** Delay between source change and searchable projection.
15. **Expected answer:** Deterministic IDs/idempotent upsert and version ordering.
16. **Expected answer:** Cut over clients to validated index and rollback quickly.
17. **Expected answer:** Unequal data or query load across partitions.
18. **Expected answer:** Enforce access filters before results/cache cross trust boundary.
19. **Expected answer:** Adding synonyms/terms to broaden retrieval.
20. **Expected answer:** Large term expansion and expensive traversal.
21. **Expected answer:** Query terms fail to match indexed tokenization.
22. **Expected answer:** Judged query set and offline metrics plus online experiment.
23. **Expected answer:** Cadence making indexed writes searchable.
24. **Expected answer:** Backfill/merge load can compete with serving workload.
25. **Expected answer:** Approximate search latency/memory versus exact neighbors.
26. **Expected answer:** Specify language tokenizer/filters and align index/query behavior; test representative terms.
27. **Expected answer:** Measure source event to searchable visibility and set refresh/lag objectives.
28. **Expected answer:** Build versioned index, backfill, validate counts/relevance then atomic alias switch and rollback.
29. **Expected answer:** Apply tenant/user filters in trusted service before results and caches escape.
30. **Expected answer:** Use judged query set, relevance metrics and query/source segments.

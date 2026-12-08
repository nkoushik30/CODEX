# Search Systems interview questions and answers

1. **Question:** What is inverted index?
   **Answer:** Mapping from terms to documents and often positions.

2. **Question:** What is analyzer?
   **Answer:** Pipeline converting text into indexed/query tokens.

3. **Question:** What is BM25?
   **Answer:** Lexical ranking function using term frequency, inverse document frequency and length normalization.

4. **Question:** What is shard?
   **Answer:** Partition of an index across storage/compute.

5. **Question:** What is replica?
   **Answer:** Copy supporting availability and read capacity.

6. **Question:** What is near-real-time search?
   **Answer:** Changes become query visible after refresh, not necessarily immediate commit.

7. **Question:** What is reindex?
   **Answer:** Building a new index from source or old index into new schema/config.

8. **Question:** What is alias swap?
   **Answer:** Atomic logical pointer change to active index.

9. **Question:** What is vector search?
   **Answer:** Retrieval by approximate similarity in embedding space.

10. **Question:** What is recall@k?
   **Answer:** Fraction of relevant items retrieved among top k under defined ground truth.

11. **Question:** What is nDCG?
   **Answer:** Discounted ranking quality normalized by ideal ranking.

12. **Question:** What is hybrid search?
   **Answer:** Combining lexical and vector retrieval signals.

13. **Question:** Why index is not source of truth?
   **Answer:** It is derived/rebuildable projection with freshness lag.

14. **Question:** What is index lag?
   **Answer:** Delay between source change and searchable projection.

15. **Question:** How handle duplicate events?
   **Answer:** Deterministic IDs/idempotent upsert and version ordering.

16. **Question:** Why alias swap?
   **Answer:** Cut over clients to validated index and rollback quickly.

17. **Question:** What is shard skew?
   **Answer:** Unequal data or query load across partitions.

18. **Question:** How secure search?
   **Answer:** Enforce access filters before results/cache cross trust boundary.

19. **Question:** What is query expansion?
   **Answer:** Adding synonyms/terms to broaden retrieval.

20. **Question:** What can wildcard queries cost?
   **Answer:** Large term expansion and expensive traversal.

21. **Question:** What does analyzer mismatch cause?
   **Answer:** Query terms fail to match indexed tokenization.

22. **Question:** How evaluate relevance?
   **Answer:** Judged query set and offline metrics plus online experiment.

23. **Question:** What is refresh interval?
   **Answer:** Cadence making indexed writes searchable.

24. **Question:** Why reserve reindex capacity?
   **Answer:** Backfill/merge load can compete with serving workload.

25. **Question:** What does vector recall trade?
   **Answer:** Approximate search latency/memory versus exact neighbors.

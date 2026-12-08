# Search Systems

Search systems index documents to serve low-latency retrieval, filtering, ranking and often faceted navigation. Define document identity, update/delete semantics, freshness SLO, query workload, recall/precision goals, access control and data source of truth before selecting an engine.

## Indexing and retrieval

An analyzer transforms text via character filters, tokenizer and token filters (case, stemming, synonyms). Analyzer choices are language/domain specific; index-time and query-time analyzers must align. Inverted indexes map terms to documents/positions and support Boolean, phrase and field queries. BM25 ranks lexical relevance using term frequency, inverse document frequency and length normalization. Vector search retrieves approximate nearest neighbors and adds embedding/version, filtering, recall/latency and re-ranking concerns. Hybrid retrieval combines lexical/vector signals with calibrated rank fusion or a reranker.

## Distributed architecture and consistency

Shards partition index data; replicas support availability/read throughput but introduce recovery and write coordination. Routing keys influence locality and hot shards. A write may be visible after refresh rather than immediate commit; define near-real-time freshness. Reindexing/model or analyzer changes need versioned index, backfill, validation, alias swap and rollback. Deletes/tombstones and compaction affect storage. Search is commonly a derived projection, not source of truth; event/CDC ingestion must handle duplicates, ordering, retries, replay and lag. Authorization filters must be applied before results leave trusted boundary, including caches and vector retrieval.

## Operations and evaluation

Measure query latency percentiles, QPS, error rate, recall@k, precision/nDCG, index lag, shard skew, heap/cache, disk, merge/compaction, rejected requests and recovery time. Evaluate relevance using judged query sets, click/feedback bias controls, offline/online experiments and segment analysis. Capacity planning includes document size, replicas, vectors, index overhead, retention and reindex surge. Protect against expensive wildcard/fuzzy queries, unbounded facets and adversarial input.

## References

- [Elasticsearch relevance](https://www.elastic.co/guide/en/elasticsearch/reference/current/index-modules-similarity.html)
- [Lucene](https://lucene.apache.org/core/)
- [OpenSearch vector search](https://opensearch.org/docs/latest/vector-search/)

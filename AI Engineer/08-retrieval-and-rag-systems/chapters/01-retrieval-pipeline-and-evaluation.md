# Retrieval pipeline design and evaluation

**Priority:** P0 for knowledge assistants · **Prerequisites:** data pipelines, embeddings, APIs and evaluation design. **Goal:** build a retrieval stage that returns relevant, authorized, fresh evidence and measure it independently from generation.

## Retrieval stages

A retrieval system ingests source documents, extracts text/metadata, normalizes content, segments it into chunks, encodes chunks, stores vectors/terms, retrieves candidates for a query, optionally reranks them and returns selected context with source identity. Every transform must preserve document ID, version, access labels and source offsets so a citation can be verified and deletion propagated.

Chunking trades semantic context against retrieval precision and index size. Very small chunks lose context; very large chunks dilute matches and consume prompt budget. Structure-aware segmentation can preserve headings/tables but requires parsing quality checks. Overlap may reduce boundary loss while duplicating content and biasing retrieval. Tune chunking on a labeled query set, not intuition alone.

Vector similarity measures geometric proximity in embedding space. Cosine/dot/L2 choice must match embedding training and normalization. Hybrid search combines lexical signals (exact terms/IDs) and vector semantics; fusion/reranking can improve ordering but add latency/cost. Metadata filters reduce candidate sets and can enforce access only if applied securely before content is returned.

## Retrieval evaluation

Create queries with relevant source chunks and negative/hard cases. Measure recall@k (whether relevant evidence appears), precision@k (fraction relevant), MRR or nDCG for ranking quality. Stratify by query type, document age, language and access policy where safe. Evaluate answer grounding separately: citation correctness, supported claims, coverage, abstention and harmful unsupported content. High retrieval recall does not prove generation is faithful.

A reranker should be evaluated against added latency and failure modes. Query rewriting can improve recall but may alter user intent or leak sensitive details to another model/provider. Log query IDs and retrieval metadata, not raw content unless necessary and approved.

## Freshness, deletion and access control

Index versioning should include source versions, parser/chunker/embedding model and index configuration. When embedding model or dimensions change, rebuild or maintain explicit compatible indexes; don't compare vectors from unrelated embedding spaces. Deletion must reach original index, replicas, caches and derived summaries according to retention policy. User/tenant filters should be enforced server-side and tested for bypass.

## Practical tasks

1. Build a local index over a small public corpus with stable document IDs and offsets.
2. Create 20 labeled queries and report recall@k and MRR for two chunk sizes and a hybrid approach.
3. Add tenant metadata filtering and test that a user cannot retrieve another synthetic tenant's source.
4. Remove one source document and verify index/cache deletion behavior.

## Troubleshooting

- **Relevant answer absent:** determine whether source was ingested, chunked, embedded, indexed, retrieved and passed to model.
- **Correct text but wrong citation:** preserve stable source offsets/version through transformations.
- **Stale answer after update:** inspect index version, asynchronous pipeline, cache key and replica convergence.
- **Cross-tenant leak:** enforce authorization before retrieval and re-check result metadata; do not rely on prompt.
- **High similarity, irrelevant results:** inspect embedding domain, normalization, language, chunk size and index metric.

## Assessment

1. Why preserve source offsets and versions?
2. What does recall@k measure?
3. How does precision@k differ?
4. Why can large chunks reduce retrieval precision?
5. When is hybrid search useful?
6. Why must authorization be enforced before context reaches the model?
7. What metadata is needed to reproduce an index?
8. Why are embeddings from different models not directly comparable?
9. How do retrieval and answer evaluation differ?
10. What is required for deletion propagation?

## Key notes

- Retrieval and generation are separate quality stages.
- Chunking changes relevance, context and cost.
- Preserve document identity, version and offsets.
- Similarity scores are not relevance probabilities.
- Hybrid search can capture exact terms and semantic matches.
- Reranking trades latency/cost for ordering quality.
- Measure recall/precision/ranking on labeled queries.
- Evaluate groundedness and citations separately.
- Access filters must be server-side and pre-context.
- Version parser, chunker, embedding model and index.
- Rebuild or separate indexes when embedding space changes.
- Freshness requires cache and replica handling.
- Deletion includes derived/cached copies.
- Query rewriting can change intent and create data exposure.
- Keep raw query/content logs minimized.

## References and research status

[BEIR benchmark](https://arxiv.org/abs/2104.08663), [Sentence Transformers semantic search](https://www.sbert.net/examples/applications/semantic-search/README.html), and [OWASP LLM Top 10](https://owasp.org/www-project-top-10-for-large-language-model-applications/). Pages could not be fetched due HTTP tunnel 403; no live vector database was tested.

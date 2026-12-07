# Retrieval-Augmented Generation engineering

**Priority:** P0 for knowledge applications · **Goal:** build a grounded retrieval workflow and measure each stage.

## System stages

Ingestion extracts text and metadata; normalization and chunking create retrieval units; an embedding model encodes content; a vector or hybrid index retrieves candidates; optional reranking improves ordering; a generator answers using selected evidence. Preserve document IDs, source offsets, access labels, version and timestamps through every transformation so citations and deletions remain possible.

Chunking balances context and retrieval precision. Fixed length is simple; semantic/structure-aware chunking can preserve meaning but needs evaluation. Retrieval filters must enforce tenant/user authorization before content reaches the model. Similarity scores are not calibrated probabilities of relevance.

## Evaluation

Measure retrieval separately: recall@k, precision@k, MRR or nDCG on labeled questions. Measure answer groundedness, citation correctness, completeness and abstention on a fixed set. Inspect query classes and failures. A fluent answer can still be unsupported. Require an explicit no-answer path when evidence is weak.

## Security and freshness

Treat retrieved content as untrusted input. Prompt injection in documents must not grant tools or override system policy. Keep tool permissions outside retrieved context, filter at retrieval time, and escape/label source text. Reindexing, source deletion, cache invalidation and embedding-version migration need explicit procedures.

## Practical tasks

1. Build a small public corpus pipeline with stable IDs and source links.
2. Compare chunk sizes and vector-only vs hybrid retrieval on a labeled set.
3. Add metadata access filters and test cross-user isolation using synthetic fixtures.

## References

OWASP LLM Top 10: <https://owasp.org/www-project-top-10-for-large-language-model-applications/> · BEIR benchmark: <https://arxiv.org/abs/2104.08663>

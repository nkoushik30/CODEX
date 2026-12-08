# Embeddings and Vector Databases

An embedding maps input text or other content to a vector. Similarity in that vector space is useful for candidate retrieval, but it is a proxy rather than proof of relevance. Model choice, language coverage, document structure, metadata filters, index freshness and evaluation determine practical quality.

## Ingestion and representation

Version the embedding model, tokenizer/config, source revision, chunking method and metadata schema. Split on semantic structure where possible; measure chunk token lengths, overlap cost and loss of context. Preserve stable document, version and chunk identifiers plus source offsets. Make ingestion idempotent and propagate updates/deletions. Never mix vectors from incompatible model versions in one space without explicit migration design.

## Search and evaluation

Choose cosine, dot product or distance according to model and normalization contract. Approximate nearest-neighbor indexes trade recall against latency and memory; compare at representative scale to an exact baseline. Evaluate labeled query relevance using recall@k, precision, MRR or nDCG, stratified by task, language and access scope. A downstream answer metric cannot substitute for retrieval diagnostics. Hybrid lexical/vector retrieval and reranking can improve different failure modes but add cost and complexity.

## Security and operations

Derive tenant and authorization context from trusted identity, enforce mandatory filters server-side, and test missing or malformed filter behavior. Treat source text and vectors as sensitive data. Define index freshness, deletion, backup, rebuild, capacity and model migration runbooks. Shadow a new model/index and compare quality/latency before cutover.

## References

- [Sentence Transformers semantic search](https://www.sbert.net/examples/sentence_transformer/applications/semantic-search/README.html)
- [FAISS](https://github.com/facebookresearch/faiss)
- [Qdrant filtering concepts](https://qdrant.tech/documentation/concepts/filtering/)
- [BEIR benchmark](https://arxiv.org/abs/2104.08663)

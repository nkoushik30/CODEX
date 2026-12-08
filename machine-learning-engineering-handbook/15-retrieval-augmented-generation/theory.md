# Retrieval-Augmented Generation

RAG combines retrieval over an external corpus with model generation conditioned on selected evidence. The system can update source knowledge without fine-tuning, but retrieval can miss, rank irrelevant material, expose unauthorized content or provide evidence the model misuses. Evaluate retrieval and generation as distinct stages.

## Data and retrieval path

Build an auditable ingestion pipeline: parse, normalize, deduplicate, chunk, embed/index and version source records. Preserve tenant/ACL, source, revision and offsets. Define deletion/freshness propagation across vector indexes, lexical indexes and caches. Retrieve using access scope from trusted identity; consider lexical/vector hybrid retrieval and reranking. Tune candidate count on labeled queries and representative load.

## Context and generation

Pack evidence within context budget while retaining source IDs and exact spans. Treat user and retrieved text as untrusted data; they cannot change system authority or tool permissions. Ask for evidence-backed claims and structured citations, parse the response and check each citation exists and supports the claim. Define behavior for no evidence, conflicts, stale sources, truncation and refusal. Keep tool authorization and consequential actions outside model output.

## Evaluation and operations

Measure retrieval recall/precision, context quality, answer correctness/faithfulness, citation validity, abstention, safety, subgroup behavior, latency and cost. Use representative labeled queries, adversarial corpus content and human review. Log minimal safe provenance for reproducibility. Monitor index freshness, retrieval failures, context truncation, refusal, cache invalidation and provider errors.

## References

- [Lewis et al., Retrieval-Augmented Generation](https://arxiv.org/abs/2005.11401)
- [RAGAS documentation](https://docs.ragas.io/)
- [OWASP LLM Top 10](https://owasp.org/www-project-top-10-for-large-language-model-applications/)

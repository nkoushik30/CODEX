# Retrieval-Augmented Generation assessment answer key

1. **Expected answer:** Retrieve relevant external evidence and provide it as context to a generative model.
2. **Expected answer:** Ground responses in a controlled corpus and support updates without retraining.
3. **Expected answer:** No; retrieval and generation/citation must be evaluated, with abstention for missing evidence.
4. **Expected answer:** Share of supplied context that is relevant/useful for query.
5. **Expected answer:** Relevant evidence coverage among supplied retrieved context.
6. **Expected answer:** Locate whether failures come from candidate selection or generation/grounding.
7. **Expected answer:** Combining lexical and semantic/vector candidate methods.
8. **Expected answer:** Ordering retrieved candidates using a more detailed relevance model.
9. **Expected answer:** Transforming query to improve retrieval while preserving intent/entities.
10. **Expected answer:** Whether the cited source span supports the associated claim.
11. **Expected answer:** Response whose factual claims are supported by provided evidence.
12. **Expected answer:** When evidence is missing, conflicting, unauthorized or below confidence policy.
13. **Expected answer:** Version and invalidate index/cache entries under freshness and deletion contracts.
14. **Expected answer:** Retrieved/user text attempts to override instructions or trigger unsafe action.
15. **Expected answer:** Use trusted identity-derived filters before generation and verify caches/citations.
16. **Expected answer:** Selecting and ordering evidence within model token budget.
17. **Expected answer:** Enable precise citation, audit and claim verification.
18. **Expected answer:** Alignment of generated factual content with provided evidence.
19. **Expected answer:** Measure retrieval, grounding, citation, safety, latency and cost separately.
20. **Expected answer:** The system needs precedence, timestamp or explicit conflict behavior.
21. **Expected answer:** Relevant context position can affect model use of long prompts.
22. **Expected answer:** Minimal query, retrieved IDs/versions, template/model version and outcome under privacy policy.
23. **Expected answer:** Include tenant/access scope, corpus/model versions and invalidation keys.
24. **Expected answer:** No; it is a retrieval similarity signal, not answer correctness probability.
25. **Expected answer:** Check cited identifiers and evidence support at claim level.
26. **Expected answer:** Require evidence-backed claims, citations to retrieved IDs, abstention on insufficient evidence, output schema and latency/cost targets.
27. **Expected answer:** Parse, normalize, deduplicate, chunk, embed and index with source/version metadata and retryable idempotent stages.
28. **Expected answer:** Measure recall and latency at varied k on labeled queries; select enough candidates for reranking without exceeding budget.
29. **Expected answer:** Combine lexical and vector candidates with a calibrated fusion/rerank approach and evaluate by query cohort.
30. **Expected answer:** Limit rewrite scope, preserve entities/constraints and compare retrieval gains against original query.

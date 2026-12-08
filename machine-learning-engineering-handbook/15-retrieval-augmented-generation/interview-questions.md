# Retrieval-Augmented Generation interview questions and answers

1. **Question:** What is RAG?
   **Answer:** Retrieve relevant external evidence and provide it as context to a generative model.

2. **Question:** Why use retrieval?
   **Answer:** Ground responses in a controlled corpus and support updates without retraining.

3. **Question:** Does RAG guarantee factual answers?
   **Answer:** No; retrieval and generation/citation must be evaluated, with abstention for missing evidence.

4. **Question:** What is context precision?
   **Answer:** Share of supplied context that is relevant/useful for query.

5. **Question:** What is context recall?
   **Answer:** Relevant evidence coverage among supplied retrieved context.

6. **Question:** Why separate retrieval and answer metrics?
   **Answer:** Locate whether failures come from candidate selection or generation/grounding.

7. **Question:** What is hybrid retrieval?
   **Answer:** Combining lexical and semantic/vector candidate methods.

8. **Question:** What is reranking?
   **Answer:** Ordering retrieved candidates using a more detailed relevance model.

9. **Question:** What is query rewriting?
   **Answer:** Transforming query to improve retrieval while preserving intent/entities.

10. **Question:** What is citation entailment?
   **Answer:** Whether the cited source span supports the associated claim.

11. **Question:** What is grounded answer?
   **Answer:** Response whose factual claims are supported by provided evidence.

12. **Question:** When should RAG abstain?
   **Answer:** When evidence is missing, conflicting, unauthorized or below confidence policy.

13. **Question:** How handle stale documents?
   **Answer:** Version and invalidate index/cache entries under freshness and deletion contracts.

14. **Question:** What is prompt injection in RAG?
   **Answer:** Retrieved/user text attempts to override instructions or trigger unsafe action.

15. **Question:** How prevent cross-tenant retrieval?
   **Answer:** Use trusted identity-derived filters before generation and verify caches/citations.

16. **Question:** What is context packing?
   **Answer:** Selecting and ordering evidence within model token budget.

17. **Question:** Why preserve source spans?
   **Answer:** Enable precise citation, audit and claim verification.

18. **Question:** What is answer faithfulness?
   **Answer:** Alignment of generated factual content with provided evidence.

19. **Question:** How evaluate RAG?
   **Answer:** Measure retrieval, grounding, citation, safety, latency and cost separately.

20. **Question:** Why test conflicting sources?
   **Answer:** The system needs precedence, timestamp or explicit conflict behavior.

21. **Question:** What is lost-in-the-middle risk?
   **Answer:** Relevant context position can affect model use of long prompts.

22. **Question:** What should be logged?
   **Answer:** Minimal query, retrieved IDs/versions, template/model version and outcome under privacy policy.

23. **Question:** How cache retrieval safely?
   **Answer:** Include tenant/access scope, corpus/model versions and invalidation keys.

24. **Question:** Does a vector score equal confidence?
   **Answer:** No; it is a retrieval similarity signal, not answer correctness probability.

25. **Question:** How detect hallucinated citation?
   **Answer:** Check cited identifiers and evidence support at claim level.

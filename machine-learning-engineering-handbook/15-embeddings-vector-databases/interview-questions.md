# Embeddings and Vector Databases interview questions and answers

1. **Question:** What is an embedding?
   **Answer:** A learned numeric vector representation intended to preserve useful relationships.

2. **Question:** What is cosine similarity?
   **Answer:** Normalized dot product measuring vector angle similarity.

3. **Question:** What is ANN?
   **Answer:** Approximate nearest-neighbor search trading exactness for speed/resource use.

4. **Question:** What is recall@k?
   **Answer:** Fraction of relevant items retrieved within the first k results.

5. **Question:** What is chunking?
   **Answer:** Dividing source documents into retrievable units.

6. **Question:** Why preserve metadata?
   **Answer:** Support provenance, filtering, access control and source reconstruction.

7. **Question:** Can embedding similarity prove relevance?
   **Answer:** No; validate ranking with labeled queries and downstream task outcomes.

8. **Question:** Why version embedding models?
   **Answer:** Changes alter vector geometry and often dimensions/index compatibility.

9. **Question:** What is exact-neighbor baseline?
   **Answer:** Brute-force or exact index results used to measure ANN recall.

10. **Question:** What is a vector index?
   **Answer:** Data structure enabling vector similarity search.

11. **Question:** Why tenant filter in trusted service?
   **Answer:** Prevent caller-controlled or omitted filters exposing cross-tenant data.

12. **Question:** Should delete propagate to vector index?
   **Answer:** Yes, under defined deletion and retention contract.

13. **Question:** What is MRR?
   **Answer:** Mean reciprocal rank of the first relevant result.

14. **Question:** What is nDCG?
   **Answer:** Discounted cumulative gain normalized for graded relevance and ranking.

15. **Question:** How choose similarity metric?
   **Answer:** Follow model representation/training and compare evaluated ranking.

16. **Question:** What is a reranker?
   **Answer:** Model or method that reorders candidate results using richer relevance features.

17. **Question:** Why measure index freshness?
   **Answer:** Stale sources or deletions can make answers incorrect or unauthorized.

18. **Question:** What are embedding privacy risks?
   **Answer:** Vectors may encode sensitive attributes or permit inference; protect as sensitive data.

19. **Question:** What is query cohort evaluation?
   **Answer:** Separate retrieval quality by language, tenant/task or other relevant segment.

20. **Question:** Why use idempotent ingestion?
   **Answer:** Retries should not create duplicate chunks or inconsistent versions.

21. **Question:** What is metadata filter?
   **Answer:** Constraint limiting candidate search by attributes such as tenant or timestamp.

22. **Question:** Why avoid mixing model vectors?
   **Answer:** Different models define incompatible vector spaces even if dimensions match.

23. **Question:** What is hybrid search?
   **Answer:** Combining lexical and vector retrieval signals.

24. **Question:** What is source attribution?
   **Answer:** Preserving link from chunks to source/version/location for verification.

25. **Question:** What should index benchmark include?
   **Answer:** Representative scale, query distribution, filtering, latency, recall and resource use.

# Embeddings and Vector Databases assessment answer key

1. **Expected answer:** A learned numeric vector representation intended to preserve useful relationships.
2. **Expected answer:** Normalized dot product measuring vector angle similarity.
3. **Expected answer:** Approximate nearest-neighbor search trading exactness for speed/resource use.
4. **Expected answer:** Fraction of relevant items retrieved within the first k results.
5. **Expected answer:** Dividing source documents into retrievable units.
6. **Expected answer:** Support provenance, filtering, access control and source reconstruction.
7. **Expected answer:** No; validate ranking with labeled queries and downstream task outcomes.
8. **Expected answer:** Changes alter vector geometry and often dimensions/index compatibility.
9. **Expected answer:** Brute-force or exact index results used to measure ANN recall.
10. **Expected answer:** Data structure enabling vector similarity search.
11. **Expected answer:** Prevent caller-controlled or omitted filters exposing cross-tenant data.
12. **Expected answer:** Yes, under defined deletion and retention contract.
13. **Expected answer:** Mean reciprocal rank of the first relevant result.
14. **Expected answer:** Discounted cumulative gain normalized for graded relevance and ranking.
15. **Expected answer:** Follow model representation/training and compare evaluated ranking.
16. **Expected answer:** Model or method that reorders candidate results using richer relevance features.
17. **Expected answer:** Stale sources or deletions can make answers incorrect or unauthorized.
18. **Expected answer:** Vectors may encode sensitive attributes or permit inference; protect as sensitive data.
19. **Expected answer:** Separate retrieval quality by language, tenant/task or other relevant segment.
20. **Expected answer:** Retries should not create duplicate chunks or inconsistent versions.
21. **Expected answer:** Constraint limiting candidate search by attributes such as tenant or timestamp.
22. **Expected answer:** Different models define incompatible vector spaces even if dimensions match.
23. **Expected answer:** Combining lexical and vector retrieval signals.
24. **Expected answer:** Preserving link from chunks to source/version/location for verification.
25. **Expected answer:** Representative scale, query distribution, filtering, latency, recall and resource use.
26. **Expected answer:** Benchmark representative languages, semantic retrieval and latency/cost; check licenses and privacy.
27. **Expected answer:** Use structure-aware boundaries, preserve metadata and identifiers, avoid splitting semantic units, measure token length.
28. **Expected answer:** Match model training/index metric and vector normalization; validate ranking on labeled query relevance.
29. **Expected answer:** Use stable document/version/chunk identity and idempotent upsert with deletion propagation.
30. **Expected answer:** Define typed tenant/access/source/time metadata and filter before returning candidates.

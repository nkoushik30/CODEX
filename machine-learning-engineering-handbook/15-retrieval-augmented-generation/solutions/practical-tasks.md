# Retrieval-Augmented Generation practical task solutions

1. **Solution:** Require evidence-backed claims, citations to retrieved IDs, abstention on insufficient evidence, output schema and latency/cost targets.
2. **Solution:** Parse, normalize, deduplicate, chunk, embed and index with source/version metadata and retryable idempotent stages.
3. **Solution:** Measure recall and latency at varied k on labeled queries; select enough candidates for reranking without exceeding budget.
4. **Solution:** Combine lexical and vector candidates with a calibrated fusion/rerank approach and evaluate by query cohort.
5. **Solution:** Limit rewrite scope, preserve entities/constraints and compare retrieval gains against original query.
6. **Solution:** Require source spans, test citation entailment and avoid citations that merely mention the same topic.
7. **Solution:** Return explicit abstention or safe fallback; do not ask generator to fill gaps from model memory.
8. **Solution:** Label retrieved content untrusted, restrict tools, separate instructions and test malicious corpus entries.
9. **Solution:** Filter before generation using identity-derived access scope; verify citations do not leak inaccessible sources.
10. **Solution:** Separate retrieval recall, context precision, answer correctness/faithfulness, citation validity, latency and cost.
11. **Solution:** Version chunks and ensure stale vectors/citations disappear under defined freshness and deletion target.
12. **Solution:** Trace source ID/version, retrieved chunk, prompt packing and claim support; add regression example.

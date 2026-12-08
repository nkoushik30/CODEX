# Machine Learning Software Architecture assessment answer key

1. **Expected answer:** Components/contracts that load a model and produce predictions for consumers.
2. **Expected answer:** Mismatch in data/features/transforms between training and inference.
3. **Expected answer:** Enable reproducibility, audit and deterministic rollback.
4. **Expected answer:** Model/code/data/config/runtime provenance, evaluation and approval.
5. **Expected answer:** Catalog of model artifacts, versions, lineage, evaluation and lifecycle status.
6. **Expected answer:** Per-request prediction under interactive latency requirements.
7. **Expected answer:** Scheduled/large-volume prediction with looser per-item latency.
8. **Expected answer:** Fixed cases used to detect transform/model behavior changes.
9. **Expected answer:** Versioned field/type/meaning expectations between pipeline components.
10. **Expected answer:** Avoid silent positional mapping errors.
11. **Expected answer:** Run candidate model alongside production without using candidate output for response.
12. **Expected answer:** Route limited traffic to candidate and evaluate guardrails.
13. **Expected answer:** Mutable alias can obscure which immutable artifact served a request.
14. **Expected answer:** Authorize model/task route and isolate data/cache/resources by principal.
15. **Expected answer:** Trace from output to input/features/model/runtime versions.
16. **Expected answer:** Correlate prediction failures without logging sensitive payload.
17. **Expected answer:** Limit accepted work when serving capacity is constrained.
18. **Expected answer:** Tokenization affects model input and output behavior.
19. **Expected answer:** Compare training and serving transform result on identical examples.
20. **Expected answer:** Restore prior known-good artifact/config and verify serving health.
21. **Expected answer:** Bounded repeatability under recorded artifact/runtime/config and known nondeterminism.
22. **Expected answer:** Intended use, limitation, evaluation and risk documentation.
23. **Expected answer:** A tag can point to changed model without a traceable artifact identity.
24. **Expected answer:** Check schema, range, finite values and task-specific constraints.
25. **Expected answer:** Prevent one model/tenant from exhausting shared inference capacity.
26. **Expected answer:** Specify input/output schema, preprocessing/model/postprocessing ownership, version, errors, auth and latency/quality SLO.
27. **Expected answer:** Compare portability, framework/runtime compatibility, metadata, signatures and reproducibility; version with dependencies.
28. **Expected answer:** Share deterministic transform code or contract and test identical training/serving behavior on golden fixtures.
29. **Expected answer:** Select based on freshness/latency/volume; share feature semantics and reconciliation/version policy.
30. **Expected answer:** Record immutable artifact, data/code/config/evaluation provenance, approval, stage and rollback version.

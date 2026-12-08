# Machine Learning Software Architecture interview questions and answers

1. **Question:** What is model serving architecture?
   **Answer:** Components/contracts that load a model and produce predictions for consumers.

2. **Question:** What is training-serving skew?
   **Answer:** Mismatch in data/features/transforms between training and inference.

3. **Question:** Why immutable model artifacts?
   **Answer:** Enable reproducibility, audit and deterministic rollback.

4. **Question:** What belongs in model metadata?
   **Answer:** Model/code/data/config/runtime provenance, evaluation and approval.

5. **Question:** What is a model registry?
   **Answer:** Catalog of model artifacts, versions, lineage, evaluation and lifecycle status.

6. **Question:** What is online inference?
   **Answer:** Per-request prediction under interactive latency requirements.

7. **Question:** What is batch inference?
   **Answer:** Scheduled/large-volume prediction with looser per-item latency.

8. **Question:** What is a golden dataset?
   **Answer:** Fixed cases used to detect transform/model behavior changes.

9. **Question:** What is schema contract?
   **Answer:** Versioned field/type/meaning expectations between pipeline components.

10. **Question:** Why name features?
   **Answer:** Avoid silent positional mapping errors.

11. **Question:** What is shadow deployment?
   **Answer:** Run candidate model alongside production without using candidate output for response.

12. **Question:** What is canary?
   **Answer:** Route limited traffic to candidate and evaluate guardrails.

13. **Question:** What is a model alias risk?
   **Answer:** Mutable alias can obscure which immutable artifact served a request.

14. **Question:** How control multi-tenant model access?
   **Answer:** Authorize model/task route and isolate data/cache/resources by principal.

15. **Question:** What is prediction lineage?
   **Answer:** Trace from output to input/features/model/runtime versions.

16. **Question:** Why capture request ID?
   **Answer:** Correlate prediction failures without logging sensitive payload.

17. **Question:** What is inference backpressure?
   **Answer:** Limit accepted work when serving capacity is constrained.

18. **Question:** Why version tokenizer?
   **Answer:** Tokenization affects model input and output behavior.

19. **Question:** What is feature parity test?
   **Answer:** Compare training and serving transform result on identical examples.

20. **Question:** What is model rollback?
   **Answer:** Restore prior known-good artifact/config and verify serving health.

21. **Question:** What is reproducible inference?
   **Answer:** Bounded repeatability under recorded artifact/runtime/config and known nondeterminism.

22. **Question:** What is model card?
   **Answer:** Intended use, limitation, evaluation and risk documentation.

23. **Question:** Why avoid mutable tags?
   **Answer:** A tag can point to changed model without a traceable artifact identity.

24. **Question:** How validate output?
   **Answer:** Check schema, range, finite values and task-specific constraints.

25. **Question:** What is resource isolation?
   **Answer:** Prevent one model/tenant from exhausting shared inference capacity.

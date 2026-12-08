# Machine Learning Software Architecture practical task solutions

1. **Solution:** Specify input/output schema, preprocessing/model/postprocessing ownership, version, errors, auth and latency/quality SLO.
2. **Solution:** Compare portability, framework/runtime compatibility, metadata, signatures and reproducibility; version with dependencies.
3. **Solution:** Share deterministic transform code or contract and test identical training/serving behavior on golden fixtures.
4. **Solution:** Select based on freshness/latency/volume; share feature semantics and reconciliation/version policy.
5. **Solution:** Record immutable artifact, data/code/config/evaluation provenance, approval, stage and rollback version.
6. **Solution:** Use typed prediction interface, timeouts, resource constraints and alternate implementation for deterministic tests.
7. **Solution:** Use backward-compatible fields, explicit missing/default semantics and staged producer/consumer rollout.
8. **Solution:** Map tenant/task to allowlisted version, verify authorization and support percentage canary/rollback.
9. **Solution:** Pin runtime, dependencies, tokenizer, model, config and nondeterminism bounds; capture request-safe metadata.
10. **Solution:** Cap input shape, batch, memory, concurrency, timeout and queue; observe saturation.
11. **Solution:** Link prediction to feature/data/model versions with privacy-conscious IDs and audit retention.
12. **Solution:** Validate schema compatibility, training-serving parity, artifact provenance and deployment rollback in CI.

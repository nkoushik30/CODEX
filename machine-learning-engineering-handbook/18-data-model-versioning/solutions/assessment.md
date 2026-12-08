# Data and Model Versioning assessment answer key

1. **Expected answer:** Tracking immutable or reproducible states of datasets and schema.
2. **Expected answer:** Identify object by digest of its content.
3. **Expected answer:** Make training/evaluation input reproducible and auditable.
4. **Expected answer:** Versioned logic/inputs defining feature semantics.
5. **Expected answer:** Hash identifying exact artifact bytes.
6. **Expected answer:** Traceability across source, transforms, data, runs, artifacts and deployment.
7. **Expected answer:** Metadata listing source objects/versions and schema for a snapshot.
8. **Expected answer:** Reproduce train/validation/test partition and prevent leakage.
9. **Expected answer:** Controlled change in fields/types/meaning over time.
10. **Expected answer:** Alias target can change; immutable digest uniquely identifies deployed artifact.
11. **Expected answer:** Apply required removal across source, derived copies and retained artifacts.
12. **Expected answer:** Rules governing duration and deletion of data/artifacts.
13. **Expected answer:** Value restricted to information available at prediction timestamp.
14. **Expected answer:** Tokenization impacts model input/output semantics.
15. **Expected answer:** Compare schema, counts, content, label distribution and source/time changes.
16. **Expected answer:** Ability to recreate inputs and computation within stated limits.
17. **Expected answer:** Version catalog storing immutable artifacts and metadata.
18. **Expected answer:** Cryptographic attestation of artifact/source/build identity.
19. **Expected answer:** Digest for verifying exact dataset bytes.
20. **Expected answer:** Use compatibility, dual paths, validation, backfill and staged cleanup.
21. **Expected answer:** Information crosses evaluation boundaries, inflating performance.
22. **Expected answer:** Output dataset depends on feature/cleaning code and parameters.
23. **Expected answer:** Required schema/features/runtime compatible with prior artifact.
24. **Expected answer:** No; immutable storage still needs retention/access/deletion policy.
25. **Expected answer:** Controlled comparison across combinations of data/model/runtime versions.
26. **Expected answer:** Use immutable snapshot/content identity plus schema and source lineage; define correction and deletion behavior.
27. **Expected answer:** Track code, inputs, point-in-time semantics and owner; bind training and serving outputs to version.
28. **Expected answer:** Use immutable digest/version with model, tokenizer, preprocessing, runtime, evaluation and approval metadata.
29. **Expected answer:** Capture source versions, code revision, parameters and output dataset digest for each stage.
30. **Expected answer:** Rebuild snapshot from source/manifest and verify row counts, schema, checksums and time boundary.

# Data and Model Versioning interview questions and answers

1. **Question:** What is data versioning?
   **Answer:** Tracking immutable or reproducible states of datasets and schema.

2. **Question:** What is content-addressed storage?
   **Answer:** Identify object by digest of its content.

3. **Question:** Why immutable snapshots?
   **Answer:** Make training/evaluation input reproducible and auditable.

4. **Question:** What is feature version?
   **Answer:** Versioned logic/inputs defining feature semantics.

5. **Question:** What is model digest?
   **Answer:** Hash identifying exact artifact bytes.

6. **Question:** What is lineage?
   **Answer:** Traceability across source, transforms, data, runs, artifacts and deployment.

7. **Question:** What is dataset manifest?
   **Answer:** Metadata listing source objects/versions and schema for a snapshot.

8. **Question:** Why record split manifest?
   **Answer:** Reproduce train/validation/test partition and prevent leakage.

9. **Question:** What is schema evolution?
   **Answer:** Controlled change in fields/types/meaning over time.

10. **Question:** Why alias not artifact identity?
   **Answer:** Alias target can change; immutable digest uniquely identifies deployed artifact.

11. **Question:** What is data deletion propagation?
   **Answer:** Apply required removal across source, derived copies and retained artifacts.

12. **Question:** What is retention policy?
   **Answer:** Rules governing duration and deletion of data/artifacts.

13. **Question:** What is point-in-time feature?
   **Answer:** Value restricted to information available at prediction timestamp.

14. **Question:** Why bind tokenizer version?
   **Answer:** Tokenization impacts model input/output semantics.

15. **Question:** How compare data versions?
   **Answer:** Compare schema, counts, content, label distribution and source/time changes.

16. **Question:** What is reproducibility?
   **Answer:** Ability to recreate inputs and computation within stated limits.

17. **Question:** What is artifact registry?
   **Answer:** Version catalog storing immutable artifacts and metadata.

18. **Question:** What is provenance signature?
   **Answer:** Cryptographic attestation of artifact/source/build identity.

19. **Question:** What is dataset checksum?
   **Answer:** Digest for verifying exact dataset bytes.

20. **Question:** How handle schema migration?
   **Answer:** Use compatibility, dual paths, validation, backfill and staged cleanup.

21. **Question:** What is split leakage?
   **Answer:** Information crosses evaluation boundaries, inflating performance.

22. **Question:** Why track transforms?
   **Answer:** Output dataset depends on feature/cleaning code and parameters.

23. **Question:** What is model rollback dependency?
   **Answer:** Required schema/features/runtime compatible with prior artifact.

24. **Question:** Can data versioning erase privacy risk?
   **Answer:** No; immutable storage still needs retention/access/deletion policy.

25. **Question:** What is version matrix?
   **Answer:** Controlled comparison across combinations of data/model/runtime versions.

# Model Serialization interview questions and answers

1. **Question:** What is model serialization?
   **Answer:** Encoding model parameters/configuration for storage or loading.

2. **Question:** Why store preprocessing?
   **Answer:** Prediction semantics depend on exact transforms and tokenizer.

3. **Question:** What is artifact digest?
   **Answer:** Cryptographic hash identifying exact artifact bytes.

4. **Question:** What does checksum prove?
   **Answer:** Bytes match the trusted reference digest, not that artifact is benign.

5. **Question:** What is provenance?
   **Answer:** Traceable source and build metadata for an artifact.

6. **Question:** Why avoid unsafe pickle?
   **Answer:** Loading may execute arbitrary code from untrusted serialized object.

7. **Question:** What is a model signature?
   **Answer:** Input/output schema describing prediction interface.

8. **Question:** What is round-trip test?
   **Answer:** Save then reload artifact and compare expected behavior.

9. **Question:** What is numeric tolerance?
   **Answer:** Allowed difference due to precision/runtime behavior.

10. **Question:** Why pin dependencies?
   **Answer:** Control load/runtime semantics and reproducibility.

11. **Question:** What is quantization metadata?
   **Answer:** Precision/method/calibration context affecting behavior and compatibility.

12. **Question:** What is immutable artifact?
   **Answer:** Versioned bytes cannot be silently replaced in place.

13. **Question:** Why verify provenance?
   **Answer:** Establish artifact came from authorized source/build process.

14. **Question:** What is model registry?
   **Answer:** Managed version catalog with lineage, stage and evaluation metadata.

15. **Question:** What is artifact promotion?
   **Answer:** Moving tested version through controlled lifecycle to deployment.

16. **Question:** Why scan model file?
   **Answer:** Detect known risky format/content; does not replace provenance validation.

17. **Question:** What is supply-chain attack?
   **Answer:** Compromise of source, dependency, build or release artifact.

18. **Question:** What is backward-compatible schema?
   **Answer:** New version can interoperate with old consumers under declared contract.

19. **Question:** How rotate signing key?
   **Answer:** Overlap trusted keys, re-sign authorized builds and retire compromised key with audit.

20. **Question:** What is model deprecation?
   **Answer:** Controlled removal with consumer mapping and transition window.

21. **Question:** Can identical weights ensure same output?
   **Answer:** No; preprocessing, tokenizer, runtime, precision and nondeterminism matter.

22. **Question:** What is safe model loading?
   **Answer:** Verified trusted artifact loaded in restricted environment using safe format.

23. **Question:** Why record data snapshot?
   **Answer:** Reproduce training/evaluation and trace data provenance.

24. **Question:** What is SBOM for model package?
   **Answer:** Inventory of software dependencies bundled with model artifact.

25. **Question:** How handle compromised artifact?
   **Answer:** Quarantine, locate by digest, revoke trust and restore verified build.

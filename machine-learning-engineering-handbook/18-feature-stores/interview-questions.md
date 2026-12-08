# Feature Stores interview questions and answers

1. **Question:** What is a feature store?
   **Answer:** Platform managing feature definitions and serving offline/online feature values.

2. **Question:** What is an offline store?
   **Answer:** Historical/batch feature storage for training and analysis.

3. **Question:** What is an online store?
   **Answer:** Low-latency serving store for prediction-time features.

4. **Question:** What is feature entity?
   **Answer:** Object/key identifying subject for feature values.

5. **Question:** What is point-in-time correctness?
   **Answer:** Only use values available at prediction time.

6. **Question:** What is training-serving skew?
   **Answer:** Different feature values/semantics during training versus inference.

7. **Question:** What is feature freshness?
   **Answer:** Age/delay of feature value relative to source events.

8. **Question:** What is materialization?
   **Answer:** Compute and write feature values to serving/storage layer.

9. **Question:** What is event time?
   **Answer:** Timestamp when event occurred, distinct from ingestion time.

10. **Question:** How handle late events?
   **Answer:** Define watermark/correction and update order based on event version.

11. **Question:** What is feature registry?
   **Answer:** Catalog of definitions, ownership, schema and usage.

12. **Question:** Why version features?
   **Answer:** Track semantic code/source changes and parity.

13. **Question:** What is a point-in-time join?
   **Answer:** Join historical features using a prediction timestamp cutoff.

14. **Question:** Why include tenant in key?
   **Answer:** Prevent cross-tenant collision/access in shared storage/cache.

15. **Question:** How monitor features?
   **Answer:** Freshness, missingness, range, distribution, read/write errors and skew.

16. **Question:** What is a feature backfill?
   **Answer:** Recompute historical feature values from source events.

17. **Question:** Why atomic version switch?
   **Answer:** Avoid serving partially rewritten features.

18. **Question:** What is feature deletion propagation?
   **Answer:** Remove required data across online/offline/derived copies.

19. **Question:** What is default-value risk?
   **Answer:** Silent missingness may shift model behavior and hide source failure.

20. **Question:** Why avoid future leakage?
   **Answer:** It creates unrealistically optimistic evaluation and production failure.

21. **Question:** What is Feast?
   **Answer:** Open-source feature store project.

22. **Question:** What is Feast offline/online store?
   **Answer:** Historical feature source and low-latency serving backend abstractions.

23. **Question:** What is skew metric?
   **Answer:** Difference between training and serving feature distributions/values.

24. **Question:** How choose feature platform?
   **Answer:** Based on access pattern, latency, governance, scale and operations.

25. **Question:** Does feature store guarantee parity?
   **Answer:** No; definitions, timestamps and materialization must be validated.

# Probabilistic Data Structures interview questions and answers

1. **Question:** What is probabilistic data structure?
   **Answer:** Compact structure giving approximate answers with defined error behavior.

2. **Question:** What is Bloom false positive?
   **Answer:** Reports possible membership for item never inserted.

3. **Question:** Can standard Bloom false-negative?
   **Answer:** Not under correct insertion/query and no corruption/version mismatch.

4. **Question:** Can standard Bloom delete?
   **Answer:** No, clearing bits can affect other elements.

5. **Question:** What is Bloom optimal k?
   **Answer:** Approximately (m/n) ln 2 hash positions.

6. **Question:** What is HLL used for?
   **Answer:** Approximate distinct cardinality.

7. **Question:** What is HLL relative error?
   **Answer:** About 1.04/sqrt(register count) in standard regime.

8. **Question:** What is Count-Min error direction?
   **Answer:** Overestimates nonnegative frequencies due to collisions.

9. **Question:** What is Count-Min width?
   **Answer:** Controls additive error magnitude.

10. **Question:** What is Count-Min depth?
   **Answer:** Controls probability error bound.

11. **Question:** What is Cuckoo filter?
   **Answer:** Approximate membership structure supporting deletion via fingerprints/buckets.

12. **Question:** Why hash seed compatibility?
   **Answer:** Merges and lookups require consistent bucket/register assignment.

13. **Question:** When not use sketch?
   **Answer:** Exact billing, authorization or destructive decisions needing authoritative truth.

14. **Question:** What is Bloom filter use?
   **Answer:** Avoid expensive exact lookup for definitely absent items.

15. **Question:** What does positive Bloom mean?
   **Answer:** Maybe present; verify exact source.

16. **Question:** What is saturation?
   **Answer:** High occupancy/load increasing error or insertion failure.

17. **Question:** How evaluate estimate?
   **Answer:** Compare against exact sampled ground truth over ranges/seeds.

18. **Question:** What is mergeable sketch?
   **Answer:** Structure whose compatible partial summaries can be combined.

19. **Question:** Why secure hash?
   **Answer:** Prevent adversarial collision or targeted saturation.

20. **Question:** What is false-negative control?
   **Answer:** Ensure inserts visible and hash/config versions consistent.

21. **Question:** What is HLL precision tradeoff?
   **Answer:** More registers use more memory and lower relative error.

22. **Question:** What is heavy hitter?
   **Answer:** Item with frequency above threshold tracked approximately/exactly.

23. **Question:** Does sketch save memory?
   **Answer:** Often for approximate summary, with correctness tradeoff.

24. **Question:** What should serialization store?
   **Answer:** Algorithm/version, dimensions, seeds/hash parameters and state.

25. **Question:** What does toy Bloom lab prove?
   **Answer:** Membership behavior for one small implementation, not target false-positive guarantees.

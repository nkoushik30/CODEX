# Recommendation Systems interview questions and answers

1. **Question:** What is candidate generation?
   **Answer:** Retrieve a manageable set of items before final ranking.

2. **Question:** What is re-ranking?
   **Answer:** Adjust ranked items for constraints such as diversity or policy.

3. **Question:** What is collaborative filtering?
   **Answer:** Use interaction patterns across users/items to recommend.

4. **Question:** What is content-based recommendation?
   **Answer:** Match user preferences with item attributes.

5. **Question:** What is implicit feedback?
   **Answer:** Behavioral interactions without explicit rating semantics.

6. **Question:** What is cold start?
   **Answer:** Little interaction history for new user/item.

7. **Question:** What is precision@k?
   **Answer:** Relevant items among top k divided by k/defined count.

8. **Question:** What is NDCG?
   **Answer:** Ranking quality with relevance gain discounted by position.

9. **Question:** What is catalog coverage?
   **Answer:** Fraction of catalog items surfaced/recommended.

10. **Question:** What is novelty?
   **Answer:** Degree recommendations surface less-known/unexpected items.

11. **Question:** Why temporal split?
   **Answer:** Avoid future events leaking into train and mimic serving.

12. **Question:** What is exposure bias?
   **Answer:** Observed interactions depend on prior recommendation/display policy.

13. **Question:** What is propensity?
   **Answer:** Probability item/action was exposed/selected under logging policy.

14. **Question:** What is IPS?
   **Answer:** Inverse propensity weighting to adjust selection bias under assumptions.

15. **Question:** Why popularity baseline?
   **Answer:** Simple strong benchmark and cold-start fallback.

16. **Question:** What is matrix factorization?
   **Answer:** Represent users/items in low-dimensional latent factors.

17. **Question:** What is BPR?
   **Answer:** Pairwise ranking objective for implicit preference.

18. **Question:** Why separate retrieval/ranking?
   **Answer:** Control latency and candidate recall separately from fine-grained score.

19. **Question:** What is diversity metric?
   **Answer:** Measures dissimilarity/coverage across recommended list.

20. **Question:** What is feedback loop?
   **Answer:** Recommendations alter exposure and future interaction data.

21. **Question:** Why A/B guardrails?
   **Answer:** Prevent gains in one metric from harming safety/latency/retention.

22. **Question:** How handle privacy deletion?
   **Answer:** Propagate to raw events, features, models/embeddings and caches as policy requires.

23. **Question:** What is ANN?
   **Answer:** Approximate nearest neighbor retrieval.

24. **Question:** What should fallback do?
   **Answer:** Return eligible safe candidates when personalization is unavailable.

25. **Question:** Does offline metric prove business lift?
   **Answer:** No, online and long-term behavior can differ.

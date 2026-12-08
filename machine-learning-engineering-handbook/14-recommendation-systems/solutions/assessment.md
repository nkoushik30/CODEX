# Recommendation Systems assessment answer key

1. **Expected answer:** Retrieve a manageable set of items before final ranking.
2. **Expected answer:** Adjust ranked items for constraints such as diversity or policy.
3. **Expected answer:** Use interaction patterns across users/items to recommend.
4. **Expected answer:** Match user preferences with item attributes.
5. **Expected answer:** Behavioral interactions without explicit rating semantics.
6. **Expected answer:** Little interaction history for new user/item.
7. **Expected answer:** Relevant items among top k divided by k/defined count.
8. **Expected answer:** Ranking quality with relevance gain discounted by position.
9. **Expected answer:** Fraction of catalog items surfaced/recommended.
10. **Expected answer:** Degree recommendations surface less-known/unexpected items.
11. **Expected answer:** Avoid future events leaking into train and mimic serving.
12. **Expected answer:** Observed interactions depend on prior recommendation/display policy.
13. **Expected answer:** Probability item/action was exposed/selected under logging policy.
14. **Expected answer:** Inverse propensity weighting to adjust selection bias under assumptions.
15. **Expected answer:** Simple strong benchmark and cold-start fallback.
16. **Expected answer:** Represent users/items in low-dimensional latent factors.
17. **Expected answer:** Pairwise ranking objective for implicit preference.
18. **Expected answer:** Control latency and candidate recall separately from fine-grained score.
19. **Expected answer:** Measures dissimilarity/coverage across recommended list.
20. **Expected answer:** Recommendations alter exposure and future interaction data.
21. **Expected answer:** Prevent gains in one metric from harming safety/latency/retention.
22. **Expected answer:** Propagate to raw events, features, models/embeddings and caches as policy requires.
23. **Expected answer:** Approximate nearest neighbor retrieval.
24. **Expected answer:** Return eligible safe candidates when personalization is unavailable.
25. **Expected answer:** No, online and long-term behavior can differ.
26. **Expected answer:** Specify user action/value horizon, eligible catalog, safety and long-term guardrails.
27. **Expected answer:** Rank eligible items by train-period interaction count and compare held-out metric.
28. **Expected answer:** Compare item similarity, factorization or implicit feedback model to data sparsity/scale.
29. **Expected answer:** Define event confidence, negative sampling, exposure and recency weighting.
30. **Expected answer:** Train before cutoff and test future interactions; respect user/item histories available at issue time.

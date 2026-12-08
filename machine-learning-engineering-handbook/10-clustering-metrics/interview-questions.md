# Clustering Metrics interview questions and answers

1. **Question:** What does silhouette compare?
   **Answer:** Within-cluster average distance with the nearest competing-cluster average distance.

2. **Question:** What values can silhouette take?
   **Answer:** -1 to 1 under its standard definition.

3. **Question:** What does a negative silhouette suggest?
   **Answer:** The point may be closer on average to another cluster than its assigned cluster.

4. **Question:** Does high silhouette prove useful segments?
   **Answer:** No; it reflects geometry under a chosen representation and distance.

5. **Question:** What is ARI used for?
   **Answer:** Comparing two partitions or cluster labels with adjustment for chance.

6. **Question:** When is NMI applicable?
   **Answer:** When reference labels exist and information overlap is the intended comparison.

7. **Question:** Why scale features?
   **Answer:** Distance-based methods are sensitive to units and scales.

8. **Question:** Does standardization always help?
   **Answer:** No; it changes geometry and can amplify noisy features.

9. **Question:** What is a metric caveat with density-based clustering?
   **Answer:** Noise and irregular shapes can make centroid/separation metrics misleading.

10. **Question:** Why report cluster sizes?
   **Answer:** An aggregate score can hide tiny or dominant clusters with poor utility.

11. **Question:** What does stability evaluate?
   **Answer:** Whether assignments persist under reasonable data or fitting perturbations.

12. **Question:** How do you align cluster ids across fits?
   **Answer:** Use a matching procedure such as maximum-overlap assignment before per-cluster comparisons.

13. **Question:** Why is a singleton problematic for silhouette?
   **Answer:** Its within-cluster distance is undefined by the general formula and receives a special convention.

14. **Question:** What are silhouette’s label count requirements?
   **Answer:** At least two clusters and fewer clusters than samples.

15. **Question:** What is the computational concern for exact silhouette?
   **Answer:** Pairwise distance computation can be expensive in time and memory at scale.

16. **Question:** What is external validation?
   **Answer:** Comparison to supplied reference labels.

17. **Question:** What limitation do reference labels carry?
   **Answer:** They can be incomplete, subjective or misaligned with the desired segments.

18. **Question:** What should be fixed before metric comparison?
   **Answer:** Feature preprocessing, distance, sample policy and candidate definition.

19. **Question:** Why inspect per-cluster summaries?
   **Answer:** Global averages conceal imbalance, noise and failing segments.

20. **Question:** How should DBSCAN noise be reported?
   **Answer:** State the noise fraction and how it is handled in each metric.

21. **Question:** Can ARI compare different cluster counts?
   **Answer:** Yes; it compares pairwise co-assignment and adjusts for chance.

22. **Question:** Why avoid repeated use of held-out labels?
   **Answer:** Repeated selection adapts to that set and biases final performance evidence.

23. **Question:** What is a practical role for domain review?
   **Answer:** Assess interpretability, actionability and whether proposed segments make sense.

24. **Question:** How can sampling bias stability results?
   **Answer:** Rare groups or boundaries may be omitted; preserve relevant strata/groups.

25. **Question:** What does a high Calinski–Harabasz score mean?
   **Answer:** Strong between-cluster dispersion relative to within-cluster dispersion under that definition.

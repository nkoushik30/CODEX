# Traditional NLP interview questions and answers

1. **Question:** What is bag-of-words?
   **Answer:** Sparse vector of token counts/presence ignoring order.

2. **Question:** What is TF-IDF?
   **Answer:** Term count weighted by inverse document prevalence.

3. **Question:** What is n-gram?
   **Answer:** Contiguous sequence of n tokens/characters.

4. **Question:** What is Multinomial Naive Bayes?
   **Answer:** Bayes classifier using class-conditioned feature counts.

5. **Question:** What assumption does NB make?
   **Answer:** Conditional feature independence given class.

6. **Question:** What is logistic regression?
   **Answer:** Linear classifier modeling log odds with regularization.

7. **Question:** What is linear SVM?
   **Answer:** Classifier maximizing margin in feature space.

8. **Question:** What is CRF?
   **Answer:** Conditional model for structured label sequences.

9. **Question:** What is exact span F1?
   **Answer:** Entity metric requiring exact boundary and type match.

10. **Question:** Why train-only vocabulary fit?
   **Answer:** Avoid test corpus leakage into feature representation.

11. **Question:** What is macro F1?
   **Answer:** Unweighted classwise F1 average.

12. **Question:** What is calibration?
   **Answer:** Agreement of predicted probabilities with outcome frequencies.

13. **Question:** Why use character ngrams?
   **Answer:** Capture morphology, misspellings and subword patterns.

14. **Question:** What is sparse matrix?
   **Answer:** Matrix with mostly zero entries stored efficiently.

15. **Question:** Why regularize?
   **Answer:** Limit overfit by penalizing large model coefficients.

16. **Question:** What is temporal split?
   **Answer:** Train on past and evaluate on later examples.

17. **Question:** Why group split?
   **Answer:** Keep correlated documents/author/source together.

18. **Question:** What is majority baseline?
   **Answer:** Predict most frequent class as a minimal comparison.

19. **Question:** What is data leakage?
   **Answer:** Evaluation information influences training or model choice.

20. **Question:** How control vocabulary size?
   **Answer:** Frequency thresholds, feature cap and n-gram range.

21. **Question:** What does rule-based NLP trade?
   **Answer:** Interpretability/control against brittleness and coverage.

22. **Question:** What is precision?
   **Answer:** Fraction of predicted positives that are correct.

23. **Question:** What is recall?
   **Answer:** Fraction of actual positives recovered.

24. **Question:** When is accuracy misleading?
   **Answer:** Severe class imbalance or asymmetric error costs.

25. **Question:** What does linear text model miss?
   **Answer:** Rich contextual and long-range semantic interactions.

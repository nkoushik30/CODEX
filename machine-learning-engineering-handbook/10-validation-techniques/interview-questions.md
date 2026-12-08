# Validation Techniques interview questions and answers

1. **Question:** What is validation leakage?
   **Answer:** Information from validation/test influences fitting or selection.

2. **Question:** When use GroupKFold?
   **Answer:** When related samples must stay in one fold.

3. **Question:** When use forward time split?
   **Answer:** When deployment predicts later observations from earlier data.

4. **Question:** What does stratification preserve?
   **Answer:** Approximate class proportions.

5. **Question:** Does stratification prevent time leakage?
   **Answer:** No.

6. **Question:** Why use a preprocessing pipeline?
   **Answer:** Transforms fit only on the current training fold.

7. **Question:** What is nested CV?
   **Answer:** An inner model-selection loop within outer performance-estimation folds.

8. **Question:** What is a validation gap?
   **Answer:** An excluded interval to prevent overlapping information windows.

9. **Question:** Why reserve test data?
   **Answer:** To estimate final selected performance without tuning adaptation.

10. **Question:** What is rolling-origin evaluation?
   **Answer:** Repeated training on past windows and validation on later windows.

11. **Question:** Is fold standard deviation a confidence interval?
   **Answer:** Not by itself; folds are dependent and deployment sampling may differ.

12. **Question:** How assess unseen-site generalization?
   **Answer:** Hold out sites or group by site.

13. **Question:** What creates target leakage?
   **Answer:** A feature encodes unavailable future or target information.

14. **Question:** Which timestamp matters?
   **Answer:** When the feature became available to the prediction system.

15. **Question:** Why audit duplicates?
   **Answer:** They can cross folds and make validation trivially easy.

16. **Question:** What is label delay?
   **Answer:** Time from outcome to when its label becomes available.

17. **Question:** Why not tune repeatedly on test?
   **Answer:** It adapts model choices to the test sample and biases the estimate.

18. **Question:** What is an outer nested-CV fold estimating?
   **Answer:** The performance of the complete selection procedure.

19. **Question:** What should split documentation include?
   **Answer:** Protocol, boundaries/groups, seeds, transforms, metrics and counts.

20. **Question:** Why show per-period scores?
   **Answer:** Pooled averages can hide temporal degradation.

21. **Question:** Does a validation score guarantee future quality?
   **Answer:** No, it is conditional on sample and protocol assumptions.

22. **Question:** What does GroupKFold not guarantee?
   **Answer:** Temporal ordering or class balance.

23. **Question:** What does TimeSeriesSplit not guarantee?
   **Answer:** Group disjointness or feature availability.

24. **Question:** What does the provided splitter return?
   **Answer:** Expanding train and forward validation index lists.

25. **Question:** What does the fixture not inspect?
   **Answer:** Feature-generation leakage, groups, label delays or deployment representativeness.

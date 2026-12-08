# Validation Techniques assessment answer key

1. **Expected answer:** Information from validation/test influences fitting or selection.
2. **Expected answer:** When related samples must stay in one fold.
3. **Expected answer:** When deployment predicts later observations from earlier data.
4. **Expected answer:** Approximate class proportions.
5. **Expected answer:** No.
6. **Expected answer:** Transforms fit only on the current training fold.
7. **Expected answer:** An inner model-selection loop within outer performance-estimation folds.
8. **Expected answer:** An excluded interval to prevent overlapping information windows.
9. **Expected answer:** To estimate final selected performance without tuning adaptation.
10. **Expected answer:** Repeated training on past windows and validation on later windows.
11. **Expected answer:** Not by itself; folds are dependent and deployment sampling may differ.
12. **Expected answer:** Hold out sites or group by site.
13. **Expected answer:** A feature encodes unavailable future or target information.
14. **Expected answer:** When the feature became available to the prediction system.
15. **Expected answer:** They can cross folds and make validation trivially easy.
16. **Expected answer:** Time from outcome to when its label becomes available.
17. **Expected answer:** It adapts model choices to the test sample and biases the estimate.
18. **Expected answer:** The performance of the complete selection procedure.
19. **Expected answer:** Protocol, boundaries/groups, seeds, transforms, metrics and counts.
20. **Expected answer:** Pooled averages can hide temporal degradation.
21. **Expected answer:** No, it is conditional on sample and protocol assumptions.
22. **Expected answer:** Temporal ordering or class balance.
23. **Expected answer:** Group disjointness or feature availability.
24. **Expected answer:** Expanding train and forward validation index lists.
25. **Expected answer:** Feature-generation leakage, groups, label delays or deployment representativeness.
26. **Expected answer:** To ensure each feature existed at prediction time.
27. **Expected answer:** Evidence under a distinct population or collection process.
28. **Expected answer:** Use forward chaining and preserve forecast horizon/label delay; add a gap if windows overlap.
29. **Expected answer:** Use group-aware splitting and assert disjoint group identities.
30. **Expected answer:** Fit scaler inside a pipeline separately within every training fold.

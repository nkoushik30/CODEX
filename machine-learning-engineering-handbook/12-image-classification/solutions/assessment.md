# Image Classification assessment answer key

1. **Expected answer:** Each example has exactly one class among mutually exclusive classes.
2. **Expected answer:** Each example may carry several independent labels.
3. **Expected answer:** Softmax normalizes mutually exclusive classes; sigmoid scores independent labels.
4. **Expected answer:** Evaluation information/dependency contaminates training or model selection.
5. **Expected answer:** Correlated images from one patient across splits inflate generalization estimates.
6. **Expected answer:** Unweighted average of per-class F1.
7. **Expected answer:** When several ranked candidates are operationally useful.
8. **Expected answer:** Agreement between predicted confidence and empirical correctness frequency.
9. **Expected answer:** Use validation data and explicit false-positive/false-negative costs.
10. **Expected answer:** Prevent repeated selection overfitting to final evaluation.
11. **Expected answer:** Compatible preprocessing, provenance/license and domain-gap evaluation.
12. **Expected answer:** Updating pretrained parameters on target task data.
13. **Expected answer:** Adjusting loss contribution per class to address imbalance.
14. **Expected answer:** Counts of true versus predicted class outcomes.
15. **Expected answer:** Aggregate accuracy can hide missed rare classes.
16. **Expected answer:** Declining automated label when confidence/risk policy requires review.
17. **Expected answer:** Split original groups first; augment only training data.
18. **Expected answer:** Calibration transform on logits fit to held-out validation.
19. **Expected answer:** Images within patient/video are not independent samples.
20. **Expected answer:** Deployment data distribution differs from training/evaluation distribution.
21. **Expected answer:** Error costs, class imbalance, calibration and subgroup performance.
22. **Expected answer:** Preprocessing, labels, weights/version, thresholds and runtime constraints.
23. **Expected answer:** Track input/label proxies and periodically audit outcomes by segment.
24. **Expected answer:** No; choose using validation then report test once.
25. **Expected answer:** Arithmetic on provided arrays, not learned model quality.
26. **Expected answer:** Choose softmax cross-entropy for mutually exclusive labels or sigmoid BCE for multilabel; document target encoding.
27. **Expected answer:** Split by source patient/subject/video/site before crops and augmentation.
28. **Expected answer:** Compare class weighting/sampling/focal loss, report per-class metrics and calibration.
29. **Expected answer:** Verify weight provenance/normalization, train head then cautiously unfreeze with lower LR.
30. **Expected answer:** Optimize stated operating cost on validation only; freeze before final test.

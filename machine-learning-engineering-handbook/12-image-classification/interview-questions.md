# Image Classification interview questions and answers

1. **Question:** What is single-label classification?
   **Answer:** Each example has exactly one class among mutually exclusive classes.

2. **Question:** What is multi-label classification?
   **Answer:** Each example may carry several independent labels.

3. **Question:** Softmax versus sigmoid?
   **Answer:** Softmax normalizes mutually exclusive classes; sigmoid scores independent labels.

4. **Question:** What is data leakage?
   **Answer:** Evaluation information/dependency contaminates training or model selection.

5. **Question:** Why split by patient?
   **Answer:** Correlated images from one patient across splits inflate generalization estimates.

6. **Question:** What is macro F1?
   **Answer:** Unweighted average of per-class F1.

7. **Question:** When use top-k accuracy?
   **Answer:** When several ranked candidates are operationally useful.

8. **Question:** What is calibration?
   **Answer:** Agreement between predicted confidence and empirical correctness frequency.

9. **Question:** How choose a threshold?
   **Answer:** Use validation data and explicit false-positive/false-negative costs.

10. **Question:** Why freeze test set?
   **Answer:** Prevent repeated selection overfitting to final evaluation.

11. **Question:** What does transfer learning need?
   **Answer:** Compatible preprocessing, provenance/license and domain-gap evaluation.

12. **Question:** What is fine-tuning?
   **Answer:** Updating pretrained parameters on target task data.

13. **Question:** What is class weighting?
   **Answer:** Adjusting loss contribution per class to address imbalance.

14. **Question:** What is a confusion matrix?
   **Answer:** Counts of true versus predicted class outcomes.

15. **Question:** Why report per-class recall?
   **Answer:** Aggregate accuracy can hide missed rare classes.

16. **Question:** What is abstention?
   **Answer:** Declining automated label when confidence/risk policy requires review.

17. **Question:** How avoid augmentation leakage?
   **Answer:** Split original groups first; augment only training data.

18. **Question:** What is temperature scaling?
   **Answer:** Calibration transform on logits fit to held-out validation.

19. **Question:** Why use group confidence intervals?
   **Answer:** Images within patient/video are not independent samples.

20. **Question:** What is domain shift?
   **Answer:** Deployment data distribution differs from training/evaluation distribution.

21. **Question:** What does top-1 accuracy miss?
   **Answer:** Error costs, class imbalance, calibration and subgroup performance.

22. **Question:** What should an inference contract contain?
   **Answer:** Preprocessing, labels, weights/version, thresholds and runtime constraints.

23. **Question:** How monitor drift?
   **Answer:** Track input/label proxies and periodically audit outcomes by segment.

24. **Question:** Should test threshold be retuned?
   **Answer:** No; choose using validation then report test once.

25. **Question:** What does metric-only lab establish?
   **Answer:** Arithmetic on provided arrays, not learned model quality.

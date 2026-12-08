# Loss Functions interview questions and answers

1. **Question:** What does MSE penalize?
   **Answer:** Squared residuals, emphasizing large errors.

2. **Question:** What does MAE penalize?
   **Answer:** Absolute residual magnitude.

3. **Question:** What does Huber do near zero?
   **Answer:** Quadratic penalty.

4. **Question:** What does Huber do beyond delta?
   **Answer:** Linear penalty.

5. **Question:** What does pinball loss target?
   **Answer:** A conditional quantile.

6. **Question:** What is BCE?
   **Answer:** Bernoulli negative log likelihood for binary targets.

7. **Question:** Why logits-based BCE?
   **Answer:** Stable computation without explicit sigmoid/log extremes.

8. **Question:** What is cross entropy?
   **Answer:** Negative log likelihood of target class under predicted categorical distribution.

9. **Question:** Can class weights improve calibration automatically?
   **Answer:** No.

10. **Question:** What is focal loss used for?
   **Answer:** Reweighting difficult examples, often under imbalance; requires validation.

11. **Question:** What is loss reduction?
   **Answer:** How element losses aggregate, such as sum or mean.

12. **Question:** Why does reduction affect learning rate?
   **Answer:** Gradient magnitude changes with scaling.

13. **Question:** What is masking?
   **Answer:** Exclude invalid/missing target entries from loss contribution.

14. **Question:** Why distinguish loss and metric?
   **Answer:** Optimization objective may differ from user-facing performance goal.

15. **Question:** What is overconfident loss?
   **Answer:** Large penalty for confident wrong probabilistic predictions.

16. **Question:** What is label smoothing?
   **Answer:** Replace one-hot targets with softened distribution.

17. **Question:** Why validate sample weights?
   **Answer:** They alter objective and may distort represented population.

18. **Question:** What is quantile asymmetry?
   **Answer:** Under/overprediction penalties differ according to requested quantile.

19. **Question:** Why avoid tuning on test loss?
   **Answer:** Repeated selection contaminates final estimate.

20. **Question:** How test a loss derivative?
   **Answer:** Compare analytic gradient with finite differences on small inputs.

21. **Question:** What does stable BCE formula avoid?
   **Answer:** Overflow/underflow from direct exponentials/log probabilities.

22. **Question:** What is class-imbalance baseline?
   **Answer:** Simple prediction/reference score to contextualize chosen loss/metric.

23. **Question:** What does the lab implement?
   **Answer:** Binary cross entropy from logits and scalar Huber values.

24. **Question:** Does lower training loss guarantee generalization?
   **Answer:** No.

25. **Question:** What evidence supports loss choice?
   **Answer:** Task alignment, held-out metrics, split validity and calibration/error analysis.

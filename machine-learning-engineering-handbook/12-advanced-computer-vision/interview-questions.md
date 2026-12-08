# Advanced Computer Vision interview questions and answers

1. **Question:** What is self-supervised learning?
   **Answer:** Learning representations from intrinsic structure without manually assigned labels for every example.

2. **Question:** What is contrastive learning?
   **Answer:** Training representations to align positives and separate negatives under defined views.

3. **Question:** What is domain shift?
   **Answer:** Change in input/label relationship or distribution between training and target.

4. **Question:** What is test-time adaptation?
   **Answer:** Updating model behavior using target inputs at inference/deployment time.

5. **Question:** Why can adaptation leak?
   **Answer:** Evaluation examples influence model updates or configuration.

6. **Question:** What is temporal consistency?
   **Answer:** Stability of predictions across related video frames.

7. **Question:** What is coordinate frame?
   **Answer:** Reference axes/origin defining geometric representation.

8. **Question:** Why calibrate 3D sensors?
   **Answer:** Align coordinate systems and measurements.

9. **Question:** What is vision-language retrieval?
   **Answer:** Ranking image/text pairs in shared representation space.

10. **Question:** What is generation hallucination?
   **Answer:** Generated content unsupported by image evidence.

11. **Question:** What is threat model?
   **Answer:** Defined adversary capabilities, targets and constraints.

12. **Question:** What is model provenance?
   **Answer:** Origin, version, data/weights source and usage rights history.

13. **Question:** Why split videos by sequence?
   **Answer:** Adjacent frames are correlated and can leak near-identical content.

14. **Question:** What is ablation?
   **Answer:** Controlled removal/change of component to estimate contribution.

15. **Question:** What belongs in model card?
   **Answer:** Intended use, data/provenance, evaluation, limits and risk controls.

16. **Question:** What is p95 latency?
   **Answer:** Latency at or below which 95 percent of measured requests complete.

17. **Question:** Why benchmark end to end?
   **Answer:** Preprocessing and postprocessing can dominate model runtime.

18. **Question:** What is augmentation invariance?
   **Answer:** Assumption that transformation should preserve task-relevant representation/label.

19. **Question:** Why report subgroup metrics?
   **Answer:** Aggregate can hide systematic failures.

20. **Question:** What is out-of-distribution input?
   **Answer:** Input differs materially from training/evaluation distribution.

21. **Question:** How handle uncertainty?
   **Answer:** Calibrated thresholds, abstention and human escalation according to costs.

22. **Question:** What is reproducibility manifest?
   **Answer:** Pinned information needed to recreate experiment and evaluation.

23. **Question:** Can benchmark prove safety?
   **Answer:** No, only evidence under its tested protocol and distribution.

24. **Question:** What is 3D point cloud?
   **Answer:** Set of spatial points, often with features, representing measured geometry.

25. **Question:** What does lab support?
   **Answer:** Task/metric reasoning only, not a vision model execution.

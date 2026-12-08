# Hyperparameter Optimization interview questions and answers

1. **Question:** What does hyperparameter search optimize?
   **Answer:** A validation-based selection criterion over training procedures.

2. **Question:** What is grid search?
   **Answer:** Exhaustive evaluation of a finite parameter product.

3. **Question:** What is random search useful for?
   **Answer:** Exploring broad spaces when only some dimensions matter.

4. **Question:** What is successive halving?
   **Answer:** Allocate small resources broadly, then more to promising candidates.

5. **Question:** What is a Bayesian search?
   **Answer:** Use a surrogate of prior trials to propose subsequent candidates.

6. **Question:** Why does selection create optimism?
   **Answer:** The maximum of noisy validation estimates tends to be high.

7. **Question:** Why keep a final test set?
   **Answer:** Estimate selected procedure once without repeated tuning.

8. **Question:** What is nested CV?
   **Answer:** Inner selection and outer estimation of the selection pipeline.

9. **Question:** Why log-scale C?
   **Answer:** Regularization strength can matter multiplicatively across orders of magnitude.

10. **Question:** What should a trial record?
   **Answer:** Parameters, split, metric, seed, resource, score, runtime and status.

11. **Question:** Why put preprocessing in a pipeline?
   **Answer:** Fold-specific fitting avoids leakage.

12. **Question:** What is early-stopping bias?
   **Answer:** Candidates may rank differently at low versus full resource.

13. **Question:** Why predeclare primary metric?
   **Answer:** Prevents post-hoc metric selection to justify a preferred model.

14. **Question:** What is search budget?
   **Answer:** Bound on trials, time or compute allocated.

15. **Question:** Why set pre_dispatch?
   **Answer:** Limit queued work and memory pressure in parallel search.

16. **Question:** What is refit?
   **Answer:** Fit the best selected candidate on all supplied search training data.

17. **Question:** Does CV best score estimate final test performance unbiasedly?
   **Answer:** Not necessarily after search selection; nested/untouched test helps.

18. **Question:** What does a failed-trial record preserve?
   **Answer:** Evidence about search feasibility and reproducibility.

19. **Question:** Why keep a baseline?
   **Answer:** It verifies search adds value over simple reference.

20. **Question:** What is conditional search space?
   **Answer:** Some parameters apply only for certain model families/choices.

21. **Question:** What can Bayesian optimization overhead cost?
   **Answer:** Surrogate computation and sequential decision latency.

22. **Question:** Why compare equal budgets?
   **Answer:** Different trial count/resources confound search method evaluation.

23. **Question:** What does a synthetic test show?
   **Answer:** That code runs on a controlled fixture, not real-world model performance.

24. **Question:** Why limit parallel jobs?
   **Answer:** Avoid CPU/memory oversubscription and unstable resource pressure.

25. **Question:** What is the role of independent test?
   **Answer:** Final estimate after model selection is fixed.

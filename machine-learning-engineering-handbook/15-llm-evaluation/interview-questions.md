# LLM Evaluation interview questions and answers

1. **Question:** What is model evaluation?
   **Answer:** Measuring model behavior against defined tasks, users and acceptance criteria.

2. **Question:** What is construct validity?
   **Answer:** Whether a metric actually represents the quality concept it claims to measure.

3. **Question:** What is exact match?
   **Answer:** Metric requiring prediction equal normalized reference exactly.

4. **Question:** When use F1?
   **Answer:** When precision/recall balance over discrete labeled outcomes matters.

5. **Question:** What is calibration?
   **Answer:** Agreement between predicted confidence/probability and empirical correctness frequency.

6. **Question:** What is pairwise evaluation?
   **Answer:** Judge which of two outputs better follows a rubric for the same case.

7. **Question:** What is evaluator bias?
   **Answer:** Systematic preference unrelated to target quality, such as length or ordering.

8. **Question:** What is test leakage?
   **Answer:** Evaluation information influencing training, prompt tuning or model selection.

9. **Question:** Why use holdout set?
   **Answer:** Estimate generalization after choices are frozen.

10. **Question:** What is a safety regression?
   **Answer:** Worsening behavior on prohibited/allowed safety cases after a change.

11. **Question:** Why evaluate over-refusal?
   **Answer:** A system can refuse too many allowed requests and reduce utility.

12. **Question:** What is inter-rater agreement?
   **Answer:** Consistency among human reviewers applying a rubric.

13. **Question:** Why report confidence interval?
   **Answer:** Show uncertainty from finite sample rather than imply exact score.

14. **Question:** What is subgroup evaluation?
   **Answer:** Analyze performance across relevant user/task/language groups.

15. **Question:** What is online evaluation?
   **Answer:** Measure behavior in deployed use, with safe experimental design and monitoring.

16. **Question:** Why avoid using one benchmark?
   **Answer:** Narrow benchmarks omit deployment tasks, cohorts and failure modes.

17. **Question:** What is an evaluation rubric?
   **Answer:** Explicit criteria and examples guiding human or automated scoring.

18. **Question:** What is judge calibration?
   **Answer:** Compare judge ratings to trusted human assessments and correct observed bias.

19. **Question:** What is preference test?
   **Answer:** Compare model outputs on matched input and measure relative choice.

20. **Question:** What is abstention quality?
   **Answer:** Whether system declines when evidence/permission is insufficient while answering allowed cases.

21. **Question:** What should a regression suite contain?
   **Answer:** Representative, boundary, adversarial, subgroup, refusal and format cases.

22. **Question:** What is production drift?
   **Answer:** Changes in input/output distribution or behavior affecting quality.

23. **Question:** Why version evaluation data?
   **Answer:** Reproduce results and track label/source provenance.

24. **Question:** Can benchmark rank equal production quality?
   **Answer:** No; benchmark scope and distribution may not match deployment.

25. **Question:** What belongs in evaluation report?
   **Answer:** Task, sample, metrics, uncertainty, evaluator, subgroup and known limitations.

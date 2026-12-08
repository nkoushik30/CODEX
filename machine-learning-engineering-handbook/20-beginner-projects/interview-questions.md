# Beginner Projects interview questions and answers

1. **Question:** What makes a good beginner ML project?
   **Answer:** Clear objective, trustworthy data, baseline, valid evaluation and honest limitations.

2. **Question:** Why begin with baseline?
   **Answer:** Shows minimum performance and helps test whether complexity adds value.

3. **Question:** What is data leakage?
   **Answer:** Information unavailable at decision time or crossing split boundary contaminates evaluation.

4. **Question:** What is chronological split?
   **Answer:** Train on earlier data and evaluate on later period.

5. **Question:** Why group split?
   **Answer:** Keep related entities/sources from leaking across partitions.

6. **Question:** What is dummy classifier?
   **Answer:** Simple baseline using trivial class/strategy.

7. **Question:** What is confusion matrix?
   **Answer:** Counts true/false positives/negatives by class.

8. **Question:** What is macro F1?
   **Answer:** Average F1 across classes giving each class equal weight.

9. **Question:** What is cold-start coverage?
   **Answer:** Ability to recommend for new users/items with no history.

10. **Question:** What is naive forecast?
   **Answer:** Simple method such as last value/seasonal repeat used as benchmark.

11. **Question:** What is model card?
   **Answer:** Document intended use, data, evaluation and limitations.

12. **Question:** Why track license?
   **Answer:** Data/model use and distribution are governed by rights/terms.

13. **Question:** What is artifact digest?
   **Answer:** Hash identifying exact output bytes.

14. **Question:** Why validate API input?
   **Answer:** Prevent invalid shape/range and resource abuse.

15. **Question:** What is abstention?
   **Answer:** Decline/route uncertain prediction rather than force an answer.

16. **Question:** What is human review?
   **Answer:** Accountable person handles uncertain or consequential output.

17. **Question:** What belongs in README?
   **Answer:** Problem, setup, data, evaluation, result, limitations and evidence.

18. **Question:** What is reproducibility?
   **Answer:** Repeatable inputs/code/config/environment with known stochastic limits.

19. **Question:** Why remove PII?
   **Answer:** Reduce privacy risk and meet purpose/retention constraints.

20. **Question:** What is a fair data split?
   **Answer:** Split matching deployment generalization unit/time without leakage.

21. **Question:** What does notebook metric prove?
   **Answer:** Only measured data/code/split setup, not production performance.

22. **Question:** What is model threshold?
   **Answer:** Decision cutoff selected by costs/capacity and validation.

23. **Question:** Why monitor score distribution?
   **Answer:** Detect serving/input change but not directly prove performance loss.

24. **Question:** How report uncertainty?
   **Answer:** Include sample size, variability and confidence intervals where appropriate.

25. **Question:** What is project evidence tier?
   **Answer:** Label distinguishing design, prototype, benchmark, staging or production.

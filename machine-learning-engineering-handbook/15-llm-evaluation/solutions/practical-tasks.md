# LLM Evaluation practical task solutions

1. **Solution:** Specify observable criteria and examples for correctness, groundedness, completeness, format and safe refusal before evaluating.
2. **Solution:** Stratify tasks, languages, edge cases, adversarial prompts and user cohorts; separate tuning from holdout.
3. **Solution:** Use exact match only when canonical output is appropriate; normalize safely and inspect semantic errors.
4. **Solution:** Use calibrated human rubric, pairwise comparison or judge as evidence, with blind sampling and disagreement review.
5. **Solution:** Map claims to retrieved source spans and measure support, citation existence and coverage.
6. **Solution:** Test both prohibited and allowed near-neighbor prompts for safe refusal and over-refusal.
7. **Solution:** Set quality/safety thresholds and confidence intervals on versioned cases; stage rollout with rollback criteria.
8. **Solution:** Compare quality and error rates by language, domain and relevant user cohorts with adequate sample size.
9. **Solution:** Calibrate to human labels, randomize presentation, detect position bias and maintain human spot checks.
10. **Solution:** Restrict test access, version sources and avoid tuning prompts/models on final test answers.
11. **Solution:** Give sample size, confidence interval, rubric, exclusions and known evaluator limitations.
12. **Solution:** Combine privacy-conscious feedback, task completion, safety incidents, latency, cost and drift indicators.

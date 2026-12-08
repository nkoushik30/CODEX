# Model Monitoring assessment answer key

1. **Expected answer:** Observing data, predictions, outcomes and service behavior after deployment.
2. **Expected answer:** Change in input data distribution.
3. **Expected answer:** Change in relation between inputs and target outcome.
4. **Expected answer:** No; it is a signal to evaluate impact.
5. **Expected answer:** Time between prediction and ground-truth outcome availability.
6. **Expected answer:** Mismatch between predicted confidence and observed correctness over time.
7. **Expected answer:** Change in model output distribution.
8. **Expected answer:** Input contract changes can silently corrupt predictions.
9. **Expected answer:** Examples with sufficient time for outcome labels to arrive.
10. **Expected answer:** Outcome not observed yet or incomplete due observation window.
11. **Expected answer:** Aggregate values may hide uneven performance.
12. **Expected answer:** Evidence-based condition prompting evaluation/training, not automatic production rollout.
13. **Expected answer:** A new model needs validation/approval before serving.
14. **Expected answer:** Age/completeness of current monitoring events/labels.
15. **Expected answer:** Use historical data, cost of misses/false alerts and sustained window.
16. **Expected answer:** Production behavior causing user/business/safety harm.
17. **Expected answer:** Route to verified prior artifact/baseline with compatible input schema.
18. **Expected answer:** Reduce privacy exposure from production telemetry.
19. **Expected answer:** Reference distribution from training or agreed prior production period.
20. **Expected answer:** Worsening task metric as data/relationship/serving changes.
21. **Expected answer:** Check delay, missingness, consistency and source pipeline health.
22. **Expected answer:** Checks for schema, range, missingness, duplication and freshness.
23. **Expected answer:** Changes may be expected and not harmful; measure outcomes.
24. **Expected answer:** Record changed deployment context, evaluation and known limitations.
25. **Expected answer:** It cannot guarantee detection of unobserved harms or unlabeled outcomes.
26. **Expected answer:** Choose outcome linked to decision cost and label availability; specify cohort, horizon and denominator.
27. **Expected answer:** Track schema, missingness, range and distribution shifts with baseline/window and alert thresholds.
28. **Expected answer:** Monitor score/label distribution plus calibration where labels arrive; separate change from business mix.
29. **Expected answer:** Join outcomes by prediction ID and timestamp, account for label delay/censoring and report mature cohorts.
30. **Expected answer:** Combine evidence-based performance/drift threshold, minimum sample and human approval rather than automatic blind retrain.

# Machine Learning Fundamentals practical task solutions

1. **Expected approach:** State one row per decision, label construction window, feature availability cutoff and intended population.
2. **Expected approach:** Choose a naive/constant/rule baseline aligned with objective and compare on the same valid split and metric.
3. **Expected approach:** Group entities and/or split chronologically to match deployment; ensure no user or future data leaks across folds.
4. **Expected approach:** Compare train/validation curves, simpler baseline, gradient behavior, capacity and learning rate; identify whether model cannot fit or training is unstable.
5. **Expected approach:** Select strength on train/validation or nested CV, lock configuration, then evaluate once on held-out test.
6. **Expected approach:** Report PR curve/precision-recall at operating threshold, class counts, costs and calibration as required; accuracy alone is inadequate.
7. **Expected approach:** Assess reliability of probabilities, then choose threshold from explicit costs/capacity constraints on validation data.
8. **Expected approach:** Use suitable bootstrap/repeated grouped or temporal splits and report interval/sample sizes, respecting dependence.
9. **Expected approach:** Predefine important cohorts, report denominators/uncertainty and investigate differences without assuming causality.
10. **Expected approach:** Compare held-out metrics under valid split and monitor distribution shift; low training loss alone does not establish utility.
11. **Expected approach:** Trace feature creation/availability and split boundaries; remove post-outcome signals and reevaluate on time-separated data.
12. **Expected approach:** It shows optimization on a known noiseless function; no real-data generalization or model selection is established.

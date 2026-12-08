# ML System Design Fundamentals

ML system design includes product decisions, data collection, labels, feature pipelines, training, evaluation, serving, human review, monitoring and governance. A high model metric does not guarantee product value: action policy, exposure, latency and user behavior matter. Start from the decision and its error costs.

## Architecture method

Clarify user/problem, scale, latency/freshness, availability, privacy and harm. Define prediction target/time and label horizon. Draw ingestion/feature store, training/evaluation, registry, serving, feedback and monitoring. Estimate data/compute/traffic/cost. Establish baseline and offline/online metrics. Name ownership and failure behavior at each boundary.

## Common patterns

Recommendation/search separates candidate generation and ranking, handles cold start, exposure/position bias, freshness and diversity. Fraud decisions require point-in-time features, cost/threshold, low latency, human review and delayed label evaluation. Batch scoring suits stable periodic decisions; online scoring suits current context but needs feature-service availability and capacity.

## Feedback and lifecycle

Capture exposures, actions and outcomes with context/propensity to understand selection effects. Keep evaluation leakage-safe and compare offline metrics to online experiments. Version data, features, model, index and runtime. Shadow/canary with task, safety, subgroup, latency and cost gates; maintain compatible fallback and rollback. Include threat model, privacy, deletion and incident owner.

## References

- [Google Rules of ML](https://developers.google.com/machine-learning/guides/rules-of-ml)
- [Designing Machine Learning Systems](https://www.oreilly.com/library/view/designing-machine-learning/9781098107956/)
- [RecSys 2023 tutorial on counterfactual evaluation](https://recsys.acm.org/recsys23/tutorials/)
- [NIST AI RMF](https://www.nist.gov/itl/ai-risk-management-framework)

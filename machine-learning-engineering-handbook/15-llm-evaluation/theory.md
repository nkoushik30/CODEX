# LLM Evaluation

LLM evaluation must begin with intended task, user population and decision risk. A fluent answer is not necessarily correct, grounded, safe or useful. No single benchmark captures all behavior, and automatic scores require validation against the intended construct.

## Test and metric design

Define rubric and acceptance thresholds before comparing versions. Build versioned datasets covering common work, boundary cases, adversarial inputs, multilingual/subgroup slices, refusals, structured output and known failure modes. Keep tuning and final holdout data separate; track provenance and contamination. Select metrics by task: exact match or structured validity where canonical, precision/recall/F1 for labels, ranking metrics for retrieval, and rubric/human review for open responses. Report denominators, exclusions and uncertainty.

## Human and model judges

Blind reviewers to version and presentation order where possible. Train reviewers on rubric examples and measure agreement/disagreement. LLM-as-judge can scale comparisons but may favor length, style, position or its own model family. Calibrate on human-labeled cases, randomize order, inspect disagreement and keep human spot checks. Score factual claims, evidence support, completeness, refusal and harmful behavior separately.

## Release and production evaluation

Use quality and safety gates plus staged rollout, canary cohort and rollback. Evaluate allowed near-neighbors alongside disallowed requests to detect over-refusal. Monitor task completion, user feedback, incidents, subgroup outcomes, latency and cost while minimizing retained personal data. Online experiments need guardrails and representative sample sizes; disclose limitations and uncertainty.

## References

- [HELM](https://crfm.stanford.edu/helm/)
- [OpenAI Evals](https://github.com/openai/evals)
- [NIST AI RMF](https://www.nist.gov/itl/ai-risk-management-framework)
- [RAGAS evaluation concepts](https://docs.ragas.io/en/stable/concepts/metrics/)

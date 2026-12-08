# Experiment design and human evaluation

**Priority:** P0 · **Prerequisites:** evaluation datasets, statistics and product requirements. **Goal:** compare AI system changes with controlled evidence and use human judgment consistently for outcomes not captured by automatic metrics.

## Define a question and comparison

State the hypothesis, treatment (model/prompt/retrieval/tool change), population, primary metric, guardrails and decision threshold before running. Keep a stable baseline. Change one major component when possible; multi-factor experiments need enough design to distinguish interactions. Record code, model/provider version, prompt, data/index, decoding, sample selection and dates.

Offline experiments can use paired cases: both systems answer the same inputs, reducing variability from different examples. Randomize presentation order in human review to reduce position effects. Bootstrap by the independent unit (for example users/documents) rather than individual correlated rows. Avoid repeated peeking and tuning on the final holdout. Statistical significance is not automatically practical value; include effect size, interval and cost/latency impact.

## Human review design

Human evaluation is useful for helpfulness, groundedness, tone and nuanced failure severity. Define a rubric with behaviorally anchored levels, positive/negative examples and abstention. Train reviewers on a pilot set, double-label a subset, examine disagreement and refine unclear criteria. Preserve original ratings and adjudication decisions. Report reviewer population, instructions, blinding, sample selection and agreement method.

Reviewers can be biased by brand/model familiarity, response order, verbosity, demographic assumptions and fatigue. Use blinded/randomized outputs, concise context and breaks. Do not ask reviewers to judge sensitive data beyond their authorization. Compensate fairly and follow privacy/retention rules. Human preferences are context-dependent and do not replace objective safety checks.

## Online experimentation

A/B tests expose users to variants and compare outcomes, but require stable assignment, sample-size/power planning, guardrail metrics, stopping rules and analysis of novelty/seasonality/interference. Ensure no user receives conflicting treatments where that invalidates assumptions. Protect users from risky variants with predeployment testing, exposure caps, rollback and human escalation. Do not run experiments on high-impact decisions without required review/consent.

## Practical tasks

1. Pre-register an offline comparison of two model/prompt versions with primary metric, guardrails, paired cases and stop/decision rule.
2. Design a human rubric for groundedness and citation correctness; double-label a subset and analyze disagreement.
3. Run a mock randomized experiment on synthetic data and compute an effect interval at the user-level, not row-level.
4. Write an experiment review that rejects a statistically significant but operationally harmful change.

## Assessment

1. Why define primary metric before evaluation?
2. How does paired comparison reduce noise?
3. What does double-labeling reveal?
4. Why randomize output order?
5. What is a guardrail metric?
6. How can repeated peeking bias an experiment?
7. Why does sample unit matter for uncertainty?
8. What are limitations of user preference judgments?
9. What should rollback triggers include?
10. Why is statistical significance not enough?

## Key notes

- Predefine hypothesis, population, metric and decision rule.
- Keep a stable baseline and record all versions.
- Paired cases help control item difficulty.
- Randomize/blind human comparisons where possible.
- Rubrics need anchored examples and reviewer calibration.
- Preserve disagreement and adjudication history.
- Account for fatigue, bias and reviewer privacy.
- Resample at independent user/document unit.
- Online tests need power, guardrails and stopping rules.
- Watch interference, seasonality and novelty effects.
- Statistical significance is not practical importance.
- Include cost, latency and safety impacts.
- Never expose users to unsafe variants without safeguards.
- Protect sensitive evaluation material.
- Make rollback operational before rollout.

## References and research status

[NIST AI RMF](https://www.nist.gov/itl/ai-risk-management-framework), [HELM](https://crfm.stanford.edu/helm/), and [Google A/B testing guide](https://research.google/pubs/practical-guide-to-controlled-experiments-on-the-web/). External pages could not be fetched due HTTP tunnel 403; no experiment was run.

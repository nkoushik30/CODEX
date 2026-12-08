# AI evaluation datasets and metrics

**Priority:** P0 · **Prerequisites:** supervised metrics, data provenance and prompt/model versioning. **Goal:** create an evaluation process that can detect regressions and represent intended use without leaking or overclaiming.

## Evaluation target

Start with the decision the system supports and define observable success/failure. Separate system-level outcomes (task completion, user effort, escalation) from component metrics (retrieval recall, schema validity, model score). A benchmark metric is a proxy; validate it against real user value and risk. Define unacceptable outcomes and abstention behavior, not only average quality.

## Dataset construction

Build a versioned set from representative, permitted examples. Cover common cases, boundary conditions, long/short inputs, languages/modalities, ambiguous inputs, adversarial attempts and failure cases. Keep personally sensitive examples minimized and access-controlled. Record source, license, sampling method, label rubric, annotator disagreement and exclusions. Remove or protect training examples that overlap with held-out evaluation when possible.

Use a development set for iteration and a final holdout for frozen release decisions. Repeatedly tuning to the same small evaluation set causes overfitting. Maintain a regression set of prior failures, but monitor that it remains representative and not excessively optimized against. Synthetic cases expand coverage but should be reviewed for realism and generator bias.

## Metric selection

For classification, precision/recall/F1 and calibration measure different behavior. For generation, exact match is suitable only when exact canonical output is the contract. Other dimensions include factual support, completeness, citation correctness, format validity, refusal behavior and harmful error severity. Define scoring rubric and examples. Aggregate scores should be complemented by severity-weighted review and error taxonomy.

LLM-as-judge can scale evaluation but may prefer its own style/family, be position-biased, miss factual errors or vary by prompt/model. Validate judges against human-labeled cases; use blinded ordering, calibration examples and disagreement review. Human rating quality needs clear rubric, reviewer training and inter-rater checks.

## Experiment discipline

Record model/provider/version, prompt, retrieval index, tool schemas, decoding settings, dataset hash, code, dependency environment, date, latency, cost and evaluation protocol. Compare versions on paired cases when appropriate. Use confidence intervals or bootstrap methods aligned to sampling unit. Predefine primary metrics and thresholds where practical. An online experiment requires privacy/consent, guardrails, sample-size plan, stop criteria and rollback.

## Release gate

A release decision should state minimum quality, maximum safety/latency/cost regressions, known untested areas, owners and rollback version. Include task segments where sufficient data exists; protect small groups and avoid unsupported fairness conclusions. Monitor production feedback with consent, access controls and delayed-label handling.

## Practical tasks

1. Create a 30-case benchmark with rubric, labels and source provenance; mark 5 adversarial/ambiguous examples.
2. Compare two prompt/model versions on paired examples; produce a metric table and categorized error analysis.
3. Calibrate an LLM judge against human ratings and quantify disagreement by error category.
4. Write a release gate with rollback triggers for quality, safety, p95 latency and cost per successful task.

## Assessment

1. Why define system outcome separately from component metric?
2. How can repeated use of a holdout overfit it?
3. When is exact-match valid?
4. What is a risk of LLM-as-judge?
5. How should paired comparisons be recorded?
6. Why can an average score hide critical failure?
7. What metadata makes an evaluation reproducible?
8. Why do synthetic tests need review?
9. What should an online experiment include?
10. How do delayed labels affect monitoring?

## Key notes

- Define intended decision and failure severity first.
- Component metrics do not equal user outcomes.
- Version dataset, labels, rubrics and sampling.
- Keep final holdout from tuning decisions.
- Exact match only fits exact contracts.
- Grounding, completeness and citation validity differ.
- Judge models have bias and blind spots.
- Calibrate judges against human decisions.
- Record all prompt/model/retrieval/tool versions.
- Use uncertainty estimates with correct sampling unit.
- Inspect errors, not just aggregates.
- Protect private evaluation data.
- Synthetic data may encode generator artifacts.
- Online tests need guardrails and stop criteria.
- Release gates include rollback and ownership.

## References and research status

[HELM](https://crfm.stanford.edu/helm/), [NIST AI RMF](https://www.nist.gov/itl/ai-risk-management-framework), [HELM paper](https://arxiv.org/abs/2211.09110), and [OpenAI evals documentation](https://platform.openai.com/docs/guides/evals). External pages could not be fetched due HTTP tunnel 403; no model evaluations were run.

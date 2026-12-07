# LLM evaluation and release gates

**Priority:** P0 · **Goal:** measure task performance with reproducible, representative evidence.

## Evaluation set design

Define user tasks, expected behavior and unacceptable outcomes before comparing prompts/models. Build a versioned set covering common, boundary, adversarial and high-impact cases. Record data provenance and avoid training/tuning on the held-out evaluation set. Synthetic examples can broaden coverage but may encode generator biases; validate them with humans.

Use exact metrics only when exact matching reflects the task. For generated answers assess factual support, completeness, formatting, policy adherence and citation validity. LLM-as-judge can scale review but exhibits position, style and model-family biases; calibrate against human judgments and inspect disagreements. Human review needs clear rubrics and reviewer agreement checks.

## Experiments

Change one major factor at a time where feasible; record model/provider/version, prompt, retrieval index, decoding, tool schema, dataset hash and environment. Use paired comparisons and appropriate statistical methods. Online A/B tests require guardrails, sample-size planning, privacy review and rollback triggers.

## Release gate

Set minimum task quality and maximum safety/latency/cost regression thresholds. Averages can hide critical subgroup or rare failures, so use severity-weighted reviews. Keep production feedback consented, access-controlled and de-identified where possible.

## Practical tasks

1. Create a 30-case benchmark and annotate expected behavior/rubric.
2. Compare two prompt/model versions and perform error analysis on regressions.
3. Calibrate an automated judge against human ratings and record disagreement.

## References

HELM: <https://crfm.stanford.edu/helm/> · NIST AI RMF: <https://www.nist.gov/itl/ai-risk-management-framework>

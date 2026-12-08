# Model lineage and release workflow

**Priority:** P0 · **Prerequisites:** data provenance, evaluation and inference serving. **Goal:** release AI artifacts with traceability, gated promotion, monitoring and rollback.

## Artifact lineage

A model release includes more than weights: source revision, dependency environment, data version, preprocessing/features, tokenizer, base model/adapters, prompt/template, retrieval index, evaluation report and serving configuration can all affect behavior. Record immutable identifiers and relationships. A model registry may manage metadata/stages but does not prove artifact quality, license compliance or secure access.

Lineage should answer: which input data/code/configuration produced this artifact; which checks passed; who approved it; where is it deployed; what is the prior known-good version? Keep sensitive raw data out of metadata. Enforce retention/access and artifact integrity.

## Release gates and promotion

A release pipeline validates schemas, tests deterministic transforms, runs evaluation and security scans, checks latency/cost budgets, then packages immutable artifacts. Promote the same model/prompt/index digest across environments. Rebuilding or re-embedding between stages can create a different system. Human approval should bind to exact artifact/config identifiers.

For AI systems, gate prompt, retrieval index, tool schema and model changes—not only weights. Test prompt injection, invalid outputs, abstention and access control. Canary by limited traffic or shadow mode; compare task, safety and operational metrics. A rollback may need reverting multiple coordinated artifacts (model, prompt, index, schema), not one weight file.

## Monitoring and drift

Monitor latency percentiles, throughput, error/timeout/rate-limit rates, token/compute use, queue depth and cost. Product metrics include task success, escalation/abstention and user feedback. Data drift signals distribution changes but does not prove quality has changed; labels may arrive late. Establish alert ownership and a response runbook. Avoid logging full prompts/completions by default; minimize and protect traces.

## Practical tasks

1. Produce a release manifest joining source, data/model/prompt/index versions and evaluation results.
2. Define gates for quality, safety, p95 latency and cost; simulate a failed gate.
3. Plan a canary and multi-artifact rollback for model + prompt + retrieval index update.
4. Add a drift alert and document how delayed labels determine whether retraining is warranted.

## Assessment

1. What belongs in model lineage beyond weights?
2. Why promote the same artifact digest?
3. How should approval bind to release?
4. Why must prompt/index/tool schema be versioned?
5. What is the limit of a drift metric?
6. Why might rollback involve multiple artifacts?
7. What should be monitored operationally and for user value?
8. Why minimize inference logs?
9. How do delayed labels affect monitoring?
10. What does registry stage metadata not guarantee?

## Key notes

- AI release includes model, data, prompt, index and serving config.
- Record immutable identifiers and approvals.
- Same artifact should be promoted across environments.
- A registry is not proof of quality/security.
- Evaluate safety and task quality before release.
- Canary/shadow reduces exposure but requires comparison design.
- Rollback may need coordinated artifact versions.
- Drift is a signal, not proof of quality loss.
- Track latency, errors, cost and outcome metrics.
- Labels may be delayed; define response window.
- Logs should minimize prompts/completions.
- Restrict access to lineage and artifacts.
- Preserve known-good version.
- Automate schema and security checks.
- Document runbook owner and escalation.

## References and research status

[MLflow Model Registry](https://mlflow.org/docs/latest/ml/model-registry/), [Kubeflow](https://www.kubeflow.org/docs/), and [Google SRE monitoring](https://sre.google/sre-book/monitoring-distributed-systems/). External pages returned HTTP tunnel 403; no release pipeline or registry was tested.

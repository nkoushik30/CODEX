# Production MLOps Projects

This phase applies MLOps principles across complete projects. Each project must begin with user/problem, decision and risk, data/label timing, success metrics, baseline and constraints. A notebook or unit-test fixture is not production evidence; clearly distinguish design, local prototype, benchmark, staging and deployed outcomes.

## Project portfolio

1. **Batch churn risk:** time-based label horizon, leakage-safe split, feature lineage, calibrated baseline, scheduled scoring, campaign evaluation and drift/label monitoring.
2. **Online fraud scoring:** point-in-time features, latency/availability, cost-sensitive threshold, idempotent event integration, human review, safety/appeal and delayed-label evaluation.
3. **Document classification:** taxonomy/label quality, privacy, confidence/abstention, API contract, feedback review and subgroup quality.
4. **RAG support assistant:** source ACL and deletion, chunk/retrieval evaluation, citations/claim support, injection defenses, bounded tools, handoff and cost.
5. **Visual defect inspection:** group/time split, rare-class recall, edge/plant connectivity, review/override, calibration and safe fallback.

## Required project structure

For every project deliver: problem/requirements and non-goals; users/data flow/trust boundaries; data contract and label timing; baseline and evaluation plan; architecture and alternatives; implementation/test artifacts; privacy/security and responsible AI review; deployment/rollout; SLO/monitoring/runbook/rollback; cost and capacity; observed evidence; limitations/residual risks; next actions. Include traceable versions of data, code, model, configuration and evaluation.

## References

- [Google ML production rules](https://developers.google.com/machine-learning/guides/rules-of-ml)
- [NIST AI RMF](https://www.nist.gov/itl/ai-risk-management-framework)
- [MLflow](https://mlflow.org/docs/latest/)
- [OWASP LLM Top 10](https://owasp.org/www-project-top-10-for-large-language-model-applications/)

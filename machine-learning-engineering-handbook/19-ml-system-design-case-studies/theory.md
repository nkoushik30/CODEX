# ML System Design Case Studies

These cases require the full lifecycle: product decision, data/labels, features, training, evaluation, serving, feedback, monitoring, governance and operations. State assumptions and distinguish design from observed evidence. The same model can be inappropriate under different decision costs or data constraints.

## Case portfolio

- **News recommendation:** candidate generation, ranker, exposure/position bias, diversity, freshness, safety and long-term satisfaction.
- **Fraud platform:** low-latency point-in-time features, calibrated risk, asymmetric costs, idempotent actions, review/appeal and delayed labels.
- **Personalized search:** lexical/vector retrieval, ranking, contextual signals, privacy, relevance and fallback.
- **Ad prediction:** impression/click/conversion windows, propensity, calibration, pacing and budget constraints.
- **Demand forecast:** horizon/granularity, chronological backtest, uncertainty, business loss and batch consumer contract.
- **Enterprise RAG:** tenant ACL, source sync/deletion, retrieval/citation quality, injection controls, bounded tools and human handoff.
- **Content moderation:** policy taxonomy, precision/recall trade-offs, adversarial evasion, human review, appeal and subgroup monitoring.

## Required analysis

Clarify functional/nonfunctional requirements and non-goals. Estimate events, storage, QPS/latency and cost. Define target/label timing, split, baseline and offline metrics. Diagram online/offline data, model and feedback paths. Address security/privacy, responsible AI, rollout, SLO, failure/fallback, monitoring and rollback. Report limitations and evidence level honestly.

## References

- [Google Rules of ML](https://developers.google.com/machine-learning/guides/rules-of-ml)
- [RecSys](https://recsys.acm.org/)
- [NIST AI RMF](https://www.nist.gov/itl/ai-risk-management-framework)
- [OWASP LLM Top 10](https://owasp.org/www-project-top-10-for-large-language-model-applications/)

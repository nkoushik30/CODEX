# Recommendation Systems

Recommendation systems select and rank items for users or contexts. Clarify candidate catalog, user/item events, freshness, cold start, diversity, safety, latency, business constraints and feedback loop. Separate candidate generation from ranking and re-ranking so recall/latency and policy can be measured independently.

## Signals and methods

Content-based systems represent item/user attributes and match preferences; they can recommend new items with metadata but risk overspecialization. Collaborative filtering exploits interactions: user-user or item-item similarity, matrix factorization, implicit ALS/BPR and neural methods. Explicit ratings differ from implicit clicks/views/purchases; implicit events need confidence/negative sampling assumptions. Popularity and editorial baselines are essential. Hybrid systems combine content, collaborative and contextual signals.

A two-stage system retrieves candidates from several sources, merges/deduplicates, applies eligibility/safety filters and ranks by predicted utility. Re-ranking may enforce freshness, diversity, inventory, policy or exploration. Embedding retrieval uses approximate nearest neighbor and should version embeddings/index. Cold-start may use popularity, content, onboarding or contextual features. User/item history must obey privacy, retention and deletion policy.

## Evaluation

Random interaction splits leak temporal/future behavior. Use temporal and user/item-aware splits matched to production. Offline ranking metrics include precision/recall@k, MAP, NDCG, coverage, novelty/diversity, calibration and catalog coverage; denominator and relevance definition matter. Logged feedback is selected by existing policy, creating exposure/position bias. IPS/doubly robust estimators require logged propensities and assumptions. Online A/B tests need guardrails (latency, complaints, safety, revenue) and interference awareness. Do not optimize clicks alone if it harms long-term value or fairness.

## Serving and monitoring

Feature freshness, candidate recall, ranker latency, cache invalidation, model/index version and fallback path must be explicit. Monitor popularity concentration, catalog coverage, cold-start slice, feedback loops, exposure fairness and abuse. Provide deterministic fallback/recommendation explanations appropriate to product and avoid revealing sensitive inference.

## References

- [Google recommendation systems](https://developers.google.com/machine-learning/recommendation)
- [Implicit library](https://benfred.github.io/implicit/)
- [RecBole](https://recbole.io/)

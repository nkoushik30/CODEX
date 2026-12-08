# Forecasting and recommendation systems

Time series require chronological evaluation. Define horizon, forecast origin, input availability and aggregation period. A seasonal naive baseline repeats the last matching seasonal observation. Rolling features must use only past or otherwise available data. Use expanding or sliding backtests, with a gap where labels, feature freshness or deployment require it. ARIMA models differencing and dependence; exponential smoothing models level, trend and seasonality. ML regressors can use lag and calendar features, while deeper models may benefit from many related series. Model uncertainty and the costs of interval undercoverage.

Recommendation differs from rating prediction when top-k retrieval matters. Collaborative filtering uses interaction structure. Content features can help new items. A two-stage system retrieves candidates and reranks according to constraints, relevance and diversity. Implicit feedback includes exposure bias. Unobserved interactions can mean absence of exposure, not rejection. Evaluate with temporal user histories, realistic candidate sets, top-k measures and cold-start slices. Compare popularity baseline and monitor feedback loops or overconcentration.

## Interview and revision

Describe an accidental future feature in demand forecasting and explain why a random split can hide it.

## Practice

Complete the [guided and independent exercises](PRACTICE.md), then compare with the [worked solution](SOLUTIONS.md).

## References

Supporting source locations accessed on 2026-12-08. Reference versions support the cited mechanism areas and do not constitute a verified compatibility matrix for later integration exercises.

- [scikit-learn group and time validation](https://raw.githubusercontent.com/scikit-learn/scikit-learn/1.7.2/doc/modules/cross_validation.rst)
- [scikit-learn 1.7.2 common pitfalls and data leakage](https://raw.githubusercontent.com/scikit-learn/scikit-learn/1.7.2/doc/common_pitfalls.rst)

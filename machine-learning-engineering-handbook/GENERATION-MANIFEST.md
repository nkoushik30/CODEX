# Generation Manifest

Updated on 2026-12-08. The [phase index](PHASE-STUDY-INDEX.md) links 20 phase chapters, 20 practice guides, and 20 worked-answer files. These are phase-level lessons. Dedicated coverage and original depth criteria remain incomplete as recorded in the [topic depth audit](TOPIC-DEPTH-AUDIT.md). Use the project validation section or repository validation below to see execution scope.

## Current dedicated topic queue

**Exact next dedicated chapter:** `06-data-preprocessing-feature-engineering/theory.md`.

Most recent dedicated package: [Linear algebra for Machine Learning](02-mathematics-for-machine-learning/linear-algebra/theory.md). Practice, scenario, interview, assessment and validation records accompany the topic.

Calculus now has a dedicated package with a verified finite-difference and quadratic optimization fixture, separate task and assessment answers, and explicit limits. The phase remains incomplete overall; consult the audit.

Probability now has a verified finite-PMF package with expectation, variance, entropy and Bayes examples. The package does not cover continuous distributions or estimation from a representative dataset.

Probability distributions now has scalar Binomial/Normal calculations and boundary tests. It does not establish fit to any empirical dataset.

Statistics now has explicit sample assumptions and tests for mean, variance and a normal-approximation interval. It does not validate grouped or temporal inference.

Optimization now compares plain gradient descent and momentum on a known quadratic. No neural training or generalization evidence is implied.

Information theory now has finite-distribution entropy, cross-entropy, KL and mutual-information functions with support checks. No high-dimensional estimator claim is made.

Python data structures/algorithms now has seeded reference tests for search, sort and graph traversal. Array-library performance is not inferred.

NumPy fundamentals now has shape, broadcasting and aliasing tests with small arrays. Large array/device performance remains unmeasured.

Pandas now has schema, grouped aggregate and validated-join fixtures. Large-data memory/performance and model training are not implied.

Polars now has a lazy user-total pipeline; two tests passed with Polars 2.2.0 temporarily installed. No throughput claim is made.

EDA now has provenance/quality summaries with pandas fixtures. It does not establish causal explanations or model readiness.

Visualization now has chart-selection, uncertainty and reproducibility lessons plus a tested Matplotlib helper. No inferential or interpretive validity is inferred from its synthetic fixture.

See the [phase index](PHASE-STUDY-INDEX.md), [topic depth audit](TOPIC-DEPTH-AUDIT.md) and [validation report](VALIDATION-REPORT.md).

## Opening package snapshot

### Generation manifest

Snapshot on 2026-12-08. Current phase is 1, Python programming for machine learning. The first writing batch developed [CPython execution and data boundaries](01-python-programming/python-fundamentals/README.md). Its chapters, code, fixture, executed notebook, exercises, separate solutions and assessments are linked from that topic. The [source notes](01-python-programming/python-fundamentals/references.md) record version matched upstream research. The [validation report](VALIDATION-REPORT.md) records executed work and gaps.

**Exact next file:** `01-python-programming/python-fundamentals/chapters/03-types-conversions-operators-and-control-flow.md`.

Later Python fundamentals, OOP, advanced and professional Python, plus phases 2–20, remain pending. [Content tracker](CONTENT-GENERATION-STATUS.md)

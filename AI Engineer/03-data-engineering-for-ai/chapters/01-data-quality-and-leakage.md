# Data quality, provenance and leakage control

**Priority:** P0 · **Prerequisites:** Python, basic statistics and file formats. **Goal:** build datasets that are valid for a defined task, lawfully usable, reproducible and representative of intended deployment.

## Data is part of the model system

A model learns from examples produced by a collection and labeling process. Source selection, measurement, missingness, annotation rules and transformations affect the patterns it can learn. A clean pipeline cannot make an invalid target meaningful. Document the question, population, prediction time and intended decision before choosing data.

For each source, record owner, collection date/method, license or consent basis, permitted use, retention/deletion rules, transformation history and known coverage gaps. A data card captures this information. A content hash identifies exact bytes but does not prove quality, origin, rights or privacy safety.

## Schema and quality checks

A schema describes expected fields, types, constraints and relationships. Validate required fields, nulls, type ranges, uniqueness, categories, timestamps, encoding, language, labels and row counts. Profile distributions and inspect examples: summary statistics can miss malformed records or subgroup failures. Distinguish an invalid record from an unusual but valid example. Record rejection reasons/counts without exposing sensitive values.

Quality dimensions include completeness, validity, consistency, uniqueness, timeliness and task fitness. Thresholds should reflect downstream risk. Dropping incomplete examples can bias a sample if missingness correlates with a group or outcome. Label disagreement may reveal ambiguous instructions or subjective categories rather than annotator error alone.

## Splits and leakage

Training data estimates parameters; validation supports model/hyperparameter selection; test data estimates final generalization after decisions are frozen. Leakage occurs when training or model selection uses information unavailable at prediction time, or when test results repeatedly influence choices.

Choose splits to match deployment:

- **Random:** only when examples are sufficiently independent and identically distributed.
- **Grouped:** keep a user, device, patient, session or document family in one partition if related examples could leak.
- **Temporal:** train on past observations and evaluate on later ones when predicting the future.
- **Geographic/site:** hold out locations when generalizing to unseen regions.

Deduplicate before splitting when copies could cross partitions. Fit scalers, vocabularies, feature selection and imputation on training data only; apply the fitted transform to other partitions. For time series, verify each feature existed at prediction time. Leakage can produce excellent offline scores and poor production behavior.

```mermaid
flowchart LR
  S[Licensed source snapshot] --> V[Schema and quality checks]
  V --> D[Deduplication and labeling review]
  D --> P[Split by deployment unit or time]
  P --> T[Fit transforms on train only]
  T --> M[Versioned data manifest]
  M --> E[Train, validation, final test]
```

Keep the source snapshot immutable. Version transformations, split assignments and counts. Do not tune on the final test partition.

## Versioning and lineage

A dataset version identifies source snapshot, transformation code/parameters, schema, split strategy and artifact hashes. Store artifacts in controlled storage; track access and deletion. Lineage links a model to data, preprocessing, code, dependencies, training configuration, evaluation and approval. A hash provides identity; provenance explains how something was produced. Neither is access control.

## Privacy and safe handling

Collect the minimum necessary data. Restrict access, encrypt in transit/at rest, define retention/deletion and redact identifiers where appropriate. De-identification lowers risk but cannot guarantee non-reidentification, especially when datasets can be joined. Do not put personal/private data in public notebooks, logs, issues or external model APIs without authorization and reviewed terms.

## Practical tasks

### Guided: validated dataset manifest

Use synthetic or licensed public data. Define a schema, reject malformed rows with reason counts, detect duplicates, split by a group/time key, and emit a manifest with source/license, transformation revision and partition sizes. Re-run and compare counts/hashes.

### Independent: investigate leakage

A model score is unexpectedly high. Inspect target timing, duplicated entities, feature timestamps, label generation and preprocessing. Write hypotheses, design a leakage-safe split and compare results. Do not use the test partition to tune the fix.

## Troubleshooting

- **Large train/test gap:** examine split distribution, leakage, duplicate entities, shift and metric variance.
- **Unexpected feature importance:** check whether a feature is derived from target or a post-outcome event.
- **Different row counts across runs:** compare source snapshot, filtering, timezone, deduplication order and schema version.
- **Uneven cohort results:** review representation, missingness, label process and sample size while protecting small-group privacy.
- **Deleted data still present:** trace copies, caches, exports and derived artifacts through the retention/deletion process.

## Assessment

1. Why is a hash insufficient as a data card?
2. When is grouped split preferable to random split?
3. How does fitting a scaler on all rows leak test information?
4. Why can deduplication after split be dangerous?
5. How can missingness create bias?
6. Why use a temporal split?
7. What should a manifest record?
8. Why does de-identification not guarantee anonymity?
9. How can label disagreement be useful?
10. Why should test data not guide repeated model selection?

## Key notes for revision

- Define target, population and prediction time before collecting data.
- Check rights and intended use before ingestion.
- Schema validity differs from task fitness.
- Inspect examples as well as aggregate profiles.
- Missingness/filtering may create selection bias.
- Split by deployment entity/time when examples are dependent.
- Keep related records out of different partitions.
- Fit learned preprocessing on training data only.
- Reserve the test set for final estimates.
- Version source, code, parameters, schema and split counts.
- Hashes do not establish rights or quality.
- Provenance is not access control.
- Minimize, encrypt, restrict and expire sensitive data.
- De-identification is not a guarantee against joining/reidentification.
- Document deletion through derived data and artifacts.

## References and research status

[Datasheets for Datasets](https://arxiv.org/abs/1803.09010), [scikit-learn cross-validation](https://scikit-learn.org/stable/modules/cross_validation.html), [NIST Privacy Framework](https://www.nist.gov/privacy-framework), [Hugging Face Datasets](https://huggingface.co/docs/datasets/). External sources could not be fetched in this pass due to HTTP tunnel 403; claims remain unverified against the live pages.

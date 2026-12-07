# Data quality, versioning and lineage

**Priority:** P0 · **Goal:** produce datasets fit for training and evaluation with known provenance and permitted use.

## Data lifecycle

Document source, collection method, consent/rights, license, retention, transformations and intended use. Validate schemas, missingness, type ranges, uniqueness, language/encoding, label consistency and sensitive fields. Deduplicate before splitting to reduce train/test contamination. Keep immutable source snapshots and version derived datasets with code and parameters.

Data quality is task-specific. A balanced benchmark may not match production prevalence. Label ambiguity and annotator disagreement should be measured rather than hidden. Preserve a data card containing coverage, known gaps, sensitive attributes, collection date, exclusions and allowed uses.

## Splitting and leakage

Choose random, grouped, temporal or geographic splits based on deployment conditions. Keep all related records (users, documents, sessions, near-duplicates) in one partition when they could leak information. Fit preprocessing only on training data; apply learned transforms to validation/test. Use validation for selection and reserve a test set for final estimates.

## Practical workflow

1. Define a schema and validate a small public/synthetic dataset.
2. Detect duplicates and near-duplicates; inspect representative samples.
3. Create a split reflecting real use and assert no group overlap.
4. Write a manifest with source/license, dataset hash, transformation version and split counts.
5. Re-run from scratch and compare output hashes/counts.

## Privacy and security

Minimize collected data, remove direct identifiers where appropriate, restrict access and define deletion/retention. De-identification is not a guarantee against re-identification. Do not upload sensitive data to third-party APIs without authorization and a reviewed contract.

## References

Hugging Face Datasets: <https://huggingface.co/docs/datasets/> · NIST Privacy Framework: <https://www.nist.gov/privacy-framework> · Datasheets for Datasets: <https://arxiv.org/abs/1803.09010>

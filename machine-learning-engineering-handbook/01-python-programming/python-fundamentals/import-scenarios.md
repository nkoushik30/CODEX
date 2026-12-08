# Streaming feature import scenarios

Try each before opening the [reference decisions](solutions/import-scenarios.md).

1. **Temporarily valid profile.** An import with two approved rows and a broken final JSON line replaces the batch used for training. Design a rollback-safe publication and acceptance check.
2. **Unexpected feature values.** A producer starts emitting booleans and duplicate value keys. Profiles look plausible. Locate the first lossy step and define a strict boundary.
3. **Notebook success, job failure.** A notebook imports the package while a scheduler runs its internal script by filename. Diagnose relative import context and align the entry paths.
4. **Silent empty daily sample.** A cron job treats decoding failure and no records as the same successful result. Plan distinct signals and demonstrate preserved state.
5. **Successful rename followed by crash.** A downstream owner claims local atomic publication proves power-loss recovery. Define which properties require new evidence.

## Fixture and acceptance details

### ML-IMPORT-01 · Model implementation

A library delivery company trains a small route delay classifier from fixed numeric features, but a broken final row replaces the previous training artifact. Its local pipeline reads JSON Lines, computes input features and then invokes a trainer. For this exercise, use a synthetic source with two valid rows and a truncated third row, and an already published file. The initial trainer reads partial input and reports a successful run. Implement the Python ingestion boundary and make the trainer conditional on successful validation. Deliver a repaired import path and a deterministic consumer stub. Verify successful row count on corrected data, no new trainer admission and stable output bytes on invalid data. Profile only counts and ingestion correctness. Use Python 3.12 and a temporary directory, keep raw payloads out of diagnostics, and delete test artifacts.

### ML-IMPORT-02 · Model optimization

An equipment monitor uses a simple anomaly predictor that expects one real sensor feature. A producer now emits `true` and duplicated feature keys. A loose decoder sends both to the model; a numeric profile shows a plausible 1.0 while triage reports unstable alerts. Measure approved and rejected feature rows, and prevent accidental acceptance without materializing the whole file. Use 100 valid synthetic rows and a copy with either an invalid boolean or duplicated key near the end. Deliver schema and parser checks, test counts and a short account of time and retained memory. Verify exact failure classification and preserved published artifact for each edit. Avoid claims about predictive quality from the small fixture. Use synthetic sensor IDs and clean up the temporary namespace.

### ML-IMPORT-03 · Production troubleshooting

An energy retailer validates its consumption data in a notebook, but the scheduled inference job fails before feature reads with a relative import error. It uses the package's internal file as a command and its jobs run from a different current directory. Use one synthetic valid row and trace working directory, interpreter, import mode and exit status. Restore a stable package entry point and document a working environment strategy. Deliver a reproduction, the corrected job invocation and proof of one successful published record. Verify normal import is silent. Keep diagnostics free of private notebook locations or credentials and discard scratch files after the replay.

### ML-IMPORT-04 · Data quality and reliability

A nonprofit's scheduling model uses a daily feature snapshot. An empty source is an approved way to signal no daily input, while invalid UTF-8 should retain the last file and stop updates. The existing job emits a successful zero count in both situations, hiding missing data. Set up approved empty, approved one-row and invalid-byte fixtures, seed a known output, and write an exit/status mapper that distinguishes zero accepted rows, validation failure and unreadable data. Measure row count, exit status and output byte equality. The scheduler should accept a true empty result and refuse a decode failure. Verify no content leaks to stderr and no staging file remains. Clean the scratch directory.

### ML-IMPORT-05 · End-to-end engineering

A fulfillment company publishes a training dataset for a batch estimator. The deterministic importer replaces the current name, but the company also wants recoverable lineage during host failure and concurrent preparation of new models. Supplier data, trainer outcomes and the latest artifact must be traceable by immutable versions. Use two distinct synthetic data revisions and make a single trainer read one stable revision. Deliver a local publication demonstration and a durable design with manifest update, restore verification, ownership and telemetry. Evaluate selected-version ID, stable checksum, committed records and whether restore objectives are verified or unresolved. Rehearse a failed update and a stale manifest in local tests. Keep storage credentials and actual sample records out of the exercise and remove temporary artifacts.

# Five numeric feature scenarios

Each is a fictional local exercise. Use synthetic records, assertions and an explanation before reading the [reference decisions](solutions/numeric-scenarios.md).

1. **Sensor feed type regression.** A numeric feature previously came as integers and now one producer sends `true`. Quantify the impact of accepting it as 1. Design explicit type validation, a compatible deployment sequence and a batch fixture that includes valid zero.
2. **Shared defaults skew metrics.** The training path does `x or median`; the serving path preserves zero. Write a postmortem and an isolated test using zero, positive value and missing. Show how validation and serving could reuse a bounded input contract.
3. **Signed time windows.** An event crosses midnight relative to a prediction cutoff. The histogram code uses truncation while the offline join uses floor buckets. Specify boundary behavior for -1 ms, 0 ms and exactly -1 s and design a repeatable check.
4. **Audit export fails.** Python reads a value of NaN from a permissive JSON pipeline and a strict downstream encoder aborts. Design finiteness checks, stable error categories and a regression fixture. Separate normalization from deciding whether a rejected row blocks publication.
5. **Miscount under replay.** A job receives heartbeats and measurements, and reuses an exhausted iterator to produce health counts. Design a one-pass summary that compares accepted, skipped and rejected populations against a stable source ledger. Decide what a retry means if upstream can re-deliver rows.

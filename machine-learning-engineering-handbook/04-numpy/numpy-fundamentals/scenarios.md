# NumPy scenarios

## NP-01 · Accidental feature-by-batch matrix
A transpose/broadcast mistake turns (N,F) into (N,N,F). Detect and prevent unintended shape expansion.

## NP-02 · Validation data mutates training array
A normalization view modifies the source dataset and leaks state. Trace aliasing.

## NP-03 · Float precision changes threshold
float32 and float64 place borderline scores on opposite sides of a decision threshold. Quantify impact.

## NP-04 · Peak memory doubles
A vectorized expression creates several full-size intermediates. Reduce peak allocation.

## NP-05 · Seeded output still differs
Parallel/device operations differ despite a Generator seed. Define reproducibility expectations.

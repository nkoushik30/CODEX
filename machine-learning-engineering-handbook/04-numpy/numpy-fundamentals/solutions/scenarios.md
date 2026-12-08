# NumPy scenario responses

## NP-01
Assert expected dimensions after every transform, use keepdims/explicit axes and test representative N≠F shapes. Inspect broadcast rules from trailing dimensions.

## NP-02
Use explicit copies at ownership boundaries, fit transforms on training data and apply to validation without mutating source; assert shares_memory and snapshots.

## NP-03
Measure absolute/relative error and fraction of predictions changing action; define numeric tolerance and compare against domain margin, not dtype slogan.

## NP-04
Profile peak memory; chunk rows, reuse safe output buffers or fuse operations while preserving semantics; validate same outputs under target memory limit.

## NP-05
Separate seed reproducibility from deterministic execution; record library, algorithm, device, parallel reduction and nondeterministic kernels. State exact vs statistical repeatability.

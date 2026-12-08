# Probabilistic Data Structures

Probabilistic structures trade exact answers for bounded memory and controlled error. State the query semantics, error direction, target rate, mergeability, deletion behavior, hash independence assumptions, cardinality/load, serialization version and acceptable business impact. A probabilistic result must not silently authorize destructive or security-sensitive actions.

## Bloom filters

A Bloom filter with m bits, n inserted items and k hash positions has approximate false-positive probability `(1 - exp(-kn/m))^k`; optimal k is approximately `(m/n) ln 2`. Standard Bloom filters have no false negatives for inserted items under correct operation, but false positives; deletion is unsupported without counting variant. They are useful as negative-membership prefilter before expensive lookup, never as proof an item exists.

## Cardinality and frequency sketches

HyperLogLog estimates distinct count using hashed leading-zero patterns and registers; memory is compact with relative standard error approximately `1.04/sqrt(m)` registers, subject to implementation/range corrections. Count-Min Sketch estimates frequencies with overestimation (never underestimates under standard nonnegative updates); width/depth tune error probability and bound. Heavy-hitter algorithms track frequent elements. Cuckoo filters support approximate membership and deletion until load/cuckoo insertion limits. Count-Min merge requires compatible dimensions/hash seeds. HLL merge requires compatible precision/hash scheme.

## Engineering use

Bloom filters can reduce negative database/cache lookups; false positives cause extra work, so measure filter freshness and rebuild/update semantics. HLL supports approximate uniques for telemetry; don't use it where exact billing is required. Count-Min supports approximate frequency/rate shaping but collisions can penalize unrelated keys. Persist version, salt/hash setup and counters safely. Test expected error over many seeds, adversarial hashes, saturation, merges and boundary loads. Budget memory and monitor observed error against exact samples.

## References

- [Bloom filter paper](https://doi.org/10.1145/362686.362692)
- [HyperLogLog paper](https://algo.inria.fr/flajolet/Publications/FlFuGaMe07.pdf)
- [Count-Min Sketch](https://dimacs.rutgers.edu/~graham/pubs/papers/cm-full.pdf)

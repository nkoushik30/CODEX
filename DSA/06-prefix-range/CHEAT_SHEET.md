# Prefix and Range — compact reference

| Structure | Relation | Cost/contract |
|---|---|---|
| Prefix sum | P[r]−P[l], P0=0 | O(n) build/O(1) query, long words |
| Suffix/running | S[i]=a[i]+S[i+1], running[i]=P[i+1] | O(n) output |
| Prefix XOR | X[r]^X[l], X0=0 | O(n)/O(1), int bit patterns |
| Prefix frequency | Count[r][c]−Count[l][c] | O(26n)/O(1), lowercase only |
| Equilibrium | left=total−left−current | O(n), test before advancing left |
| Checked products | Q0=1; multiplyExact | Reject any unrepresentable required prefix |
| Exact product index | Zero difference?0:N[r]/N[l] | BigInteger costs depend on bit length |
|1D difference | +delta at l,−delta at r if internal | O(1) edit/O(n) materialize |
|2D difference | +TL,−TR,−BL,+BR | O(1) edit/O(rows*cols) materialize |
|2D sum | P[b][r]−P[t][r]−P[b][l]+P[t][l] | O(rows*cols)/O(1) checked words |
| Prefix lower_bound | First end with P[end]≥P[start]+target | O(n log n), nonnegative input |
| Exact-range count | Prior freq[current−target], seed0:1 | Expected O(n), signed allowed |
| Sparse sweep | Measure previous gap, apply grouped delta | O(n log n+s), half-open endpoints |

Empty sum/XOR0; empty product1. Ranges are half-open; inclusive judge endpoints require conversion. Product prefix zeros require separate counts/nonzero products. Growing BigInteger prefixes can store quadratic total bits; exact union length on long endpoints needs only about65 bits.

Difference edits precheck every boundary before assignment. Internal differences and final long outputs have separate checked limits. Grid materialization uses bounded BigInteger intermediates for cancellation; overflow is never silently wrapped. Sweep touching endpoints use net grouped events; unit overlap is not weighted passenger occupancy.

[Lessons](README.md) · [Exercises](EXERCISES.md) · [Answers](SOLUTIONS.md)

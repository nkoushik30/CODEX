# Prefix and Range — exercises

Attempt before [the separate answers](SOLUTIONS.md). Define boundaries, numeric model, static/dynamic contract, invariant, normal/edge traces and actual arithmetic complexity.

1. Build prefix/suffix/running sums and XOR, checking every short half-open query against a direct scan. Include empty/extreme/signed arrays and inclusive-judge translation.
2. Build lowercase prefix frequencies and return all equilibrium indices. Explain zero borders, alphabet validation and first-pivot adapter policy.
3. Implement checked long prefix products and zero-aware exact BigInteger range products. Include empty product1, signs, zeros and early-overflow/later-zero cases; account for bit storage/division cost.
4. Implement offline1D differences and batch range additions. Show an overflow in the second boundary rejects without changing the first.
5. Implement2D signed corners and materialization. Compare direct cells, empty/edge rectangles and full-MAX/MIN grids requiring safe cancellation; state checked internal representation limits.
6. Derive the four-term static2D sum query and test shared prefix2D/rectangleSum against direct cells; translate inclusive endpoints and reject ragged input.
7. Find shortest nonnegative threshold length by prefix lower_bound, compare with brute ranges and explain why signed input violates sortedness. Include duplicate zero prefixes and wanted-threshold overflow.
8. Count signed exact-target nonempty ranges with prior prefix frequencies, initial0→1 and checked target subtraction. Contrast earliest-index/longest variants.
9. Sweep half-open intervals for union length, peak overlap and positive event slabs. Test touching/duplicate/empty intervals and the full long-domain span; compare small ranges with unit-cell coverage.

Complete sources/tests are linked from [the lesson route](README.md). Metadata/access limitations accompany practice candidates; learner progress is not prechecked.

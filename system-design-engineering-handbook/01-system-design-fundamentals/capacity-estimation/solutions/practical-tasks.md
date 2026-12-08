# System Design capacity estimation worked practice

Compare with the [tasks](../practical-tasks.md).

1. Use distinct users with one qualifying operation over one day and over the referenced month or rolling interval. Under consistent scope the observed ratio for that day is 30%.
2. 96,000 sessions/day and 96,000 × 360/86,400 = 400 average concurrent sessions within the model.
3. 768,000 requests/day and 768,000/86,400 ≈ 8.89/s.
4. Peak ≈ 53.33/s. At 75% reads, peak reads 40/s and writes 13.33/s.
5. 2,592,000 records and 5.184 decimal GB logical, under steady append-only retention.
6. 5.184 × 1.2 × 3 = 18.6624 decimal GB before free space, extra logs and backups.
7. 36,000 B/s or 0.288 Mbit/s inbound. 225,000 B/s or 1.8 Mbit/s outbound before additional traffic.
8. 2 × 13 × 1,500 = 39,000 B/s outbound excluding acknowledgement and protocol overhead.
9. 24 decimal MB working set. At the specified ceiling provision 32 MB of modeled cache capacity before other unmodeled allocations.
10. Warm origin receives 14 reads + 20 writes = 34/s. Cold origin receives 90/s.
11. Per-operation memory totals 12 MiB and sum is 112 MiB. At 70% occupancy the upper envelope is 160 MiB before separate provider, shared memory and allocation checks.
12. Multiply by 1.25 squared to get 53.125/s before uncertainty or surge margin.
13. Each surviving instance has 12 modeled requests/s. Round 53.125/12 up to 5, then add 2 to get 7 under this failure model.
14. Steady mean = 53.125 × 0.12 = 6.375 in-use connections, with tail and pool waiting unmeasured.
15. (7 + 2) × 4 + 8 = 44 slots. Confirm client counts, database reservations and available resources.
16. Use representative traces for peak and hit curves, storage size at multiple retention ages and an agreed survival test. Calculate every case using common units and report the limiting condition.

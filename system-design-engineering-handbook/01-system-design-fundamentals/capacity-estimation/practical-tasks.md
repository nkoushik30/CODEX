# System Design capacity estimation practice

Use the local exercise and scratch variants. Record observed behavior or calculations before checking the [worked solutions](solutions/practical-tasks.md).

1. Define DAU and MAU for a booking feature and compute the sample active share for 36,000 and 120,000.
2. Compute daily sessions and mean concurrent sessions if DAU rises to 48,000 with two six-minute sessions each.
3. At 8 calls per session, find daily requests and average RPS for those 96,000 sessions.
4. Use 6× peak with a 3:1 read/write ratio for those calls. Compute both peak rates.
5. Size ledger storage for 1.5 writes/s, 2,000 B per write and 20 days.
6. Add a 20% index multiplier, two replicas and one original for that ledger.
7. Estimate directional traffic with 90 requests/s, 400 B inbound and 2,500 B outbound.
8. Estimate two replica streams at 13 writes/s and 1,500 B per write.
9. Plan 30,000 hot keys with a total 800 B each at a 75% occupancy ceiling.
10. Compare warm and cold origin traffic for 70 read and 20 write requests/s with an 80% warm read hit rate.
11. Estimate per-process memory with 100 MiB baseline, 24 in-flight operations and 512 KiB per operation.
12. From 34 origin requests/s, forecast two years at 25% compound growth.
13. Size for the prior demand at 20 maximum requests/s per instance and 60% occupancy, with two unavailable instances.
14. Estimate active database connections if 53.125/s holds a connection 120 ms on average.
15. Plan max configured connections with seven workers, two rolling surge workers, pool four, and eight reserved for other clients.
16. Create a low/base/high plan for cache hit, peak multiplier and write retention. State what successful evidence replaces each assumption.

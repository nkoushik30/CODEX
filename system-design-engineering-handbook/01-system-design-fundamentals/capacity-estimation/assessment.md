# System Design capacity estimation assessment

Complete each group and keep evidence from your work. Compare with the [answer key](solutions/assessment.md) after finishing.

## Concepts

1. Define a qualifying daily active user.
2. Why are MAU and DAU not additive?
3. Distinguish session concurrency and API throughput.
4. Which assumptions enable mean concurrency from arrival rate and duration?
5. Why plan separate peak bins?
6. What should read/write mix include?
7. Why track write rate rather than total RPS for append storage?
8. How represent blocked or delayed retention cleanup?
9. Why keep ingress and egress rates separate?
10. What overhead can a cache entry carry?
11. Why can cold-cache load exceed normal origin demand?
12. What is target utilization?
13. What is availability spare capacity?
14. How can growing users and growing requests diverge?
15. Why compare configured connections and active concurrency?

## Calculations

16. Find average RPS for 240,000 requests over 20,000 seconds.
17. At 60 peak requests/s with 5 reads per write and 80% hit rate, find peak origin RPS.
18. At 3 appends/s, 500 B each and 10 days, find logical data bytes.
19. At 72 requests/s and 1,500 B responses, give peak egress as B/s and decimal Mbit/s.
20. For 33 origin RPS at 12/unit, plan for 75% occupancy and one unavailable worker.

## Architecture analysis

21. An origin request triggers a per-line database read for orders with ten items on average. How account for this?
22. Two zones have equal node counts but a datastore writer in one zone. What remains unproven after a zone-loss compute estimate?
23. A cache holds 20 GB of useful data with resident memory at 29 GB. Which input should inform memory limits?
24. A batch backfill streams to a replica while an online workload continues. What resource moments should you model?
25. A connection pool uses shared infrastructure. Which deployment states belong in the calculation?

## Debugging

26. A model claims 864,000 per day equals 600 RPS. Identify the likely conversion error.
27. A disk estimate includes all three replicas but omits primary. Correct the storage factor.
28. Analysts multiply by 0.75 hit rate to calculate remaining misses. Fix it.
29. The design predicts 2.3 active DB connections and the platform reports 20 open. Reconcile the metrics.
30. A forecast multiplies RPS by 1.2 only for two years of sustained 20% year-over-year growth. Correct it.

## Scenario design

31. Design a first-pass estimate for an API with unknown user behavior.
32. Design headroom for a volatile cache hit rate and single host loss.
33. Build a retention model for variable seasonal writes.
34. Recommend a verification plan for physical compute capacity.
35. Plan an expanding region with an expiring database connection allocation.

## Completion test and self-assessment

- Complete a unit-consistent traffic estimate, retained storage estimate and ingress/egress budget.
- Produce baseline and high cases with cache, process memory, input growth, compute and peak database allocation.
- Reproduce the lab, account for a specified failure, and describe what a representative deployment test still needs to measure.

Use this scale. Level 0 is unfamiliar. Level 1 identifies the terms. Level 2 explains the concepts with examples. Level 3 implements or designs with guidance. Level 4 independently implements or designs, tests and diagnoses failures.

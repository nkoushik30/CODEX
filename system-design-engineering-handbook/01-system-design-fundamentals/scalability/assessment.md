# Scalability assessment

Work through it before opening the [reference answers](solutions/assessment.md). Show calculation units and say which outputs describe models rather than measured services.

## Concepts

1. Distinguish scalability from elasticity.
2. Define scale-up and scale-out.
3. Why can stateless services still have caches?
4. What happens to session availability with sticky in-memory state?
5. How can shared storage become the only bottleneck after adding app workers?
6. What is offered load versus admitted and completed load?
7. Explain read replica freshness limits.
8. Explain how cache failover can shift demand to the origin.
9. Why does ordered work constrain message consumers?
10. Define hot partition and hot key.
11. Why track startup versus desired replicas separately?
12. What limits Amdahl's speedup?
13. Why are ninety-percentile measurements not interchangeable with mean delay?
14. How does a connection-pool cap protect a dependency?
15. Why must a scaling experiment have a correctness assertion?

## Calculations

16. Six 55/s replicas and a database 240 ops/s with 2 ops/request. Compute path bound.
17. For partitions `[60,60,60]` and shares `[.75,.125,.125]`, compute ideal bound.
18. For serial fraction .2 and 8 workers compute runtime fraction, speedup and efficiency.
19. At 90/s arrival and 30/s ready rate with 2 s startup and 60 item queue, compute shed and waiting after two seconds under model starting empty.
20. Explain backlog drain once rate reaches 90/s when arrival is still 90/s.

## Architecture reasoning

21. Design path for stateless front ends with durable reservation.
22. Place read replicas with a strict post-mutation status guarantee.
23. Which topology changes can distribute distinct cache keys but not hot key traffic?
24. Choose a scale signal, protection and maximum for a queue worker fleet.
25. How measure performance of a backend that's limited by CPU only after warming?

## Debugging

26. App pods increased, but DB latency and errors increased.
27. Consumer group idle processes but oldest work age still rises.
28. Autoscaler detects demand after queue overflow.
29. Benchmarks were generated with a fixed-worker formula rather than measurements.
30. A new shard increased failures during rebalancing despite more storage.

## Scenarios

31. Design response for predicted scheduled tripling of peak demand.
32. Specify credible experiments for app and DB scaling alternatives.
33. Plan a safe queue cap policy with retries.
34. Decide whether to partition a hot entity with strong ordering needs.
35. Describe how to preserve a previously used durable key after scaling and failover.

## Practical evidence

Modify an isolated capacity fixture to move the bottleneck twice, once by increasing a stage budget and once through skew. Change startup or queue capacity and assert work conservation. Explain why these checks cannot prove a production throughput or guarantee an SLO.

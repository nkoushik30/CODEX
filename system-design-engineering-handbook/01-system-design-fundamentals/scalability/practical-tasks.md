# Scalability exercises and experiments

Use Python 3.12 for the lab or a calculator for independent estimates. Keep resource assumptions and measurement boundaries visible. Run `python scale_lab.py` and `python -m unittest discover -s tests -v` in `lab` before changing a scratch copy. Compare with the [worked answers](solutions/practical-tasks.md) afterward.

## Scale-up and scale-out

**SD-SCALE-01 · Guided.** Calculate path capacity for two and six 55/s replicas with a DB serving 240 ops/s and two calls per request. Compare improvement to the app-only estimate. Verify with `path_limit` and annotate the service stage count.

**SD-SCALE-02 · Independent.** Four replicas can each do 90 requests/s. Shared auth is capped at 240 checks/s with one check per request. Compare doubling replica count versus increasing auth to 400/s. Propose a test of saturating auth without overwhelming unrelated users.

## Stateless and stateful boundaries

**SD-SCALE-03 · Guided.** Draw a path from caller to two app replicas to a shared reservation authority. Simulate disconnect after commit and retry routed to the other instance. Name which state must survive app process restart.

**SD-SCALE-04 · Independent.** A shopping service stores carts in sticky node memory and performs inventory changes locally. Design scale-out with a choice of stale-read tolerance for browsing and single authority for purchase. Verify no cross-user disclosure and no double deduction on retry.

## Elasticity and queue limits

**SD-SCALE-05 · Guided.** Trace the startup-delay demo at t=1 through 5. Explain why t=2 rejects 80 and t=3 does not reduce backlog. Reduce startup to one second and compare. Confirm conservation using attempts, finishes, rejects and waiting counts.

**SD-SCALE-06 · Independent.** An app has one 30/s replica, max 3, 2 s startup and queue limit 60. Arrivals `[30,90,90,90,30,30]`. Compute ready count, work completed, backlog and shed for every tick by hand. Verify with the lab. Explain what the model does if the high load lasts only one tick.

## Database and storage

**SD-SCALE-07 · Guided.** Budget 12 connections each for six app pools and 20 reserved for maintenance. What nominal cap is needed and how much headroom remains if max connections is 100? Compare multiplying pods without reducing pool caps.

**SD-SCALE-08 · Independent.** A service issues 200 writes/s and 900 reads/s, requiring current state for 20% of reads. Primary supports a conservative budget of 450 mixed ops/s. Two replica streams directly serve 350 read ops/s each. Determine modeled loads and explain what lag and shared resources could invalidate the feasibility result.

## Queues, caches and partition skew

**SD-SCALE-09 · Guided.** Evaluate three 60/s partitions at shares `[1/3,1/3,1/3]` and `[3/4,1/8,1/8]`. Trace which consumer becomes saturated and describe the metric an alert must include.

**SD-SCALE-10 · Independent.** A four-consumer Kafka group has three partitions. One partition dominates a key stream. Describe which action helps: adding consumers, repartitioning distinct keys, or splitting one key's work. Design an order and retry test for a proposed change. Include a cache hot-key fallback path.

## Amdahl and diminishing returns

**SD-SCALE-11 · Guided.** Calculate fixed-job speedup at 1, 2, 4, 8 and infinite workers for serial fraction 0.2. Check lab outputs. Compute efficiency at 8 and identify the serialized stage to reduce.

**SD-SCALE-12 · Independent.** A job is 30% serial and costs 100 worker-minutes for one worker over one run under a simplified linear billing model. Compute 4- and 12-worker speedup and relative cost for the same job. Choose a target when runtime must drop below 50% baseline and cost matters.

## Failure and verification evidence

**SD-SCALE-13 · Guided.** Change `queue_limit` to zero and compare rejected work. Define which API failures reject before mutation and which can be retried only with an original request key. No retry is actually run in the lab.

**SD-SCALE-14 · Independent.** Write a performance experiment comparing an app scale-out request to database indexing and admission tuning for a read-heavy service. Include fixed load and burst workloads, expected causality, cold versus warm run, scope, safety abort, throughput and user-visible success criteria.

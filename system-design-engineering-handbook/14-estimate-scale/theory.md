# System Design Step 2: Estimate Scale

Scale estimates convert requirements into orders of magnitude that guide storage, network, cache, partition, compute and cost choices. Estimates are hypotheses with ranges; state inputs, units, assumptions and growth horizon. Precision beyond input quality is misleading.

## Traffic and concurrency

Requests per second = requests/day ÷ 86,400, adjusted for peak-to-average ratio and workload seasonality. Separate read/write/API operation classes and background traffic. Concurrency ≈ throughput × average latency (Little’s Law) under steady-state assumptions. Estimate payload bytes, response amplification, retries and fanout. A single user request triggering downstream calls can multiply internal QPS. Add overload/headroom and failure scenarios rather than sizing only for average.

## Storage and bandwidth

Daily raw storage = writes/day × average record bytes; multiply by retention, replicas, indexes/metadata, compression ratio, growth and backup copies. Distinguish logical from physical capacity. Bandwidth = bytes/second; convert carefully between decimal GB/TB and binary GiB/TiB. Peak egress, replication and cross-region transfer may dominate cost. Estimate cache working set from access skew and freshness policy. For media, include object count and size distribution.

## Compute and partitions

Estimate CPU from operation rate × CPU time per operation; memory from concurrency × per-request working set plus heap/overhead; queue capacity from arrival/processing rates and delay budget. Partition/shard counts depend on throughput, hot-key distribution, storage per partition and recovery/rebalance cost. Add headroom for rolling deploy, AZ failure and batch jobs. Use benchmark data to replace assumptions and validate bottleneck.

## Communicating estimate

Show formula, units and resulting range; identify dominant uncertainty and sensitivity. Validate order of magnitude with known analogs or prototype. Distinguish raw/usable capacity, average/peak and logical/physical. Keep a sizing table that architecture decisions can reference and revise.

## References

- [Google SRE: handling overload](https://sre.google/sre-book/handling-overload/)
- [AWS Well-Architected Cost Optimization](https://docs.aws.amazon.com/wellarchitected/latest/cost-optimization-pillar/welcome.html)
- [Little's Law overview](https://queue.acm.org/detail.cfm?id=2209336)

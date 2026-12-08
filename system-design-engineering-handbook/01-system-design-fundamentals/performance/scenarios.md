# Five system performance design scenarios

The vignettes are fictional. Give a measurement plan, expected evidence and failure interpretation before reading the [reference decisions](solutions/scenarios.md).

1. **P99 falls during outage.** A service reports better success p99 at the same time many callers time out. Redesign latency and outcome dashboards and trace expiry across client and server. State the SLO denominator.
2. **Busy database without busy CPUs.** An API spikes in tail latency during a promotion while DB CPU remains low. Identify evidence distinguishing lock conflict, connection pool wait, network and disk operations. Propose a safe experiment checking a hot key.
3. **Large transfer with underestimated delay.** A team divides an object size in MB by link rate in Mbit/s without converting, and ignores setup. Recompute for 12 MB at 24 Mbit/s with 100 ms fixed + 250 ms compute before send. Explain payload versus wire speed.
4. **Per-instance percentiles merged incorrectly.** A dashboard averages p95 across autoscaled replicas, one receiving almost no traffic. Propose a distribution-aware change and verify it across warm and cold replica cohorts. Include sampling concerns and rare failures.
5. **Unstable backlog breaks capacity estimate.** A low-performing queue grows throughout a five-minute promotion. Someone computes `submitted rate × mean completed latency` and uses it as steady in-flight count. Define queue counters and duration boundaries that show what happened. Design a recovery experiment and reconcile overlapped arrivals.

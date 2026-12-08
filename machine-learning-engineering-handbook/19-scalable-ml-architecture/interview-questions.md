# Scalable ML Architecture interview questions and answers

1. **Question:** What is horizontal ML scaling?
   **Answer:** Distribute data, training or inference across multiple workers/instances.

2. **Question:** What is data parallelism?
   **Answer:** Workers process different data shards with synchronized parameter updates.

3. **Question:** What is model parallelism?
   **Answer:** Split model computation/parameters across devices.

4. **Question:** What is scaling efficiency?
   **Answer:** Speedup relative to resource increase.

5. **Question:** Why does communication matter?
   **Answer:** Gradient/activation synchronization can dominate distributed training.

6. **Question:** What is feature freshness SLO?
   **Answer:** Target maximum delay between event and available feature.

7. **Question:** What is hot partition?
   **Answer:** Partition with disproportionate data/load.

8. **Question:** How scale online store?
   **Answer:** Partition by key, replicate read, cache and monitor hot keys/consistency.

9. **Question:** What is admission control?
   **Answer:** Bound accepted workload to protect latency/capacity.

10. **Question:** What is continuous batching?
   **Answer:** Dynamically combine active sequences to improve inference utilization.

11. **Question:** Why KV cache memory?
   **Answer:** Attention key/value state grows with sequence length and concurrency.

12. **Question:** What is noisy neighbor?
   **Answer:** One tenant consumes shared resources and harms others.

13. **Question:** How handle global deployment?
   **Answer:** Version compatible assets, stage regions, capacity-check and rollback.

14. **Question:** What is data locality?
   **Answer:** Place compute/storage to reduce transfer/latency and control privacy.

15. **Question:** Why measure cost per useful prediction?
   **Answer:** Raw throughput may include invalid/low-quality predictions.

16. **Question:** What is autoscaling lag?
   **Answer:** Delay until new model-serving capacity is usable.

17. **Question:** What is checkpointing?
   **Answer:** Persist training state to resume after failure/interruption.

18. **Question:** What is regional quota?
   **Answer:** Service limit specific to account/region.

19. **Question:** How test scale?
   **Answer:** Representative workload, headroom, failure and quality monitoring.

20. **Question:** What is backpressure?
   **Answer:** Control flow limiting upstream load.

21. **Question:** What is hot-key mitigation?
   **Answer:** Split workload or dedicate capacity where domain semantics allow.

22. **Question:** What is all-reduce?
   **Answer:** Collective operation aggregating values across distributed workers.

23. **Question:** What does scale test prove?
   **Answer:** Behavior in tested workload/environment, not arbitrary future load.

24. **Question:** Why separate tenant metrics?
   **Answer:** Detect resource imbalance and quality/performance isolation issues.

25. **Question:** What is cost-quality frontier?
   **Answer:** Trade-off among quality, latency, capacity and spend.

# Compute Architecture interview questions and answers

1. **Question:** What is an EC2 instance family?
   **Answer:** Resource profile optimized for compute, memory, storage, network or accelerator workload.

2. **Question:** What is vertical scaling?
   **Answer:** Increase resource size of one instance.

3. **Question:** What is horizontal scaling?
   **Answer:** Add instances/replicas to distribute work.

4. **Question:** What is autoscaling?
   **Answer:** Adjust capacity from measured demand/policy.

5. **Question:** What is scale-out warmup?
   **Answer:** Time before new capacity is ready to serve.

6. **Question:** What is N+1 capacity?
   **Answer:** Enough remaining capacity after one unit failure to meet defined need.

7. **Question:** What is ECS?
   **Answer:** AWS managed container orchestration platform.

8. **Question:** What is EKS?
   **Answer:** Managed Kubernetes service on AWS.

9. **Question:** What is Lambda concurrency?
   **Answer:** Number of simultaneous function executions.

10. **Question:** Why Lambda cold start?
   **Answer:** Initialization latency when execution environment is created or loaded.

11. **Question:** What is Spot Instance?
   **Answer:** Discounted spare EC2 capacity that can be interrupted.

12. **Question:** How handle Spot?
   **Answer:** Checkpoint, drain, requeue and keep fallback for critical work.

13. **Question:** What is GPU utilization?
   **Answer:** Share of accelerator active time; does not equal quality/throughput.

14. **Question:** What is instance quota?
   **Answer:** Account/region limit on resource usage.

15. **Question:** What is placement spread?
   **Answer:** Distribute instances across failure domains.

16. **Question:** What is scale-in protection?
   **Answer:** Prevent termination of selected capacity during critical operation.

17. **Question:** What is capacity provider?
   **Answer:** Mechanism coordinating container tasks with underlying compute capacity.

18. **Question:** Why separate node pools?
   **Answer:** Match workload constraints and isolate GPU/system/tenant resource needs.

19. **Question:** What is IMDSv2?
   **Answer:** Session-oriented EC2 instance metadata service access protocol.

20. **Question:** What is reserved capacity?
   **Answer:** Committed/discounted compute arrangement with usage constraints.

21. **Question:** Why measure cost per request?
   **Answer:** Relate spend to useful work and compare architecture alternatives.

22. **Question:** What is memory-bound workload?
   **Answer:** Workload limited by memory capacity/bandwidth rather than compute.

23. **Question:** How test capacity?
   **Answer:** Representative load with failure headroom and latency/throughput metrics.

24. **Question:** What is graceful drain?
   **Answer:** Stop new work and finish/relocate active work before termination.

25. **Question:** Does more CPU solve GPU queue?
   **Answer:** No; scale the bottleneck resource and scheduler path.

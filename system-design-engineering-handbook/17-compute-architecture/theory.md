# Compute Architecture

Compute placement maps workload shape to capacity, orchestration, failure domains and cost. Estimate normal/peak concurrency, CPU, memory, accelerator, network and storage use; include startup, model load and one failure domain lost. Utilization alone does not reveal user throughput or headroom.

## AWS compute choices

EC2 provides broad control and instance-family choice. ECS and EKS orchestrate containers with different platform responsibilities. Lambda fits event-driven bounded execution when duration/package/cold-start/accelerator constraints are acceptable. SageMaker endpoints/jobs manage ML-specific deployment/training flows. Choose by control needs, workload duration, accelerator support, team operations, quotas and total cost.

## Capacity and scaling

Define autoscaling signals that reflect actual bottlenecks: queue age/depth, active work, CPU/memory, accelerator utilization or requests per target. Include warmup/model loading, cooldown, minimum headroom and scale-in draining. Spread across AZs. GPU pools need explicit scheduler requests, isolation, memory monitoring and quota. Spot capacity needs interruption handling, checkpointing and requeue/fallback. Test N-1 capacity and regional availability.

## Operations and economics

Use workload identity, patched images, metadata protections, network segmentation and resource bounds. Compare on-demand/reserved/savings/spot by workload stability and commitment risk. Include idle/warm capacity, data transfer, storage and operations in cost per useful request. Validate with representative load and failure tests.

## References

- [Amazon EC2 instance types](https://aws.amazon.com/ec2/instance-types/)
- [ECS capacity providers](https://docs.aws.amazon.com/AmazonECS/latest/developerguide/cluster-capacity-providers.html)
- [EKS autoscaling](https://docs.aws.amazon.com/eks/latest/best-practices/cluster-autoscaling.html)
- [AWS Lambda concurrency](https://docs.aws.amazon.com/lambda/latest/dg/lambda-concurrency.html)

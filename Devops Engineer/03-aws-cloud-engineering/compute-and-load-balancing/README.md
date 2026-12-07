# Compute and load balancing

**Priority:** P0 · **Goal:** select and operate compute with explicit scaling and failure assumptions.

EC2 instances run AMI-based virtual machines. Instance family/size defines CPU, memory, storage and networking trade-offs. Launch templates make settings repeatable; Auto Scaling groups replace unhealthy instances and adjust capacity according to configured signals. User data is instance bootstrap input and should not carry secrets. Require IMDSv2 where appropriate and prevent workloads from exposing metadata-derived credentials.

Elastic Load Balancing provides Application, Network and Gateway Load Balancers for different protocol and traffic needs. Health checks influence target eligibility, not necessarily end-user correctness. Configure graceful draining, timeouts, TLS policy and target capacity alongside application shutdown behavior. Systems Manager can provide managed operations without inbound SSH when agent, IAM and network prerequisites are met.

On-Demand capacity is straightforward and flexible; Spot capacity trades interruption risk for lower variable pricing; Savings Plans/Reserved Instances involve commitment terms. Validate current offerings and cost models. Do not assume one purchase option fits every workload.

## References

EC2 User Guide: <https://docs.aws.amazon.com/AWSEC2/latest/UserGuide/> · ELB docs: <https://docs.aws.amazon.com/elasticloadbalancing/> · Systems Manager: <https://docs.aws.amazon.com/systems-manager/latest/userguide/>

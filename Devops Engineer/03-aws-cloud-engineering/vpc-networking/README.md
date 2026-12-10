# VPC networking

**Priority:** P0 · **Goal:** predict the path and policy for traffic between AWS resources.

A VPC spans a Region. Each subnet belongs to one Availability Zone. A route table chooses a target by longest-prefix match. An Internet Gateway is a VPC attachment; a route to it plus public addressing and permissive security controls form part of internet reachability. A NAT Gateway allows initiated outbound flows from private IPv4 subnets and is chargeable; it does not accept unsolicited inbound connections.

Security groups are stateful and attach to interfaces. Network ACLs are stateless subnet filters, so return traffic requires matching rules. VPC endpoints provide private paths to supported AWS services; endpoint type and service coverage matter. Peering is not transitive. Transit Gateway can connect many networks with explicit route domains. VPC Flow Logs provide network metadata, not packet payloads.

## Design checks

- Choose non-overlapping CIDRs considering VPN, peering, containers and future accounts.
- Spread subnets across AZs for workload resilience; each subnet has one AZ.
- Separate routing and ingress policy by role, then minimize open ports and destinations.
- Decide where DNS resolution, egress inspection and service endpoints belong.
- Test both forward and return paths.

## Reference

Amazon VPC User Guide: <https://docs.aws.amazon.com/vpc/latest/userguide/what-is-amazon-vpc.html> · VPC pricing: <https://aws.amazon.com/vpc/pricing/>

## Networking deep dive

[ALB/application/database tuples and request/reply policy](../../01-engineering-foundations/networking/chapters/07-cloud-container-network-paths.md) · [Port reference](../../01-engineering-foundations/networking/chapters/05-computer-network-ports.md).

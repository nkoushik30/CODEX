# Networking and Edge Delivery

Network architecture defines exposure, routing, latency and failure domains. Draw client-to-service-to-data paths including DNS, TLS termination, proxies, egress and trust boundaries. A subnet is not secure solely because it is labeled private; route tables, security groups, public addressing, identity and application policy all matter.

## VPC and connectivity

Use CIDR plans that allow growth and avoid overlap. Spread subnets across AZs. Restrict security groups to required sources/ports; review egress. Private workloads may need NAT or service VPC endpoints; compare availability, cost, routing and data path. Hybrid connectivity uses redundant VPN/Direct Connect with routing/DNS/failover tests. Flow logs and load balancer logs provide partial visibility, not packet-level truth.

## Edge and global traffic

ALB handles HTTP-aware routing; NLB handles lower-layer/high-throughput transport needs; API Gateway and CloudFront add API/edge capabilities. Protect origins so traffic cannot bypass WAF/auth/cache rules. Define cache keys/TTL/invalidation with tenant privacy. DNS health routing interacts with TTL, client caching and existing connections; failover is not instantaneous. Certificates need automated issuance/renewal and expiry alerting.

## Validation

Measure end-to-end latency and errors by network hop, validate payload/MTU and TLS, and test region/AZ/egress failure. Model capacity and fallback path under realistic traffic. Keep edge policy aligned with application authorization and privacy.

## References

- [AWS VPC User Guide](https://docs.aws.amazon.com/vpc/latest/userguide/what-is-amazon-vpc.html)
- [Amazon CloudFront](https://docs.aws.amazon.com/AmazonCloudFront/latest/DeveloperGuide/Introduction.html)
- [Route 53 routing policies](https://docs.aws.amazon.com/Route53/latest/DeveloperGuide/routing-policy.html)
- [AWS WAF](https://docs.aws.amazon.com/waf/latest/developerguide/what-is-aws-waf.html)

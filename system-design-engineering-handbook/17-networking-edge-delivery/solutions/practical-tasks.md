# Networking and Edge Delivery practical task solutions

1. **Solution:** Place only internet-facing endpoints publicly; keep app/data private with explicit routes/NAT/endpoints and AZ spread.
2. **Solution:** Select ALB/NLB/CloudFront/API Gateway based on protocol, TLS, routing, WAF and latency needs.
3. **Solution:** Define health signal, TTL, cache behavior, regional failover authority and stale-answer behavior.
4. **Solution:** Set origin access, cache key/TTL, invalidation, TLS/WAF and private origin policy.
5. **Solution:** Allow minimum source/destination ports, use service groups/references and review default egress.
6. **Solution:** Compare egress needs, AZ availability/cost, route tables and private service endpoints.
7. **Solution:** Apply TLS, WAF/rate limits, auth, request size limits and origin isolation.
8. **Solution:** Choose latency/geolocation/weighted policy and health criteria; model resolver caching/partial failure.
9. **Solution:** Evaluate VPN/Direct Connect, redundancy, routing, DNS, encryption and failover tests.
10. **Solution:** Use flow logs, load balancer logs, synthetic probes, tracing and latency/error by hop.
11. **Solution:** Automate issuance/renewal, hostname validation, key storage and expiry alarm.
12. **Solution:** Inject endpoint/region failure and confirm DNS/edge behavior, capacity and recovery.

# Networking and Edge Delivery interview questions and answers

1. **Question:** What is CIDR?
   **Answer:** Notation for IP network prefix/range.

2. **Question:** What is subnet?
   **Answer:** Partition of IP address range associated with routing/security.

3. **Question:** What is public subnet?
   **Answer:** Subnet with route to internet gateway; public IP and policy also determine exposure.

4. **Question:** What is private subnet?
   **Answer:** Subnet without direct inbound internet route, often with controlled egress.

5. **Question:** What is internet gateway?
   **Answer:** VPC component enabling internet routing for eligible resources.

6. **Question:** What is NAT gateway?
   **Answer:** Managed outbound address translation for private subnet.

7. **Question:** What is security group?
   **Answer:** Stateful resource-level virtual firewall.

8. **Question:** What is network ACL?
   **Answer:** Stateless subnet-level network filter.

9. **Question:** What is ALB?
   **Answer:** Layer 7 application load balancer.

10. **Question:** What is NLB?
   **Answer:** Layer 4 network load balancer.

11. **Question:** What is CloudFront?
   **Answer:** Content delivery network/edge distribution service.

12. **Question:** What is Route 53?
   **Answer:** AWS DNS and domain routing service.

13. **Question:** What is TTL?
   **Answer:** Time a DNS resolver may cache a record.

14. **Question:** Why DNS TTL not instant?
   **Answer:** Resolvers/clients and connections can retain prior routing.

15. **Question:** What is WAF?
   **Answer:** Web application firewall for HTTP request filtering.

16. **Question:** What is VPC endpoint?
   **Answer:** Private connection to supported AWS service.

17. **Question:** What is Direct Connect?
   **Answer:** Dedicated network connection from premises to AWS.

18. **Question:** What is VPN?
   **Answer:** Encrypted tunneled network connectivity.

19. **Question:** What is TLS termination?
   **Answer:** Decrypting TLS at a proxy/load balancer boundary.

20. **Question:** Why origin access control?
   **Answer:** Prevent bypassing edge policy/cache via direct origin URL.

21. **Question:** What are VPC flow logs?
   **Answer:** Metadata about IP traffic in network interfaces/VPC.

22. **Question:** What is network path MTU?
   **Answer:** Maximum packet size supported end-to-end.

23. **Question:** Why use AZ-local NAT?
   **Answer:** Reduce cross-AZ dependency/cost and isolate egress failure.

24. **Question:** What is health-based routing?
   **Answer:** Direct traffic based on monitored endpoint status.

25. **Question:** How test network failover?
   **Answer:** Fail path/region safely and measure client routing, convergence and capacity.

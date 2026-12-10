# Interview practice

1. Describe a failure you would diagnose using the evidence from this module. What would you check first and why?
2. Which observation would distinguish a local configuration fault from an upstream dependency issue?
3. How do you make the change safe to review, repeat and roll back?
4. What security or cost risks appear when this workflow is automated?
5. Explain the trade-off between the simplest repair and the repair that reduces recurrence.

Answer with a concrete sequence, expected evidence, limits of each observation, and a verification step.

## Ports and traffic-path questions

1. Explain a request/reply five-tuple and the role of an ephemeral client port.
2. Why are TCP53andUDP53separate policy decisions?
3. Why does HTTP/3commonly need UDP443?
4. Compare loopback/wildcard bind, Docker published port and Kubernetes targetPort.
5. Why does a stateless subnet ACL need return-port rules while a tracked security group treats responses differently?
6. What evidence distinguishes no listener, packet drop, TLS failure and upstream HTTP failure?
7. Why can TCP setup succeed while large transfers fail due to MTU?

[Detailed explanations](chapters/05-computer-network-ports.md) · [Worked lab answers](labs/lab-02/SOLUTION.md).

# Spring Cloud

Spring Cloud provides integrations for distributed application patterns, but does not remove network failure, versioning or operational complexity. Select components to solve a concrete problem and understand their failure modes before adding them.

## Discovery, configuration and routing

Service discovery maps logical names to changing instances; client-side or gateway routing still needs timeouts, health policy and load distribution. Central configuration needs versioning, encryption/secret management, refresh safety and a local startup story. Gateways can centralize routing/auth/rate controls but should not become an unbounded business-logic layer. Client load balancing must honor deadlines and avoid retry amplification.

## Resilience and observability

Circuit breakers, bulkheads, retries and rate limiting have different roles. Configure bounded concurrency/queues, retry only safe operations and coordinate timeouts with the end-to-end budget. Distributed tracing propagates trace context, but logs and baggage must not expose secrets. Health endpoints should distinguish liveness from readiness and avoid reporting healthy while required dependencies make all work fail.

## Security and operations

Authenticate service identities, authorize each operation and rotate secrets/certificates. Protect actuator/admin endpoints. Test config loss, registry outage, DNS changes, partial rollout and stale instances. Pin compatible Spring Boot/Spring Cloud release trains and validate dependency alignment. References: [Spring Cloud docs](https://docs.spring.io/spring-cloud/reference/), [Spring Cloud CircuitBreaker](https://docs.spring.io/spring-cloud-circuitbreaker/reference/), [Spring Boot Actuator](https://docs.spring.io/spring-boot/reference/actuator/index.html), [OpenTelemetry Java](https://opentelemetry.io/docs/languages/java/).

The lab illustrates endpoint selection from a supplied healthy set. It does not implement discovery, health checks, retries or a Spring Cloud client.

# Production Spring Boot

Spring Boot production readiness combines application behavior with configuration, observability, security, deployment and recovery. Auto-configuration accelerates setup but effective configuration must be understood and reviewed. This chapter covers externalized configuration, profiles, secrets, health/readiness, graceful shutdown, logging, metrics, timeouts, resource pools, packaging, migration and rollout.

## Configuration and startup

Bind configuration to typed properties with validation and safe defaults. Keep secrets external and rotate them through the deployment secret system. Profiles should select deployment configuration intentionally, not change business behavior invisibly. Fail startup when essential configuration is invalid, while optional dependencies may support a documented degraded mode. Review the condition report/effective config when auto-configuration behaves unexpectedly.

## Health and graceful operation

Separate liveness (process can continue) from readiness (instance should receive traffic). Avoid making liveness depend on a transient database outage if restart would amplify the incident. Readiness can include essential dependencies with timeouts. On shutdown, stop admission, drain requests, finish bounded work and close owned resources within a configured deadline. Configure connection pools, server threads, body limits and downstream client timeouts together against load and resource budgets.

## Observability, security and rollout

Use structured logs, correlation IDs, metrics and traces without secrets or high-cardinality labels. Restrict Actuator endpoints and expose only the required health/info/metrics surfaces behind appropriate network/security controls. Run database migrations with backward-compatible rollout sequencing. Build one immutable artifact, scan dependencies, and promote the same bytes. Test startup config, health semantics, shutdown and failure behavior in deployment-like integration environments.

The local files are deployment configuration examples and static checks only; no Spring Boot server was launched here. References: [Spring Boot production-ready features](https://docs.spring.io/spring-boot/reference/actuator/index.html), [externalized configuration](https://docs.spring.io/spring-boot/reference/features/external-config.html), [graceful shutdown](https://docs.spring.io/spring-boot/reference/web/graceful-shutdown.html).

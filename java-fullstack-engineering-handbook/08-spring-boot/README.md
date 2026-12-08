# Spring Boot REST architecture and production behavior

Boot configures components based on classpath, properties and conditional relationships. Use its dependency management rather than overriding every dependency. Externalize ports and deployment configuration and keep secrets in a managed source. Separate a controller that owns HTTP contracts from a service that owns policy and a repository that owns storage. Validate at entry and preserve domain invariants in the service. Map bad input, missing resource and state conflict to documented failures with structured bodies. Use Bean Validation on DTOs, stable error codes and a single place for response mapping.

Measure readiness and liveness separately. Restart for genuine process failure rather than a temporary disconnected dependency unless recovery requires it. A readiness check should reflect ability to serve the traffic sent to the instance and remain cheap. Expose only authorized operational endpoints. Set timeouts and pool limits based on deployment constraints, and support graceful draining. Use versioned migrations, regression tests and compatibility windows for released API contracts. Log correlation IDs and bounded failure categories without serializing secret-bearing request data.

## Interview and revision

Explain where validation, error translation and transactional policy should sit, and how you would prove all three from an HTTP test.

## Practice

Complete the [guided and independent exercises](PRACTICE.md), then compare with the [worked solution](SOLUTIONS.md).

## References

Supporting source locations accessed on 2026-12-08. Reference versions support the cited mechanism areas and do not constitute a verified compatibility matrix for later integration exercises.

- [Spring 6.2.15 IoC introduction](https://raw.githubusercontent.com/spring-projects/spring-framework/v6.2.15/framework-docs/modules/ROOT/pages/core/beans/introduction.adoc)
- [Spring Boot Maven release metadata](https://repo.maven.apache.org/maven2/org/springframework/boot/spring-boot-starter-parent/maven-metadata.xml)
- [HTTP Semantics specification source](https://raw.githubusercontent.com/httpwg/http-core/main/rfc9110.xml)

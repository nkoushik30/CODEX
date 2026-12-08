# Service boundaries, resilience and migration

A modular monolith isolates domain responsibilities inside one deployment, while microservices move some boundaries across deployment, network and data ownership. That adds independent release and scaling opportunities plus operational costs. Start with domain language and bounded contexts. An order context can reference a customer through stable identity without sharing the customer context's entire data model. Coordinate via explicit APIs or domain events. For migration, a strangler boundary routes chosen capabilities to a new owner while sharing a transition contract. Keep the old writer fenced during a cutover and distinguish rollback of code from rollback of authoritative data.

Circuit breakers avoid repeated calls to a dependency during a failure pattern. Bulkheads reserve capacity separately so a slow downstream cannot occupy all workers. Retries consume extra attempts and can worsen an overload. Use timeouts, jitter and an overall deadline, preferably with one retrying layer. Version the service configuration, observe actual client behavior and keep flags reviewable. Spring Cloud provides components including configuration and routing, but adding them cannot solve a bad ownership or data contract. Use compatibility matrices for exact dependencies and start with simpler built-in tooling where it fits.

## Interview and revision

Justify a bounded context and a fence during cutover. State which measurements would make a modular monolith preferable.

## Practice

Complete the [guided and independent exercises](PRACTICE.md), then compare with the [worked solution](SOLUTIONS.md).

## References

Supporting source locations accessed on 2026-12-08. Reference versions support the cited mechanism areas and do not constitute a verified compatibility matrix for later integration exercises.

- [MADR decision record template](https://raw.githubusercontent.com/adr/madr/develop/template/adr-template.md)
- [Spring 6.2.15 IoC introduction](https://raw.githubusercontent.com/spring-projects/spring-framework/v6.2.15/framework-docs/modules/ROOT/pages/core/beans/introduction.adoc)
- [RabbitMQ acknowledgments and confirms](https://raw.githubusercontent.com/rabbitmq/rabbitmq-website/main/docs/confirms.md)

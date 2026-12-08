# Design patterns and their operational costs

Creational patterns organize construction. A factory can choose a provider based on configuration, and a builder can validate a large immutable request after assembling parameters. A singleton can hide global state and make parallel tests interfere. Use composition-root lifetime management when possible. Structural patterns compose interfaces. An adapter maps a vendor client into your domain port, a decorator adds behavior around a compatible contract, and a facade exposes a narrow entry point around several internals. A proxy may defer or mediate access, changing latency and failure modes.

Behavioral patterns coordinate decisions. Strategy replaces interchangeable policies, Observer connects subscribers to changes, Command models an operation with execution data, and State changes allowed transitions with state. In process event callbacks can block their publisher or execute out of order depending on implementation. Durable cross-process messaging has stronger failure and identity questions. Enterprise patterns such as Repository and Unit of Work align storage interfaces with transaction boundaries. Splitting controllers, services and repositories by habit can add layers that carry no policy.

## Interview and revision

Compare Strategy with State. Strategy selects a policy under a stable call, while State behavior depends on the object's lifecycle and transitions.

## Practice

Complete the [guided and independent exercises](PRACTICE.md), then compare with the [worked solution](SOLUTIONS.md).

## References

Supporting source locations accessed on 2026-12-08. Reference versions support the cited mechanism areas and do not constitute a verified compatibility matrix for later integration exercises.

- [MADR decision record template](https://raw.githubusercontent.com/adr/madr/develop/template/adr-template.md)
- [Spring 6.2.15 IoC introduction](https://raw.githubusercontent.com/spring-projects/spring-framework/v6.2.15/framework-docs/modules/ROOT/pages/core/beans/introduction.adoc)
- [RabbitMQ acknowledgments and confirms](https://raw.githubusercontent.com/rabbitmq/rabbitmq-website/main/docs/confirms.md)

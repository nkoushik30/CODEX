# Aspect-Oriented Programming

Aspect-Oriented Programming (AOP) modularizes cross-cutting behavior such as transaction boundaries, authorization checks, metrics and tracing. An aspect combines a join-point selection (pointcut) with advice executed before, after or around a matched operation. AOP can reduce duplicated infrastructure code, but hidden control flow makes debugging and correctness harder. This chapter focuses on proxy-based AOP used by common Java frameworks.

## Join points, pointcuts and advice

A join point is an execution point the framework can intercept; a pointcut selects matching operations; advice defines behavior before, after-returning, after-throwing or around execution. Keep pointcuts narrow and stable. Broad package-wide matching can silently apply behavior to new methods. Around advice must proceed exactly as intended and preserve return values, exceptions and timing semantics.

## Proxy boundaries and limitations

Proxy-based AOP intercepts calls that cross a proxy. Self-invocation within the same object may bypass advice. Final/private methods and construction-time calls can be unproxyable depending on framework/proxy type. Understand interface-based versus subclass proxies and inspect the actual bean graph. Do not call internal methods through self-injection merely to force advice; refactor a meaningful boundary instead.

## Transaction and security advice

Transaction advice defines begin/commit/rollback rules and propagation. Checked/unchecked exception policy is framework-configured and must be reviewed. A method annotation alone does not prove a transaction was applied. Authorization advice should enforce policy but should not replace object-level checks when ownership is data-dependent. Metrics/tracing advice should avoid high-cardinality labels and sensitive payloads. Prefer explicit code when hidden behavior obscures a critical invariant.

References: [Spring AOP reference](https://docs.spring.io/spring-framework/reference/core/aop.html), [Spring transaction management](https://docs.spring.io/spring-framework/reference/data-access/transaction.html). The local fixture demonstrates explicit decorator composition, not a Spring proxy runtime.

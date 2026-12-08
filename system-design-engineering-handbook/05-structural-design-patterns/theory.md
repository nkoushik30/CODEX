# Structural design patterns

Structural patterns organize objects and interfaces to adapt, compose or control behavior. Adapter, Decorator, Facade, Proxy, Composite, Bridge and Flyweight can reduce coupling when the relationship is meaningful; they can also obscure flow if used mechanically. This chapter explains intent and system-design applications. The lab implements an adapter for a legacy notifier and a decorator that adds counting, verifying behavior without changing the legacy class.

## Common patterns

Adapter maps one contract to another. Decorator wraps an object with the same contract to add behavior while composing wrappers. Facade presents a simpler operation over multiple collaborators. Proxy controls access, caching, remote call or lifecycle while standing in for a subject; security boundaries must remain explicit. Composite treats leaf and group uniformly but needs clear aggregation semantics. Bridge separates abstraction from implementation when both vary. Flyweight shares immutable intrinsic state while keeping per-use extrinsic state outside.

## Operational and design costs

Decorators can alter ordering, exception and retry behavior; define it. A proxy is not automatically a security boundary. Facades should not hide partial failures or transaction semantics. Composite operations should be safe for empty/mixed children. Flyweight sharing requires immutable state and bounded cache lifecycle. Keep dependency direction and observability visible. Pattern names do not replace contracts, timeouts, idempotency or failure handling.

The Java fixture adapts a legacy API and decorates calls with a counter. Four assertions check output and invocation count. It does not implement retries, network proxies, cache invalidation or security controls. [Refactoring Guru structural patterns](https://refactoring.guru/design-patterns/structural-patterns), [Java Proxy API](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/lang/reflect/Proxy.html).

# Timeouts, retries and idempotency

## Learning objectives

Distributed calls fail in ambiguous ways: a caller may time out after a server completed the work, a response may be lost, or a dependency may be overloaded. This chapter shows how to bound work, make retries safe and avoid amplifying an outage.

## 1. Bound every wait

Set deadlines for inbound requests and propagate the remaining budget to downstream work. A service with a 2-second request budget cannot safely spend 2 seconds on each of three sequential dependencies. Allocate explicit budgets for connection establishment, response headers, body processing and application work where the client supports those controls.

Choose timeouts from measured latency distributions and user requirements, not from a single average. Too-short timeouts reject healthy slow requests; too-long timeouts tie up threads, connections and memory. Emit timeout counts and latency by dependency, and distinguish a local caller deadline from a dependency's own error.

## 2. Retry only when justified

Retries can recover transient failures, but they also multiply traffic. If several layers each retry, one user request can create many dependency attempts. Assign retry ownership to one layer where practical. Retry only errors considered transient, use a bounded attempt count and an overall deadline, and apply exponential backoff with random jitter to avoid synchronized retry waves.

Do not automatically retry a non-idempotent operation after an ambiguous timeout. A payment or resource creation may have succeeded even though the caller did not receive the response. Use an idempotency key scoped to the caller and operation, persist the outcome, and return the same result for a legitimate repeat. Define key expiry and behavior when the same key is reused with a different request body.

## 3. Idempotent operations

An operation is idempotent when repeating it has the same intended effect as applying it once. Setting a desired configuration to a value can be idempotent; incrementing a counter generally is not. A request identifier alone is not enough: the server must atomically record the identifier with the result or otherwise prevent duplicate effects under concurrent retries.

For asynchronous work, distinguish accepted from completed. Return a durable operation ID, expose status, and make polling safe. If a worker can process a message more than once, make the handler idempotent or use a transaction/outbox pattern that coordinates state change and event publication.

## 4. Circuit breakers and bulkheads

A circuit breaker stops calls to a dependency after a defined failure pattern, allows a limited probe after a cooldown, and closes again when recovery is observed. It protects callers from waiting repeatedly on a failing dependency, but it can also block healthy traffic if thresholds are poorly tuned. Monitor open/half-open state and define the fallback behavior.

Bulkheads isolate resource pools so one slow dependency cannot consume all worker threads or connections. Use per-dependency concurrency limits and queues with finite capacity. Reject or shed lower-priority work when the budget is exhausted; an unbounded queue stores an outage as growing latency and memory use.

Fallback behavior must preserve correctness. Stale cached data may be acceptable for a catalog but not for account balance or access revocation. Fail open or fail closed based on the operation's security and business impact, and document that decision.

## 5. Failure exercise: inventory and checkout

A checkout service calls inventory, payment and notification services. Payment sometimes completes after the checkout caller times out.

1. Draw the request path and set a total deadline with a budget per call.
2. Decide which operations can be retried safely and define their idempotency keys.
3. Limit concurrent requests to each dependency and choose a bounded queue policy.
4. Decide what the customer sees if notification fails after payment succeeds.
5. Specify metrics, alert conditions and a safe recovery or reconciliation process.

**Worked approach:** persist an order state machine, reserve inventory with a request key, and create a payment intent with an idempotency key that survives retries. Treat notification as asynchronous work that can be retried independently. If payment outcome is uncertain, query or reconcile by provider transaction ID instead of issuing a new charge. Use a circuit breaker and concurrency limit for each remote dependency. Alert on aged pending orders and reconcile them rather than assuming a timeout means failure.

## 6. Operational signals

Track request deadline exhaustion, retry attempts, retry success, dependency latency, in-flight calls, queue depth, circuit state, idempotency conflicts and age of incomplete operations. Break down by dependency and operation, but avoid high-cardinality labels such as raw user IDs or request bodies. Logs should carry trace and operation IDs without exposing secrets.

## Review questions

1. Why can a timeout not prove that a remote operation did not happen?
2. How can retries at multiple service layers create an outage multiplier?
3. When is serving stale data an unsafe fallback?
4. What state must be stored to make an idempotency key reliable under concurrency?

## References to verify

AWS Builders' Library, *Timeouts, retries, and backoff with jitter*: <https://aws.amazon.com/builders-library/timeouts-retries-and-backoff-with-jitter/> · Google SRE Book, *Addressing Cascading Failures*: <https://sre.google/sre-book/addressing-cascading-failures/>. These pages were not available through the current network path (HTTP tunnel 403); check provider-specific client behavior before implementing.

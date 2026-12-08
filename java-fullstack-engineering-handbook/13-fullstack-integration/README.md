# Full stack integration and compatibility

Treat the web UI and API as separately evolving callers. A JSON response is an external contract with field types, units, stable IDs and explicit errors. Validate at both trust boundaries. The server validates authorization and business invariants. The client validates enough shape for usable display and sensible failure. During deploy, an older browser bundle can keep calling newer APIs. Make additive changes with compatible defaults and stage removals over a version window. Contract tests should exercise deployed paths where routing, proxying, headers and cookies influence behavior.

The catalog uses a Vite local proxy for `/api`, so browser origin does not change in development. For production, serve assets and API under a deliberate TLS and origin plan. Separate transport failures, application request errors and unknown write outcomes. Capture a correlation identifier through ingress and backend. Do not retry operations that can duplicate effects unless the API supports stable identities. Use `ETag` or version predicates when concurrent edits would otherwise overwrite each other.

## Interview and revision

Describe how a Vite development proxy differs from deployed ingress, and which logs would distinguish an integration error from a database conflict.

## Practice

Complete the [guided and independent exercises](PRACTICE.md), then compare with the [worked solution](SOLUTIONS.md).

## References

Supporting source locations accessed on 2026-12-08. Reference versions support the cited mechanism areas and do not constitute a verified compatibility matrix for later integration exercises.

- [HTTP Semantics specification source](https://raw.githubusercontent.com/httpwg/http-core/main/rfc9110.xml)
- [React state as a snapshot](https://raw.githubusercontent.com/reactjs/react.dev/main/src/content/learn/state-as-a-snapshot.md)
- [Spring 6.2.15 IoC introduction](https://raw.githubusercontent.com/spring-projects/spring-framework/v6.2.15/framework-docs/modules/ROOT/pages/core/beans/introduction.adoc)

# API Architecture

API architecture defines how clients and services exchange commands, queries and events. REST/HTTP, GraphQL, gRPC and asynchronous messaging have different coupling, latency, typing, caching, streaming and failure properties. Select from client needs, service boundaries, compatibility, security and operational capability; avoid exposing internal persistence topology as a public contract.

## Styles and boundaries

REST/HTTP uses resource-oriented semantics, broad tooling and cache support. GraphQL gives clients flexible query shape but needs depth/complexity limits, authorization per field and N+1 control. gRPC offers typed contracts and efficient binary transport but requires compatible client/proxy tooling and careful evolution. Messaging decouples time but introduces delivery, ordering, idempotency, dead-letter and observability requirements. These styles can coexist behind explicit boundaries.

## Contract and reliability

Version schemas compatibly, define errors/timeouts, pagination/stream bounds and idempotency. Use OpenAPI, protobuf or event schemas as reviewed contracts and test consumer compatibility. Authentication does not imply resource authorization. Rate-limit expensive operations and bound payloads. Retries must respect operation safety and overall deadlines. Never claim exactly-once side effects without a concrete transactional/idempotent design.

## Operations and evolution

Track latency by method/route, error class, payload size, retries, queue lag and client version. Preserve trace context while sanitizing sensitive fields. Roll out schema additions before consumers require them; remove old contract only after usage evidence. The local fixture validates method/path/limit combinations only, not network protocol behavior. References: [OpenAPI](https://www.openapis.org/), [gRPC](https://grpc.io/docs/what-is-grpc/core-concepts/), [AsyncAPI](https://www.asyncapi.com/docs/reference/specification/latest).

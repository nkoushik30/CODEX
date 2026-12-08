# Catalog full stack study project

This local project joins a TypeScript React interface, Java 21 Spring Boot API, Security filters, Hibernate JPA, Flyway and an in-memory H2 default. An optional Compose definition describes PostgreSQL 17. The browser view reads a public catalog. Writes are protected and can be practiced through an HTTP client. The synthetic seed migration makes the first read immediately useful.

```mermaid
flowchart LR
    UI[React client] -->|GET via local Vite proxy| API[Spring MVC and security]
    API --> Domain[Catalog service]
    Domain --> DB[(Flyway managed catalog table)]
```

## Run locally

In this folder run `mvn verify` using JDK 21 and Maven. Then use `mvn spring-boot:run`. In `frontend/`, run `npm ci`, `npm run build` and `npm run dev` using a supported Node version, such as Node 24. Open the local URL printed by Vite. `GET /api/items` and `GET /actuator/health` exercise the read and health routes. `npm run build` produces static frontend assets. A deployed same-origin proxy must route `/api/` to the application separately from those assets.

For a local write, start the app with `CATALOG_WRITE_TOKEN` set to a random local string of at least 32 characters, and supply it as `Authorization: Bearer ...` in your HTTP client. When no token is configured, writes reject requests by default. This static token is a local teaching control. Deployed services need an approved identity provider and authorization at the resource boundary. The app binds to loopback by default. This JSON bearer setup avoids ambient cookie credentials. A session or cookie-based version needs its own CSRF policy.

| Endpoint | Request and result |
|---|---|
| `GET /api/items?limit=25` | Stable SKU-ordered first page, limit between 1 and 100. |
| `GET /api/items/{sku}` | Item or `404`. |
| `POST /api/items` | `{ "sku": "PEN-1", "name": "Pen", "price": 1.25, "stock": 10 }` returns `201`, invalid values `400` or a conflicting duplicate `409`. |
| `POST /api/items/{sku}/reservations` | `{ "quantity": 2 }` decrements stock under the SQL predicate. A missing or insufficient item returns a generic conflict. |
| `GET /actuator/health` | Local application health. |

Reservations use an atomic conditional quantity update. This example has no durable business idempotency key, so clients should avoid automatic retry after an unknown write outcome. See the separate System Design reservation lab for the boundary this would require. The price is USD and serves as display data. Use decimal or integer minor-unit semantics for actual monetary arithmetic.

For the optional disposable PostgreSQL setup, supply an environment value for `DATABASE_PASSWORD`, then run `docker compose up --build`. Stop it with `docker compose down`. Remove the data volume with `docker compose down -v` only if its contents are disposable. Database specifications, production authentication, browser end-to-end testing and cloud delivery require further work as described in the [handbook validation report](../../VALIDATION-REPORT.md).

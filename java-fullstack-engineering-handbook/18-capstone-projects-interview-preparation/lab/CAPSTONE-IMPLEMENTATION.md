# Capstone implementation artifacts

- [PostgreSQL schema](sql/V001__booking_schema.sql) uses tenant-scoped keys, versioned bookings, an exclusion constraint for overlapping confirmed provider slots, idempotency records and an outbox table.
- [OpenAPI contract](api/openapi.yaml) documents availability, idempotent booking creation, tenant-scoped retrieval, conditional cancellation and error cases.
- [Java domain slice](java/README.md) demonstrates in-memory booking overlap, idempotency and cancellation behavior.

The schema and API are teaching artifacts. Review database extension privileges, exclusion-lock behavior, migration rollback, authentication, payment-provider implementation and operational requirements before production use. The Java slice does not connect to the schema and has no web layer.

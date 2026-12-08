-- PostgreSQL teaching schema. Review migration lock/rollback behavior before production use.
CREATE EXTENSION IF NOT EXISTS btree_gist;

CREATE TABLE tenant (
    tenant_id UUID PRIMARY KEY,
    display_name TEXT NOT NULL CHECK (length(trim(display_name)) BETWEEN 1 AND 160),
    created_at TIMESTAMPTZ NOT NULL DEFAULT now()
);

CREATE TABLE provider (
    tenant_id UUID NOT NULL REFERENCES tenant(tenant_id),
    provider_id UUID NOT NULL,
    display_name TEXT NOT NULL,
    active BOOLEAN NOT NULL DEFAULT TRUE,
    PRIMARY KEY (tenant_id, provider_id)
);

CREATE TABLE customer (
    tenant_id UUID NOT NULL REFERENCES tenant(tenant_id),
    customer_id UUID NOT NULL,
    created_at TIMESTAMPTZ NOT NULL DEFAULT now(),
    PRIMARY KEY (tenant_id, customer_id)
);

CREATE TABLE booking (
    tenant_id UUID NOT NULL REFERENCES tenant(tenant_id),
    booking_id UUID NOT NULL,
    provider_id UUID NOT NULL,
    customer_id UUID NOT NULL,
    slot TSTZRANGE NOT NULL,
    status TEXT NOT NULL CHECK (status IN ('CONFIRMED','CANCELLED','COMPLETED')),
    version BIGINT NOT NULL DEFAULT 0,
    created_at TIMESTAMPTZ NOT NULL DEFAULT now(),
    PRIMARY KEY (tenant_id, booking_id),
    FOREIGN KEY (tenant_id, provider_id) REFERENCES provider(tenant_id, provider_id),
    FOREIGN KEY (tenant_id, customer_id) REFERENCES customer(tenant_id, customer_id),
    CHECK (NOT isempty(slot) AND lower_inc(slot) AND NOT upper_inc(slot)),
    EXCLUDE USING gist (tenant_id WITH =, provider_id WITH =, slot WITH &&)
        WHERE (status = 'CONFIRMED')
);

CREATE INDEX booking_customer_recent
    ON booking (tenant_id, customer_id, created_at DESC);

CREATE TABLE idempotency_record (
    tenant_id UUID NOT NULL REFERENCES tenant(tenant_id),
    principal_id TEXT NOT NULL,
    operation TEXT NOT NULL,
    idempotency_key TEXT NOT NULL CHECK (length(idempotency_key) BETWEEN 1 AND 128),
    request_hash BYTEA NOT NULL,
    response_status INTEGER,
    response_body JSONB,
    booking_id UUID,
    expires_at TIMESTAMPTZ NOT NULL,
    PRIMARY KEY (tenant_id, principal_id, operation, idempotency_key),
    FOREIGN KEY (tenant_id, booking_id) REFERENCES booking(tenant_id, booking_id)
);

CREATE TABLE outbox_event (
    event_id UUID PRIMARY KEY,
    tenant_id UUID NOT NULL REFERENCES tenant(tenant_id),
    aggregate_id UUID NOT NULL,
    event_type TEXT NOT NULL,
    schema_version INTEGER NOT NULL CHECK (schema_version > 0),
    payload JSONB NOT NULL,
    created_at TIMESTAMPTZ NOT NULL DEFAULT now(),
    published_at TIMESTAMPTZ
);
CREATE INDEX outbox_unpublished ON outbox_event (created_at) WHERE published_at IS NULL;

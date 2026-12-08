PRAGMA foreign_keys = ON;
CREATE TABLE customer (
    customer_id INTEGER PRIMARY KEY,
    email TEXT NOT NULL UNIQUE
);
CREATE TABLE purchase_order (
    order_id INTEGER PRIMARY KEY,
    customer_id INTEGER NOT NULL REFERENCES customer(customer_id),
    status TEXT NOT NULL CHECK (status IN ('pending', 'paid', 'cancelled')),
    total_cents INTEGER NOT NULL CHECK (total_cents >= 0)
);
CREATE INDEX purchase_order_customer_status_idx ON purchase_order(customer_id, status);

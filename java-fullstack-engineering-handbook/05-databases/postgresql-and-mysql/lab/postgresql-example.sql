-- Review and run on the exact supported PostgreSQL release before adopting.
CREATE TABLE inventory (
    sku text PRIMARY KEY,
    stock integer NOT NULL CHECK (stock >= 0),
    version bigint NOT NULL DEFAULT 0
);
CREATE INDEX inventory_available_idx ON inventory (sku) WHERE stock > 0;
UPDATE inventory
SET stock = stock - 1, version = version + 1
WHERE sku = $1 AND stock > 0 AND version = $2
RETURNING stock, version;

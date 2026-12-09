-- Executable conditional-reservation example for PostgreSQL.
-- Run with: psql -v ON_ERROR_STOP=1 -f postgresql-example.sql
CREATE TABLE inventory (
    sku text PRIMARY KEY,
    stock integer NOT NULL CHECK (stock >= 0),
    version bigint NOT NULL DEFAULT 0
);
CREATE INDEX inventory_available_idx ON inventory (sku) WHERE stock > 0;
INSERT INTO inventory (sku, stock, version) VALUES ('demo-1', 2, 0);
PREPARE reserve_inventory(text, bigint) AS
    UPDATE inventory
    SET stock = stock - 1, version = version + 1
    WHERE sku = $1 AND stock > 0 AND version = $2
    RETURNING stock, version;
EXECUTE reserve_inventory('demo-1', 0);
-- A stale version returns zero rows; exhausted inventory does too.
EXECUTE reserve_inventory('demo-1', 0);
SELECT sku, stock, version FROM inventory WHERE sku = 'demo-1';
DEALLOCATE reserve_inventory;

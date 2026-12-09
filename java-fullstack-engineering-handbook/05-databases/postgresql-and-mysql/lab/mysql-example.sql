-- Executable conditional-reservation example for MySQL 8 / InnoDB.
-- Run with: mysql -uUSER -p DATABASE < mysql-example.sql
CREATE TABLE inventory (
    sku varchar(128) NOT NULL PRIMARY KEY,
    stock integer NOT NULL,
    version bigint NOT NULL DEFAULT 0,
    available boolean GENERATED ALWAYS AS (stock > 0) STORED,
    CHECK (stock >= 0),
    INDEX inventory_available_idx (available, sku)
) ENGINE=InnoDB;
INSERT INTO inventory (sku, stock, version) VALUES ('demo-1', 2, 0);
SET @sku = 'demo-1';
SET @expected_version = 0;
PREPARE reserve_inventory FROM
    'UPDATE inventory SET stock = stock - 1, version = version + 1 WHERE sku = ? AND stock > 0 AND version = ?';
EXECUTE reserve_inventory USING @sku, @expected_version;
-- The second attempt uses the stale version and affects zero rows.
EXECUTE reserve_inventory USING @sku, @expected_version;
SELECT sku, stock, version FROM inventory WHERE sku = 'demo-1';
DEALLOCATE PREPARE reserve_inventory;

-- In application code, bind sku and expected_version as parameters instead
-- of interpolating user input into SQL text.

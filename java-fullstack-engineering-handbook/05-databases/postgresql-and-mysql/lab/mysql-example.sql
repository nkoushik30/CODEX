-- Review and run on the exact supported MySQL/InnoDB release before adopting.
CREATE TABLE inventory (
    sku varchar(128) NOT NULL PRIMARY KEY,
    stock integer NOT NULL,
    version bigint NOT NULL DEFAULT 0,
    available boolean GENERATED ALWAYS AS (stock > 0) STORED,
    CHECK (stock >= 0),
    INDEX inventory_available_idx (available, sku)
) ENGINE=InnoDB;
UPDATE inventory
SET stock = stock - 1, version = version + 1
WHERE sku = ? AND stock > 0 AND version = ?;

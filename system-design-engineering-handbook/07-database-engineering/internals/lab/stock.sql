CREATE TABLE inventory(sku TEXT PRIMARY KEY, quantity INTEGER NOT NULL CHECK(quantity >= 0), version INTEGER NOT NULL DEFAULT 0);
CREATE INDEX inventory_quantity ON inventory(quantity);

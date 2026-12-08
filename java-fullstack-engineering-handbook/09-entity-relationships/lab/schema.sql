PRAGMA foreign_keys = ON;
CREATE TABLE customer(customer_id INTEGER PRIMARY KEY, email TEXT NOT NULL UNIQUE);
CREATE TABLE purchase(purchase_id INTEGER PRIMARY KEY, customer_id INTEGER NOT NULL REFERENCES customer(customer_id), created_at TEXT NOT NULL);
CREATE TABLE purchase_line(purchase_id INTEGER NOT NULL REFERENCES purchase(purchase_id) ON DELETE CASCADE, line_no INTEGER NOT NULL CHECK(line_no > 0), sku TEXT NOT NULL, quantity INTEGER NOT NULL CHECK(quantity > 0), PRIMARY KEY(purchase_id,line_no));
CREATE INDEX purchase_by_customer_time ON purchase(customer_id,created_at);

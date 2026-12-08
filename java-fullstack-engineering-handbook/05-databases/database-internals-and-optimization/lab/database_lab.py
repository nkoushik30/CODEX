"""SQLite fixture for conditional updates and explicit index inspection."""

import sqlite3


def create_database() -> sqlite3.Connection:
    db = sqlite3.connect(":memory:")
    db.execute("CREATE TABLE inventory (sku TEXT PRIMARY KEY, tenant_id INTEGER NOT NULL, stock INTEGER NOT NULL CHECK(stock >= 0))")
    db.execute("CREATE INDEX inventory_tenant_sku_idx ON inventory(tenant_id, sku)")
    db.executemany("INSERT INTO inventory VALUES (?, ?, ?)", [(f"sku-{i}", i % 4, 20) for i in range(200)])
    return db


def reserve_one(db: sqlite3.Connection, sku: str) -> bool:
    cursor = db.execute("UPDATE inventory SET stock=stock-1 WHERE sku=? AND stock>0", (sku,))
    return cursor.rowcount == 1


def lookup_plan(db: sqlite3.Connection) -> list[str]:
    rows = db.execute("EXPLAIN QUERY PLAN SELECT sku FROM inventory WHERE tenant_id=? ORDER BY sku", (1,))
    return [str(row[3]) for row in rows]

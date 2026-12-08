"""SQLite-backed idempotent quota admission across independent processes."""
import sqlite3


def connect(path):
    db = sqlite3.connect(path, timeout=20, isolation_level=None)
    db.execute("PRAGMA busy_timeout = 20000")
    return db


def initialize(path):
    with connect(path) as db:
        db.execute("PRAGMA journal_mode = WAL")
        db.executescript("""
            CREATE TABLE IF NOT EXISTS quota(
                tenant TEXT PRIMARY KEY,
                used INTEGER NOT NULL DEFAULT 0 CHECK(used >= 0),
                capacity INTEGER NOT NULL CHECK(capacity >= 0)
            );
            CREATE TABLE IF NOT EXISTS admissions(
                tenant TEXT NOT NULL,
                request_id TEXT NOT NULL,
                admitted INTEGER NOT NULL CHECK(admitted IN (0, 1)),
                remaining INTEGER NOT NULL CHECK(remaining >= 0),
                PRIMARY KEY(tenant, request_id),
                FOREIGN KEY(tenant) REFERENCES quota(tenant)
            );
        """)


def configure_tenant(path, tenant, capacity):
    if not tenant or not isinstance(capacity, int) or capacity < 0:
        raise ValueError("tenant and non-negative integer capacity required")
    with connect(path) as db:
        db.execute("BEGIN IMMEDIATE")
        existing = db.execute("SELECT used FROM quota WHERE tenant=?", (tenant,)).fetchone()
        if existing is not None and capacity < existing[0]:
            db.rollback()
            raise ValueError("capacity cannot be reduced below already used quota")
        db.execute("INSERT INTO quota(tenant, used, capacity) VALUES (?, 0, ?) ON CONFLICT(tenant) DO UPDATE SET capacity=excluded.capacity", (tenant, capacity))
        db.commit()


def admit(path, tenant, request_id):
    if not tenant or not request_id:
        raise ValueError("tenant and request ID are required")
    db = connect(path)
    try:
        db.execute("BEGIN IMMEDIATE")
        existing = db.execute("SELECT admitted, remaining FROM admissions WHERE tenant=? AND request_id=?", (tenant, request_id)).fetchone()
        if existing:
            db.commit()
            return bool(existing[0]), existing[1], True
        row = db.execute("SELECT used, capacity FROM quota WHERE tenant=?", (tenant,)).fetchone()
        if row is None:
            raise ValueError("tenant is not configured")
        used, capacity = row
        accepted = used < capacity
        if accepted:
            used += 1
            db.execute("UPDATE quota SET used=? WHERE tenant=?", (used, tenant))
        remaining = capacity - used
        db.execute("INSERT INTO admissions VALUES (?, ?, ?, ?)", (tenant, request_id, int(accepted), remaining))
        db.commit()
        return accepted, remaining, False
    except Exception:
        db.rollback()
        raise
    finally:
        db.close()


def usage(path, tenant):
    with connect(path) as db:
        row = db.execute("SELECT used, capacity FROM quota WHERE tenant=?", (tenant,)).fetchone()
    if row is None:
        raise ValueError("tenant is not configured")
    return row

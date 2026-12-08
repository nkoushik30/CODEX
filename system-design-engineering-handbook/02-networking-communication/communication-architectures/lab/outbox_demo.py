"""SQLite transactional-outbox and idempotent-inbox teaching model."""
import json
import sqlite3


def connect(path):
    db = sqlite3.connect(path, timeout=2, isolation_level="DEFERRED")
    db.execute("PRAGMA foreign_keys = ON")
    return db


def initialize(path):
    with connect(path) as db:
        db.executescript("""
            CREATE TABLE IF NOT EXISTS orders(order_id TEXT PRIMARY KEY, amount_cents INTEGER NOT NULL CHECK(amount_cents > 0));
            CREATE TABLE IF NOT EXISTS outbox(event_id TEXT PRIMARY KEY, order_id TEXT NOT NULL REFERENCES orders(order_id), payload TEXT NOT NULL, published INTEGER NOT NULL DEFAULT 0 CHECK(published IN (0, 1)));
            CREATE TABLE IF NOT EXISTS inbox(consumer TEXT NOT NULL, event_id TEXT NOT NULL, PRIMARY KEY(consumer, event_id));
            CREATE TABLE IF NOT EXISTS projection(order_id TEXT PRIMARY KEY, amount_cents INTEGER NOT NULL);
        """)


def create_order(path, order_id, amount_cents):
    if not isinstance(order_id, str) or not order_id or not isinstance(amount_cents, int) or amount_cents <= 0:
        raise ValueError("order ID and positive integer cents are required")
    event_id = f"order-created:{order_id}"
    payload = json.dumps({"order_id": order_id, "amount_cents": amount_cents}, sort_keys=True)
    with connect(path) as db:
        db.execute("INSERT INTO orders VALUES (?, ?)", (order_id, amount_cents))
        db.execute("INSERT INTO outbox(event_id, order_id, payload) VALUES (?, ?, ?)", (event_id, order_id, payload))
    return event_id


def pending_events(path):
    with connect(path) as db:
        rows = db.execute("SELECT event_id, payload FROM outbox WHERE published = 0 ORDER BY event_id").fetchall()
    return [(event_id, json.loads(payload)) for event_id, payload in rows]


def apply_once(path, event_id, payload, *, fail_after_inbox=False):
    with connect(path) as db:
        inserted = db.execute("INSERT INTO inbox(consumer, event_id) VALUES ('order-projection', ?) ON CONFLICT DO NOTHING", (event_id,)).rowcount
        if not inserted:
            return False
        if fail_after_inbox:
            raise RuntimeError("simulated consumer failure before projection commit")
        db.execute("INSERT INTO projection(order_id, amount_cents) VALUES (?, ?) ON CONFLICT(order_id) DO UPDATE SET amount_cents=excluded.amount_cents", (payload["order_id"], payload["amount_cents"]))
    return True


def mark_published(path, event_id):
    with connect(path) as db:
        db.execute("UPDATE outbox SET published = 1 WHERE event_id = ?", (event_id,))


def read_projection(path):
    with connect(path) as db:
        return db.execute("SELECT order_id, amount_cents FROM projection ORDER BY order_id").fetchall()


def dispatch_one(path, event_id, payload, *, mark=True):
    applied = apply_once(path, event_id, payload)
    if mark:
        mark_published(path, event_id)
    return applied

import sqlite3
import unittest
from pathlib import Path


class SchemaTests(unittest.TestCase):
    def setUp(self):
        self.db = sqlite3.connect(":memory:")
        self.db.executescript(Path(__file__).parents[1].joinpath("schema.sql").read_text())

    def tearDown(self): self.db.close()

    def test_constraints_and_transaction_rollback(self):
        self.db.execute("INSERT INTO customer VALUES (1, 'a@example.test')")
        with self.assertRaises(sqlite3.IntegrityError): self.db.execute("INSERT INTO purchase VALUES (1, 1, 0, '2026-01-01')")
        self.db.rollback()
        self.assertEqual(self.db.execute("SELECT count(*) FROM purchase").fetchone()[0], 0)

    def test_foreign_key_and_unique_key(self):
        with self.assertRaises(sqlite3.IntegrityError): self.db.execute("INSERT INTO purchase VALUES (1, 9, 100, '2026-01-01')")
        self.db.execute("INSERT INTO customer VALUES (1, 'a@example.test')")
        with self.assertRaises(sqlite3.IntegrityError): self.db.execute("INSERT INTO customer VALUES (2, 'a@example.test')")

    def test_composite_index_in_plan(self):
        self.db.execute("INSERT INTO customer VALUES (1, 'a@example.test')")
        plan = self.db.execute("EXPLAIN QUERY PLAN SELECT * FROM purchase WHERE customer_id=? AND created_at>=?", (1, '2026-01-01')).fetchall()
        self.assertTrue(any("purchase_customer_time" in str(row) for row in plan))


if __name__ == "__main__": unittest.main()

from pathlib import Path
import sqlite3
import unittest


SCHEMA = Path(__file__).resolve().parents[1].joinpath("schema.sql").read_text()


class RelationalSchemaTests(unittest.TestCase):
    def setUp(self):
        self.db = sqlite3.connect(":memory:")
        self.db.executescript(SCHEMA)

    def tearDown(self):
        self.db.close()

    def test_primary_foreign_unique_and_check_constraints(self):
        self.db.execute("INSERT INTO customer VALUES (1, 'a@example.test')")
        with self.assertRaises(sqlite3.IntegrityError):
            self.db.execute("INSERT INTO customer VALUES (2, 'a@example.test')")
        with self.assertRaises(sqlite3.IntegrityError):
            self.db.execute("INSERT INTO purchase_order VALUES (1, 99, 'pending', 10)")
        with self.assertRaises(sqlite3.IntegrityError):
            self.db.execute("INSERT INTO purchase_order VALUES (1, 1, 'unknown', 10)")

    def test_transaction_rollback(self):
        self.db.execute("INSERT INTO customer VALUES (1, 'a@example.test')")
        with self.assertRaises(sqlite3.IntegrityError):
            with self.db:
                self.db.execute("INSERT INTO purchase_order VALUES (1, 1, 'pending', 50)")
                self.db.execute("INSERT INTO purchase_order VALUES (2, 404, 'pending', 50)")
        self.assertEqual(self.db.execute("SELECT count(*) FROM purchase_order").fetchone()[0], 0)

    def test_composite_lookup_returns_expected_rows(self):
        self.db.execute("INSERT INTO customer VALUES (1, 'a@example.test')")
        self.db.execute("INSERT INTO purchase_order VALUES (1, 1, 'pending', 50)")
        result = self.db.execute("SELECT order_id FROM purchase_order WHERE customer_id=? AND status=?", (1, "pending"))
        self.assertEqual(result.fetchall(), [(1,)])


if __name__ == "__main__":
    unittest.main()

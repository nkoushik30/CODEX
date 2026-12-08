import sqlite3
import unittest
from pathlib import Path


class RelationshipSchemaTests(unittest.TestCase):
    def setUp(self):
        self.db=sqlite3.connect(":memory:"); self.db.execute("PRAGMA foreign_keys=ON")
        self.db.executescript(Path(__file__).parents[1].joinpath("schema.sql").read_text())
        self.db.execute("INSERT INTO customer VALUES(1,'a@example.test')")
        self.db.execute("INSERT INTO purchase VALUES(10,1,'2026-01-01')")

    def tearDown(self): self.db.close()

    def test_one_to_many_and_cascade(self):
        self.db.execute("INSERT INTO purchase_line VALUES(10,1,'sku',2)")
        self.db.execute("DELETE FROM purchase WHERE purchase_id=10")
        self.assertEqual(self.db.execute("SELECT count(*) FROM purchase_line").fetchone()[0],0)

    def test_foreign_key_and_composite_identity(self):
        with self.assertRaises(sqlite3.IntegrityError): self.db.execute("INSERT INTO purchase_line VALUES(99,1,'sku',1)")
        self.db.execute("INSERT INTO purchase_line VALUES(10,1,'sku',1)")
        with self.assertRaises(sqlite3.IntegrityError): self.db.execute("INSERT INTO purchase_line VALUES(10,1,'other',1)")

    def test_customer_email_unique(self):
        with self.assertRaises(sqlite3.IntegrityError): self.db.execute("INSERT INTO customer VALUES(2,'a@example.test')")


if __name__ == "__main__": unittest.main()

import sqlite3
import unittest
from pathlib import Path


class InternalsTests(unittest.TestCase):
    def setUp(self):
        self.db = sqlite3.connect(":memory:")
        self.db.executescript(Path(__file__).parents[1].joinpath("stock.sql").read_text())
        self.db.execute("INSERT INTO inventory VALUES ('sku-1', 3, 0)")

    def tearDown(self): self.db.close()

    def test_conditional_update_is_atomic_for_available_stock(self):
        changed = self.db.execute("UPDATE inventory SET quantity=quantity-1, version=version+1 WHERE sku=? AND quantity>=?", ("sku-1", 2)).rowcount
        self.assertEqual(changed, 1)
        self.assertEqual(self.db.execute("SELECT quantity,version FROM inventory").fetchone(), (2,1))

    def test_rejects_underflow(self):
        changed = self.db.execute("UPDATE inventory SET quantity=quantity-2 WHERE sku=? AND quantity>=?", ("sku-1", 4)).rowcount
        self.assertEqual(changed, 0)

    def test_lookup_plan_uses_primary_key(self):
        plan = self.db.execute("EXPLAIN QUERY PLAN SELECT quantity FROM inventory WHERE sku=?", ("sku-1",)).fetchall()
        self.assertTrue(any("PRIMARY KEY" in str(row).upper() or "INDEX" in str(row).upper() for row in plan))


if __name__ == "__main__": unittest.main()

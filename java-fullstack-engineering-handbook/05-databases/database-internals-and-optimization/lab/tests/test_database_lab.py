import unittest

from database_lab import create_database, lookup_plan, reserve_one


class DatabaseInternalsTests(unittest.TestCase):
    def setUp(self):
        self.db = create_database()

    def tearDown(self):
        self.db.close()

    def test_conditional_update_and_floor(self):
        self.db.execute("UPDATE inventory SET stock=1 WHERE sku='sku-1'")
        self.assertTrue(reserve_one(self.db, "sku-1"))
        self.assertFalse(reserve_one(self.db, "sku-1"))
        self.assertEqual(self.db.execute("SELECT stock FROM inventory WHERE sku='sku-1'").fetchone()[0], 0)

    def test_index_exists_in_query_plan(self):
        details = " ".join(lookup_plan(self.db))
        self.assertIn("inventory_tenant_sku_idx", details)

    def test_unknown_sku_is_not_reserved(self):
        self.assertFalse(reserve_one(self.db, "missing"))


if __name__ == "__main__":
    unittest.main()

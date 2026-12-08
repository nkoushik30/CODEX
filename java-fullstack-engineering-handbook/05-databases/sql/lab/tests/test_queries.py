import sqlite3
import unittest
from pathlib import Path


class SqlQueryTests(unittest.TestCase):
    def setUp(self):
        self.db = sqlite3.connect(":memory:")
        self.db.executescript(Path(__file__).parents[2].parent.joinpath("relational-database-fundamentals", "lab", "schema.sql").read_text())
        self.db.execute("INSERT INTO customer VALUES (1, 'a@example.test')")
        self.db.execute("INSERT INTO customer VALUES (2, 'b@example.test')")
        self.db.executemany("INSERT INTO purchase_order VALUES (?, ?, ?, ?)", [
            (10, 1, "paid", 900), (11, 1, "pending", 1200), (12, 2, "paid", 300)])
        self.queries = Path(__file__).parents[1].joinpath("queries.sql").read_text().split(";")

    def tearDown(self):
        self.db.close()

    def test_parameterized_left_join_aggregate(self):
        rows = self.db.execute(self.queries[0], (1,)).fetchall()
        self.assertEqual(rows, [(1, "a@example.test", 2, 2100)])
        zero = self.db.execute(self.queries[0], (2,)).fetchone()
        self.assertEqual(zero[2:], (1, 300))

    def test_window_function_tie_break(self):
        ranked = self.db.execute(self.queries[1]).fetchall()
        self.assertEqual(ranked, [(11, 1, 1200), (12, 2, 300)])

    def test_null_predicate_is_not_equality(self):
        self.assertEqual(self.db.execute("SELECT NULL = NULL").fetchone()[0], None)
        self.assertEqual(self.db.execute("SELECT NULL IS NULL").fetchone()[0], 1)


if __name__ == "__main__":
    unittest.main()

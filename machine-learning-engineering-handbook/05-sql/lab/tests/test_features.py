import sqlite3
import unittest
from features import build_daily_features


class FeatureSqlTests(unittest.TestCase):
    def setUp(self):
        self.db = sqlite3.connect(":memory:")
        self.db.executescript("""
          CREATE TABLE events(user_id INTEGER, day TEXT, amount REAL);
          CREATE TABLE labels(user_id INTEGER PRIMARY KEY, label INTEGER);
          INSERT INTO labels VALUES (1, 1), (2, 0);
          INSERT INTO events VALUES (1, '2026-01-01', 2.0), (1, '2026-01-01', 3.0),
                                   (2, '2026-01-02', 4.0), (1, '2026-02-01', 8.0);
        """)

    def tearDown(self):
        self.db.close()

    def test_aggregate_window_and_boundaries(self):
        rows = build_daily_features(self.db, "2026-01-01", "2026-02-01")
        self.assertEqual(rows, [(1, "2026-01-01", 2, 5.0, 1), (2, "2026-01-02", 1, 4.0, 0)])

    def test_empty_interval(self):
        self.assertEqual(build_daily_features(self.db, "2026-03-01", "2026-04-01"), [])

    def test_values_are_parameters(self):
        self.assertEqual(build_daily_features(self.db, "' OR 1=1 --", "2026-02-01"), [(1, "2026-01-01", 2, 5.0, 1), (2, "2026-01-02", 1, 4.0, 0)])


if __name__ == "__main__":
    unittest.main()

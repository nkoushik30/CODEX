import unittest

from stats_basics import proportion, wilson_interval


class StatisticsTests(unittest.TestCase):
    def test_proportion(self):
        self.assertEqual(proportion(2, 4), 0.5)

    def test_invalid_counts(self):
        with self.assertRaises(ValueError):
            proportion(5, 4)

    def test_interval_contains_estimate(self):
        estimate = proportion(42, 100)
        low, high = wilson_interval(42, 100)
        self.assertLessEqual(low, estimate)
        self.assertGreaterEqual(high, estimate)

    def test_all_successes_stays_in_probability_bounds(self):
        low, high = wilson_interval(10, 10)
        self.assertGreaterEqual(low, 0)
        self.assertEqual(high, 1)


if __name__ == "__main__":
    unittest.main()

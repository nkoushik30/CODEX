import unittest

from ml_statistics import mean, sample_variance, z_interval_mean


class StatisticsTests(unittest.TestCase):
    def test_mean_and_sample_variance(self):
        self.assertEqual(mean([1.0, 2.0, 3.0]), 2.0)
        self.assertEqual(sample_variance([1.0, 2.0, 3.0]), 1.0)

    def test_interval_contains_sample_mean(self):
        low, high = z_interval_mean([1.0, 2.0, 3.0])
        self.assertLessEqual(low, 2.0)
        self.assertGreaterEqual(high, 2.0)

    def test_invalid_samples_rejected(self):
        with self.assertRaises(ValueError):
            sample_variance([2.0])
        with self.assertRaises(ValueError):
            mean([float("nan")])


if __name__ == "__main__":
    unittest.main()

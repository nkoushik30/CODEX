import unittest
from estimation import bootstrap_mean_interval, covariance, sample_moments, wilson_interval


class EstimationTests(unittest.TestCase):
    def test_sample_moments_use_sample_variance(self):
        self.assertEqual(sample_moments([1, 2, 3]), (2, 1))

    def test_covariance_captures_linear_pairing(self):
        self.assertEqual(covariance([1, 2, 3], [2, 4, 6]), 2)

    def test_wilson_interval_is_bounded_even_at_zero_success(self):
        low, high = wilson_interval(0, 20)
        self.assertEqual(low, 0)
        self.assertGreater(high, 0)
        self.assertLess(high, 1)

    def test_bootstrap_is_reproducible_and_contains_sample_mean(self):
        values = [1, 2, 2, 3, 4]
        first = bootstrap_mean_interval(values, resamples=500, seed=27)
        self.assertEqual(first, bootstrap_mean_interval(values, resamples=500, seed=27))
        self.assertLessEqual(first[0], sum(values) / len(values))
        self.assertGreaterEqual(first[1], sum(values) / len(values))

    def test_estimation_validation(self):
        with self.assertRaises(ValueError): sample_moments([1])
        with self.assertRaises(ValueError): covariance([1, 2], [1])
        with self.assertRaises(ValueError): wilson_interval(3, 2)
        with self.assertRaises(ValueError): bootstrap_mean_interval([], resamples=100)


if __name__ == "__main__":
    unittest.main()

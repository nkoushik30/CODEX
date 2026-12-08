import math
import random
import unittest
from fitting import fit_normal, normal_ks_distance, normal_log_likelihood


class FittingTests(unittest.TestCase):
    def test_fit_normal_uses_mle_scale(self):
        mean, scale = fit_normal([1.0, 2.0, 3.0])
        self.assertAlmostEqual(mean, 2.0)
        self.assertAlmostEqual(scale, math.sqrt(2.0 / 3.0))

    def test_fit_rejects_constant_sample_and_nonfinite(self):
        with self.assertRaises(ValueError):
            fit_normal([2.0, 2.0])
        with self.assertRaises(ValueError):
            fit_normal([1.0, float("nan")])

    def test_log_likelihood_is_finite(self):
        self.assertTrue(math.isfinite(normal_log_likelihood([-1, 0, 1], 0, 1)))

    def test_ks_distance_small_for_seeded_normal_sample(self):
        rng = random.Random(422)
        sample = [rng.gauss(3.0, 2.0) for _ in range(2000)]
        mean, scale = fit_normal(sample[:1000])
        self.assertLess(normal_ks_distance(sample[1000:], mean, scale), 0.08)

    def test_ks_distance_distinguishes_shifted_heldout_data(self):
        self.assertGreater(normal_ks_distance([10, 11, 12, 13], 0, 1), 0.99)


if __name__ == "__main__":
    unittest.main()

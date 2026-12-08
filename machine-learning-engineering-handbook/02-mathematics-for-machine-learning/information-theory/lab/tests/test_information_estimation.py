import math
import random
import unittest
from information_estimation import empirical_entropy, empirical_mutual_information


class InformationEstimationTests(unittest.TestCase):
    def test_empirical_entropy_matches_balanced_binary(self):
        self.assertAlmostEqual(empirical_entropy(["a", "b", "a", "b"]), math.log(2))

    def test_empirical_mutual_information_matches_perfect_copy(self):
        self.assertAlmostEqual(empirical_mutual_information(["a", "b"] * 10, ["a", "b"] * 10), math.log(2))

    def test_independent_balanced_grid_has_zero_plugin_mi(self):
        left = [x for x in ("a", "b") for _ in range(100)]
        right = [y for _ in ("a", "b") for y in ("a", "b") for _ in range(50)]
        self.assertAlmostEqual(empirical_mutual_information(left, right), 0.0)

    def test_smoothed_sparse_table_is_finite(self):
        self.assertTrue(math.isfinite(empirical_mutual_information(["a", "b"], ["x", "y"], pseudocount=0.5)))

    def test_rejects_invalid_samples(self):
        with self.assertRaises(ValueError): empirical_entropy([])
        with self.assertRaises(ValueError): empirical_mutual_information(["a"], [])
        with self.assertRaises(ValueError): empirical_entropy(["a"], pseudocount=-1)

    def test_seeded_independent_sample_estimate_is_bounded(self):
        rng = random.Random(17)
        left = [rng.choice(["a", "b"]) for _ in range(5000)]
        right = [rng.choice(["x", "y"]) for _ in range(5000)]
        estimate = empirical_mutual_information(left, right)
        self.assertGreaterEqual(estimate, 0.0)
        self.assertLess(estimate, 0.02)


if __name__ == "__main__":
    unittest.main()

import math
import unittest

from information import cross_entropy, entropy, kl_divergence, mutual_information


class InformationTests(unittest.TestCase):
    def test_entropy_and_identical_kl(self):
        self.assertAlmostEqual(entropy([0.5, 0.5]), math.log(2))
        self.assertAlmostEqual(kl_divergence([0.2, 0.8], [0.2, 0.8]), 0.0)

    def test_cross_entropy_and_support_mismatch(self):
        self.assertGreater(cross_entropy([0.5, 0.5], [0.9, 0.1]), entropy([0.5, 0.5]))
        self.assertTrue(math.isinf(kl_divergence([1.0, 0.0], [0.0, 1.0])))

    def test_independent_joint_has_zero_information(self):
        self.assertAlmostEqual(mutual_information([[0.25, 0.25], [0.25, 0.25]]), 0.0)

    def test_dependent_joint_and_invalid_distribution(self):
        self.assertGreater(mutual_information([[0.5, 0.0], [0.0, 0.5]]), 0.0)
        with self.assertRaises(ValueError):
            entropy([0.2, 0.2])


if __name__ == "__main__":
    unittest.main()

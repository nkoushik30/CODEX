import math
import unittest

from probability import bayes_posterior, entropy, expectation, variance


class ProbabilityTests(unittest.TestCase):
    def test_bernoulli_moments(self):
        self.assertAlmostEqual(expectation([0, 1], [0.75, 0.25]), 0.25)
        self.assertAlmostEqual(variance([0, 1], [0.75, 0.25]), 0.1875)

    def test_entropy(self):
        self.assertTrue(math.isclose(entropy([0.5, 0.5]), 1.0))
        self.assertEqual(entropy([1.0, 0.0]), 0.0)

    def test_bayes_update(self):
        # Prior prevalence .01, sensitivity .9, false-positive rate .05.
        posterior = bayes_posterior(0.01, 0.9, 0.01 * 0.9 + 0.99 * 0.05)
        self.assertAlmostEqual(posterior, 0.15384615384615385)

    def test_invalid_mass_rejected(self):
        with self.assertRaises(ValueError):
            expectation([1, 2], [0.2, 0.2])


if __name__ == "__main__":
    unittest.main()

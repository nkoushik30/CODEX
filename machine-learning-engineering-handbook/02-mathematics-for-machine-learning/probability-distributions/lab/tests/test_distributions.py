import math
import unittest

from distributions import binomial_pmf, normal_pdf


class DistributionTests(unittest.TestCase):
    def test_binomial_mass(self):
        self.assertAlmostEqual(binomial_pmf(4, 2, 0.5), 0.375)
        self.assertEqual(binomial_pmf(5, 0, 0.0), 1.0)

    def test_binomial_invalid_parameters(self):
        with self.assertRaises(ValueError):
            binomial_pmf(2, 3, 0.5)
        with self.assertRaises(ValueError):
            binomial_pmf(2, 1, float("nan"))

    def test_standard_normal_density(self):
        self.assertTrue(math.isclose(normal_pdf(0.0), 1 / math.sqrt(2 * math.pi)))

    def test_normal_location_scale_and_validation(self):
        self.assertAlmostEqual(normal_pdf(3.0, mean=3.0, standard_deviation=2.0), normal_pdf(0.0) / 2.0)
        with self.assertRaises(ValueError):
            normal_pdf(0.0, standard_deviation=0.0)


if __name__ == "__main__":
    unittest.main()

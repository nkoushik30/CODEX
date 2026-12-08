import unittest

from retry_policy import retry_delay


class RetryPolicyTests(unittest.TestCase):
    def test_exponential_growth_and_cap(self):
        params = {"base_seconds": 1.0, "cap_seconds": 5.0, "jitter_fraction": 1.0}
        self.assertEqual([retry_delay(i, **params) for i in range(5)], [1.0, 2.0, 4.0, 5.0, 5.0])

    def test_jitter_scales_inside_ceiling(self):
        self.assertEqual(retry_delay(2, base_seconds=1, cap_seconds=10, jitter_fraction=0.25), 1.0)
        self.assertEqual(retry_delay(2, base_seconds=1, cap_seconds=10, jitter_fraction=0), 0.0)

    def test_invalid_policy_rejected(self):
        with self.assertRaises(ValueError):
            retry_delay(-1, base_seconds=1, cap_seconds=10, jitter_fraction=0.5)


if __name__ == "__main__":
    unittest.main()

import unittest
from retry import retry_delay

class RetryTests(unittest.TestCase):
    def test_exponential_growth_and_cap(self):
        self.assertLess(retry_delay(1, jitter_fraction=0), retry_delay(2, jitter_fraction=0))
        self.assertLessEqual(retry_delay(20, cap_seconds=8, jitter_fraction=0), 8)
    def test_deterministic_jitter_bounds(self):
        low = retry_delay(2, jitter_fraction=0.25, random_value=0)
        high = retry_delay(2, jitter_fraction=0.25, random_value=1)
        self.assertLess(low, high)
    def test_invalid_config(self):
        with self.assertRaises(ValueError): retry_delay(0)
        with self.assertRaises(ValueError): retry_delay(1, random_value=2)

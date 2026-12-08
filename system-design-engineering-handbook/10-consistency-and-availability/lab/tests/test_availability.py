import unittest
from availability import monthly_error_budget_minutes, series_availability, quorum_intersects

class AvailabilityTests(unittest.TestCase):
    def test_budget(self): self.assertAlmostEqual(monthly_error_budget_minutes(0.999), 43.2)
    def test_independent_series(self): self.assertAlmostEqual(series_availability([0.99, 0.99]), 0.9801)
    def test_quorum_and_invalid_inputs(self):
        self.assertTrue(quorum_intersects(5, 3, 3))
        self.assertFalse(quorum_intersects(5, 2, 2))
        with self.assertRaises(ValueError): monthly_error_budget_minutes(1.1)

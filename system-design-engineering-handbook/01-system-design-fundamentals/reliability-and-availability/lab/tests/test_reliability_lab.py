import unittest
from fractions import Fraction

from reliability_lab import recovery, replica_path, request_budget, time_availability


class ReliabilityChecks(unittest.TestCase):
    def test_request_budget_and_burn(self):
        self.assertEqual(request_budget(eligible=10000, bad=20, target=Fraction(999, 1000)),
                         {"observed": Fraction(499, 500), "max_bad": 10, "remaining_bad": -10,
                          "met": False, "burn": 2})

    def test_small_counts_and_equality(self):
        self.assertEqual(request_budget(eligible=3, bad=1, target=Fraction(2, 3))["met"], True)
        self.assertEqual(request_budget(eligible=3, bad=1, target=Fraction(9, 10))["max_bad"], 0)

    def test_zero_requests_or_zero_budget(self):
        self.assertIsNone(request_budget(eligible=0, bad=0, target=Fraction(999, 1000))["met"])
        self.assertIsNone(request_budget(eligible=1, bad=1, target=Fraction(1))["burn"])

    def test_time_intervals_are_clipped_and_merged(self):
        self.assertEqual(time_availability((10, 100), [(85, 105), (23, 30), (20, 25), (30, 40), (0, 12), (80, 80)]),
                         {"availability": Fraction(53, 90), "downtime": 37, "window": 90,
                          "merged": [(10, 12), (20, 40), (85, 100)]})

    def test_overlap_not_counted_twice(self):
        self.assertEqual(time_availability((0, 1000), [(50, 75), (60, 85)])["availability"], Fraction(193, 200))
        self.assertEqual(time_availability((0, 1000), [(1000, 1150)])["downtime"], 0)

    def test_independence_conditional_on_shared_path(self):
        independent = replica_path(count=2, replica_available_given_shared_up=Fraction(99, 100),
                                   shared_available=Fraction(1))
        shared = replica_path(count=2, replica_available_given_shared_up=Fraction(99, 100),
                              shared_available=Fraction(98, 100))
        self.assertEqual(independent, Fraction(9999, 10000))
        self.assertEqual(shared, Fraction(489951, 500000))
        self.assertLess(shared, Fraction(98, 100))

    def test_recovery_time_and_point_independent(self):
        self.assertEqual(recovery(incident=30, usable=45, restored_state=24, rto=15, rpo=5),
                         {"elapsed": 15, "state_gap": 6, "rto_met": True, "rpo_met": False})
        self.assertEqual(recovery(incident=30, usable=30, restored_state=30, rto=0, rpo=0)["rpo_met"], True)

    def test_invalid_populations_and_timeline(self):
        for action in (lambda: request_budget(eligible=2, bad=3, target=Fraction(1)),
                       lambda: request_budget(eligible=True, bad=0, target=Fraction(1)),
                       lambda: time_availability((0, 2), [(5, 1)]),
                       lambda: replica_path(count=0, replica_available_given_shared_up=Fraction(1),
                                            shared_available=Fraction(1)),
                       lambda: recovery(incident=30, usable=29, restored_state=25, rto=1, rpo=1)):
            with self.subTest(action=action), self.assertRaises(ValueError):
                action()

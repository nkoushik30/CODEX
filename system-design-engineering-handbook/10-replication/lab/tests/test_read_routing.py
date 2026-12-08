import unittest
from read_routing import choose_replica

class ReadRoutingTests(unittest.TestCase):
    def test_selects_freshest_eligible_replica(self):
        self.assertEqual(choose_replica(100, [80, 98, 95], max_lag=5), 98)
    def test_falls_back_when_no_replica_is_fresh_enough(self):
        self.assertIsNone(choose_replica(100, [80, 90], max_lag=3))
    def test_rejects_negative_positions(self):
        with self.assertRaises(ValueError): choose_replica(10, [-1])

import unittest
from fractions import Fraction

from scale_lab import Tick, amdahl, partition_limit, path_limit, scale_out


class ScaleChecks(unittest.TestCase):
    def test_amdahl_limits(self):
        self.assertEqual(amdahl(Fraction(1, 5), 8), Fraction(10, 3))
        self.assertEqual(amdahl(Fraction(0), 8), 8)
        self.assertEqual(amdahl(Fraction(1), 8), 1)
        with self.assertRaises(ValueError):
            amdahl(Fraction(6, 5), 8)

    def test_replica_count_hits_database_ceiling(self):
        self.assertEqual(path_limit(replicas=2, per_replica=55, database_ops=240, ops_per_request=2),
                         {"app": 110, "db": 120, "combined": 110})
        self.assertEqual(path_limit(replicas=6, per_replica=55, database_ops=240, ops_per_request=2),
                         {"app": 330, "db": 120, "combined": 120})

    def test_share_skew_and_unrouted_partition(self):
        self.assertEqual(partition_limit([60, 60, 60], [Fraction(1, 3)] * 3), 180)
        self.assertEqual(partition_limit([60, 60, 60], [Fraction(3, 4), Fraction(1, 8), Fraction(1, 8)]), 80)
        self.assertEqual(partition_limit([5, 60], [Fraction(0), Fraction(1)]), 60)

    def test_reject_bad_routing_model(self):
        with self.assertRaises(ValueError):
            partition_limit([1, 2], [Fraction(1, 3), Fraction(1, 3)])
        with self.assertRaises(ValueError):
            partition_limit([0, 2], [Fraction(0), Fraction(1)])
        with self.assertRaises(ValueError):
            path_limit(replicas=True, per_replica=55, database_ops=240, ops_per_request=2)

    def test_startup_delay_prevents_early_capacity(self):
        trace = scale_out([50, 150, 150, 150, 50, 50], initial=1, per_replica=50, maximum=3,
                          startup_seconds=2, queue_limit=120)
        self.assertEqual(trace[1], Tick(1, 1, 2, 150, 50, 100, 0))
        self.assertEqual(trace[2], Tick(2, 1, 2, 150, 50, 120, 80))
        self.assertEqual(trace[3], Tick(3, 3, 0, 150, 150, 120, 0))
        self.assertEqual(trace[-1].backlog, 0)

    def test_queue_and_arrivals_conservation(self):
        trace = scale_out([10, 110, 51, 3, 40, 0], initial=1, per_replica=25, maximum=2,
                          startup_seconds=1, queue_limit=20)
        self.assertLessEqual(max(tick.backlog for tick in trace), 20)
        self.assertLessEqual(max(tick.ready + tick.starting for tick in trace), 2)
        self.assertEqual(sum(tick.arrivals for tick in trace),
                         sum(tick.completed + tick.shed for tick in trace) + trace[-1].backlog)

    def test_no_queue_and_invalid_inputs(self):
        trace = scale_out([30, 60], initial=1, per_replica=10, maximum=1, startup_seconds=1, queue_limit=0)
        self.assertEqual([step.shed for step in trace], [20, 50])
        with self.assertRaises(ValueError):
            scale_out([1], initial=1, per_replica=1, maximum=1, startup_seconds=0, queue_limit=0)

    def test_late_start_beyond_model_window(self):
        trace = scale_out([90], initial=1, per_replica=30, maximum=3, startup_seconds=5, queue_limit=10)
        self.assertEqual(trace[0], Tick(0, 1, 2, 90, 30, 10, 50))

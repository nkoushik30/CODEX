import unittest
from fractions import Fraction

from performance_lab import Request, fcfs, nearest_rank, profile


class PerformanceChecks(unittest.TestCase):
    def setUp(self):
        self.trace = fcfs([0, 1000, 1000, 6000], [2000, 4000, 2000, 1000], [200, 500, 200, 100])

    def test_response_decomposition_and_fifo(self):
        self.assertEqual([(item.queue, item.processing, item.after_work) for item in self.trace],
                         [(0, 2000, 200), (1000, 4000, 500), (5000, 2000, 200), (2000, 1000, 100)])
        self.assertEqual(sum(item.response for item in self.trace), 18000)

    def test_percentiles_are_nearest_rank(self):
        self.assertEqual(nearest_rank([7200, 2200, 5500, 3100], 50), 3100)
        self.assertEqual(nearest_rank([7200, 2200, 5500, 3100], 95), 7200)
        self.assertEqual(nearest_rank([900], 99), 900)
        with self.assertRaises(ValueError):
            nearest_rank([], 99)
        with self.assertRaises(ValueError):
            nearest_rank([100], True)

    def test_complete_window_and_attribution_units(self):
        stats = profile(self.trace, 0, 10000)
        self.assertEqual(stats["offered_rps"], 400)
        self.assertEqual(stats["finished_rps"], 400)
        self.assertEqual(stats["attributed_qps"], 800)
        self.assertEqual(stats["attributed_tps"], 400)
        self.assertEqual(stats["attributed_payload_bits_per_second"], 3_200_000)
        self.assertEqual(stats["success_p95_us"], 7200)
        self.assertEqual(stats["mean_in_flight"], Fraction(9, 5))
        self.assertEqual(stats["success_rps"] * stats["success_mean_us"] / 1_000_000, stats["mean_in_flight"])

    def test_partial_window_clips_in_flight(self):
        trace = [Request(2, 5, 10, 14), Request(8, 10, 12, 13)]
        stats = profile(trace, 5, 10)
        self.assertEqual(stats["offered_rps"], 200000)
        self.assertEqual(stats["finished_rps"], 0)
        self.assertEqual(stats["mean_in_flight"], Fraction(7, 5))
        self.assertIsNone(stats["success_p99_us"])

    def test_failure_count_not_in_success_latency(self):
        trace = [Request(0, 1, 2, 3), Request(1, 2, 3, 100, outcome="timeout")]
        stats = profile(trace, 0, 101)
        self.assertEqual(stats["failed_completions"], 1)
        self.assertEqual(stats["success_p99_us"], 3)
        self.assertGreater(stats["finished_rps"], stats["success_rps"])

    def test_half_open_window(self):
        trace = [Request(0, 0, 0, 10), Request(10, 10, 10, 10)]
        self.assertEqual(profile(trace, 0, 10)["finished_rps"], 0)
        self.assertEqual(profile(trace, 10, 11)["finished_rps"], 2_000_000)

    def test_validation_rejects_invalid_shapes(self):
        for action in (lambda: Request(3, 2, 3, 4), lambda: Request(0, 1, 2, 3, outcome="unknown"),
                       lambda: profile([], 1, 1), lambda: fcfs([0, 1], [1], [0]),
                       lambda: fcfs([1, 0], [1, 1], [0, 0]), lambda: Request(True, 2, 3, 4)):
            with self.subTest(action=action), self.assertRaises(ValueError):
                action()

    def test_empty_window_has_no_latency_evidence(self):
        stats = profile([], 0, 10)
        self.assertEqual(stats["mean_in_flight"], 0)
        self.assertEqual(stats["success_rps"], 0)
        self.assertIsNone(stats["success_mean_us"])

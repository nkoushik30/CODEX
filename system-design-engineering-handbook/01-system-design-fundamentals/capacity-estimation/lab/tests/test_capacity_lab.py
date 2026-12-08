from fractions import Fraction
import unittest

from capacity_lab import capacity_units, demo, retention, usage


class CapacityTests(unittest.TestCase):
    def test_demo_traffic(self):
        traffic = demo()["traffic"]
        self.assertEqual(traffic["sessions_per_day"], 72_000)
        self.assertEqual(traffic["requests_per_day"], 864_000)
        self.assertEqual(traffic["average_concurrent_sessions"], 300)
        self.assertEqual(traffic["average_rps"], 10)
        self.assertEqual(traffic["peak_read_rps"], 40)
        self.assertEqual(traffic["peak_write_rps"], 10)

    def test_demo_storage(self):
        self.assertEqual(demo()["storage"], {
            "records": 5_184_000, "logical_bytes": 5_184_000_000, "indexed_replica_bytes": 19_440_000_000,
        })

    def test_demo_network_and_cache(self):
        expected = demo()
        self.assertEqual(expected["network"]["peak_ingress_bytes_per_second"], 25_000)
        self.assertEqual(expected["network"]["peak_egress_bytes_per_second"], 100_000)
        self.assertEqual(expected["cache"], {"bytes_before_headroom": 38_400_000, "origin_peak_rps": 20})

    def test_compute_and_connection_envelope(self):
        expected = demo()
        self.assertEqual(expected["compute"], {
            "forecast_origin_peak_rps": Fraction(144, 5),
            "usable_units": 4,
            "configured_units_for_one_unavailable": 5,
        })
        self.assertEqual(expected["connections"], {
            "modeled_mean_in_use_at_projected_peak": Fraction(288, 125),
            "max_configured_pools": 15,
        })

    def test_zero_traffic(self):
        result = usage(mau=0, dau=0, sessions_per_user=4, session_seconds=360,
                       requests_per_session=12, peak_multiplier=Fraction(2), read_share=Fraction(1))
        self.assertEqual(result["peak_rps"], 0)
        self.assertEqual(result["average_concurrent_sessions"], 0)

    def test_invalid_active_user_relationship(self):
        with self.assertRaises(ValueError):
            usage(mau=5, dau=6, sessions_per_user=1, session_seconds=360,
                  requests_per_session=1, peak_multiplier=Fraction(1), read_share=Fraction(1))

    def test_capacity_rounds_up_and_preserves_spare(self):
        self.assertEqual(capacity_units(demand=Fraction(11), reference_rate_per_unit=Fraction(10),
                                       target_utilization=Fraction(1, 2), unavailable_units=1), 4)
        with self.assertRaises(ValueError):
            capacity_units(demand=Fraction(1), reference_rate_per_unit=Fraction(0),
                           target_utilization=Fraction(1, 2))

    def test_retention_rounds_modeled_fraction_up(self):
        result = retention(append_per_second=Fraction(1, 86_400), bytes_per_append=1, days=1,
                           index_fraction=Fraction(1, 8), copies=3)
        self.assertEqual(result["indexed_replica_bytes"], 4)

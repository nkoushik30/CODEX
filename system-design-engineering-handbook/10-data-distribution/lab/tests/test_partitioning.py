import unittest
from partitioning import hash_partition, movement_plan, place_replicas, range_partition


class PartitioningTests(unittest.TestCase):
    def test_hash_partition_is_stable_and_bounded(self):
        self.assertEqual(hash_partition("acct-8", 17), hash_partition("acct-8", 17))
        self.assertTrue(0 <= hash_partition("acct-8", 17) < 17)

    def test_range_upper_bound_is_exclusive(self):
        self.assertEqual(range_partition(9, (10, 20)), 0)
        self.assertEqual(range_partition(10, (10, 20)), 1)
        self.assertEqual(range_partition(21, (10, 20)), 2)

    def test_range_bounds_must_increase(self):
        with self.assertRaises(ValueError):
            range_partition(4, (10, 10))

    def test_move_plan_only_contains_changed_owners(self):
        moves = movement_plan([str(i) for i in range(500)], ["a", "b"], ["a", "b", "c"])
        self.assertGreater(len(moves), 0)
        self.assertTrue(all(old != new for _, old, new in moves))
        self.assertTrue(all(new == "c" for _, old, new in moves if old not in ("a", "b", "c")))

    def test_replica_placement_spreads_domains(self):
        placed = place_replicas("p-1", {"zone-a": ["a1", "a2"], "zone-b": ["b1"], "zone-c": ["c1"]}, 3)
        self.assertEqual(len({domain for domain, _ in placed}), 3)

    def test_replica_placement_rejects_insufficient_domains(self):
        with self.assertRaises(ValueError):
            place_replicas("p-1", {"zone-a": ["a1"]}, 2)

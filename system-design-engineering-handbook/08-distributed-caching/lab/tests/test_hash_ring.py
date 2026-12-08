import unittest
from hash_ring import HashRing


class HashRingTests(unittest.TestCase):
    def test_deterministic_and_bounded(self):
        ring=HashRing(["a","b","c"])
        self.assertEqual(ring.node_for("key"),ring.node_for("key")); self.assertIn(ring.node_for("key"),{"a","b","c"})
    def test_invalid_configuration(self):
        with self.assertRaises(ValueError): HashRing([])
        with self.assertRaises(ValueError): HashRing(["a"],0)
    def test_add_node_remaps_subset(self):
        old=HashRing(["a","b","c"]); new=HashRing(["a","b","c","d"])
        changed=sum(old.node_for(f"k{i}")!=new.node_for(f"k{i}") for i in range(500))
        self.assertGreater(changed,0); self.assertLess(changed,300)


if __name__ == "__main__": unittest.main()

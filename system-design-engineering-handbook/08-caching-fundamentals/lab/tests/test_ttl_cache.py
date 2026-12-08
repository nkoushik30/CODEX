import unittest
from ttl_cache import TtlCache


class Clock:
    now=0
    def __call__(self): return self.now


class CacheTests(unittest.TestCase):
    def setUp(self): self.clock=Clock(); self.cache=TtlCache(self.clock)
    def test_value_and_expiry_boundary(self):
        self.cache.put("k","v",2); self.clock.now=1.99; self.assertEqual(self.cache.get("k"),"v")
        self.clock.now=2; self.assertIsNone(self.cache.get("k"))
    def test_missing_and_invalid_ttl(self):
        self.assertIsNone(self.cache.get("missing"))
        with self.assertRaises(ValueError): self.cache.put("k","v",0)
    def test_overwrite(self):
        self.cache.put("k","old",10); self.cache.put("k","new",5); self.assertEqual(self.cache.get("k"),"new")


if __name__ == "__main__": unittest.main()

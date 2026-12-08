import unittest
from cache_aside import CacheAside


class CacheAsideTests(unittest.TestCase):
    def test_hit_and_miss_counts(self):
        calls=[]; cache=CacheAside(lambda key: calls.append(key) or key.upper())
        self.assertEqual(cache.get("a"),"A"); self.assertEqual(cache.get("a"),"A")
        self.assertEqual((cache.hits,cache.misses,len(calls)),(1,1,1))

    def test_invalidation_reloads(self):
        value={"n":1}; cache=CacheAside(lambda key:value["n"])
        self.assertEqual(cache.get("k"),1); value["n"]=2; cache.invalidate("k"); self.assertEqual(cache.get("k"),2)

    def test_missing_value_cacheable(self):
        cache=CacheAside(lambda key:None); self.assertIsNone(cache.get("x")); self.assertIsNone(cache.get("x")); self.assertEqual(cache.misses,1)


if __name__ == "__main__": unittest.main()

import unittest
from architecture_metrics import shard_counts,cache_freshness
class PatternTests(unittest.TestCase):
    def test_shards(self): self.assertEqual(shard_counts([0,1,2],lambda x:x%2,2),[2,1])
    def test_cache(self): self.assertEqual(cache_freshness(30,10),{'fresh_for':30,'stale_limit':10})
    def test_invalid_shard(self):
        with self.assertRaises(ValueError): shard_counts([1],lambda _:2,2)
if __name__=='__main__': unittest.main()

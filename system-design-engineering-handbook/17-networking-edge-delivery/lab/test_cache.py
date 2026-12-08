import unittest
from cache import validate_cache_policy
class CacheTests(unittest.TestCase):
 def setUp(self): self.p=dict(origin_private=True,tenant_keyed=True,ttl_seconds=60,tls=True)
 def test_valid(self): self.assertTrue(validate_cache_policy(self.p))
 def test_missing(self):
  with self.assertRaises(ValueError): validate_cache_policy({'ttl_seconds':1})
 def test_cross_tenant(self):
  self.p['tenant_keyed']=False
  with self.assertRaises(ValueError): validate_cache_policy(self.p)
if __name__=='__main__': unittest.main()

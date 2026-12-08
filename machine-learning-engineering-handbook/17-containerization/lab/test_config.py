import unittest
from config import validate_runtime
class ConfigTests(unittest.TestCase):
 def setUp(self): self.c=dict(digest='sha256:abc',nonroot_uid=10001,read_only_root=True,memory_limit=1000,runtime_identity='svc')
 def test_valid(self): self.assertTrue(validate_runtime(self.c))
 def test_missing(self):
  with self.assertRaises(ValueError): validate_runtime({'digest':'sha256:x'})
 def test_root(self):
  self.c['nonroot_uid']=0
  with self.assertRaises(ValueError): validate_runtime(self.c)
if __name__=='__main__': unittest.main()

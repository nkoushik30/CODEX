import unittest
from policy import validate_baseline
class PolicyTests(unittest.TestCase):
 def setUp(self): self.c=dict(owner='team',runtime_identity='svc',non_root=True,egress_policy='allowlist',image_digest='sha256:abc',audit_enabled=True)
 def test_valid(self): self.assertTrue(validate_baseline(self.c))
 def test_missing(self):
  with self.assertRaises(ValueError): validate_baseline({'owner':'team'})
 def test_root(self):
  self.c['non_root']=False
  with self.assertRaises(ValueError): validate_baseline(self.c)
if __name__=='__main__': unittest.main()

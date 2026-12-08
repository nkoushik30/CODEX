import unittest
from readiness import validate_project
class ReadinessTests(unittest.TestCase):
 def setUp(self): self.p={k:k for k in ('owner','data_contract','evaluation','security_review','rollout','monitoring','rollback','limitations')}
 def test_complete(self): self.assertTrue(validate_project(self.p))
 def test_missing(self):
  with self.assertRaises(ValueError): validate_project({'owner':'x'})
 def test_blank(self):
  self.p['rollback']=''
  with self.assertRaises(ValueError): validate_project(self.p)
if __name__=='__main__': unittest.main()

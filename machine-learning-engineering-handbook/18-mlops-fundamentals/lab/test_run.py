import unittest
from run import validate_run
class RunTests(unittest.TestCase):
 def setUp(self): self.m=dict(source='git',data_version='d1',config_hash='c1',environment='e1',artifact_digest='sha256:x',evaluation='ev1')
 def test_complete(self): self.assertTrue(validate_run(self.m))
 def test_missing(self):
  with self.assertRaises(ValueError): validate_run({'source':'git'})
 def test_digest(self):
  self.m['artifact_digest']='x'
  with self.assertRaises(ValueError): validate_run(self.m)
if __name__=='__main__': unittest.main()

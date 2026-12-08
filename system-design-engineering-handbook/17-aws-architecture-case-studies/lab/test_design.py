import unittest
from design import validate_design
class DesignTests(unittest.TestCase):
 def setUp(self): self.d=dict(workload='web',trust_boundary='edge',data_store='s3',failure_mode='region',recovery_target='4h',cost_driver='egress',owner='team')
 def test_complete(self): self.assertTrue(validate_design(self.d))
 def test_missing(self):
  with self.assertRaises(ValueError): validate_design({'workload':'web'})
 def test_blank(self):
  self.d['owner']=''
  with self.assertRaises(ValueError): validate_design(self.d)
if __name__=='__main__': unittest.main()

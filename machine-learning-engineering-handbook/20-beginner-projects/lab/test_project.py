import unittest
from project import validate_project
class ProjectTests(unittest.TestCase):
 def setUp(self): self.p={k:k for k in ('objective','data_license','split','baseline','metric','limitations','evidence_tier')}; self.p['evidence_tier']='prototype'
 def test_valid(self): self.assertTrue(validate_project(self.p))
 def test_missing(self):
  with self.assertRaises(ValueError): validate_project({'objective':'x'})
 def test_tier(self):
  self.p['evidence_tier']='productionish'
  with self.assertRaises(ValueError): validate_project(self.p)
if __name__=='__main__': unittest.main()

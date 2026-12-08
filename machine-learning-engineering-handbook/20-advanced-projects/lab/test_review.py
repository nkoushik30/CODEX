import unittest
from review import validate_advanced_review
class AdvancedTests(unittest.TestCase):
 def setUp(self): self.r={k:k for k in ('versions','evaluation','subgroups','threat_model','incident_plan','capacity','rollback','residual_risk','owner')}; self.r['evaluation']='offline'
 def test_valid(self): self.assertTrue(validate_advanced_review(self.r))
 def test_missing(self):
  with self.assertRaises(ValueError): validate_advanced_review({'owner':'x'})
 def test_label(self):
  self.r['evaluation']='real'
  with self.assertRaises(ValueError): validate_advanced_review(self.r)
if __name__=='__main__': unittest.main()

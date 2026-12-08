import unittest
from case import validate_case
class CaseTests(unittest.TestCase):
 def setUp(self): self.c={k:k for k in ('product_decision','label_timing','baseline','offline_eval','online_eval','data_flow','privacy','failure_mode','owner','evidence_level')}; self.c['evidence_level']='design'
 def test_valid(self): self.assertTrue(validate_case(self.c))
 def test_missing(self):
  with self.assertRaises(ValueError): validate_case({'product_decision':'x'})
 def test_evidence(self):
  self.c['evidence_level']='imagined'
  with self.assertRaises(ValueError): validate_case(self.c)
if __name__=='__main__': unittest.main()

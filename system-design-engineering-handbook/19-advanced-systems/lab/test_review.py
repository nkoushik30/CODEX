import unittest
from review import validate_review
class ReviewTests(unittest.TestCase):
 def setUp(self): self.r={k:k for k in ('invariant','partition_behavior','failure_mode','recovery','security','slo','owner')}
 def test_complete(self): self.assertTrue(validate_review(self.r))
 def test_missing(self):
  with self.assertRaises(ValueError): validate_review({'invariant':'x'})
 def test_blank(self):
  self.r['recovery']=''
  with self.assertRaises(ValueError): validate_review(self.r)
if __name__=='__main__': unittest.main()

import unittest
from template import validate_hld
class HLDTests(unittest.TestCase):
 def setUp(self): self.h={k:k for k in ('requirements','estimates','api_data','architecture','workflow','scaling','reliability','security','operations','cost_tradeoffs','validation')}
 def test_complete(self): self.assertTrue(validate_hld(self.h))
 def test_missing(self):
  with self.assertRaises(ValueError): validate_hld({'architecture':'x'})
 def test_blank(self):
  self.h['security']=''
  with self.assertRaises(ValueError): validate_hld(self.h)
if __name__=='__main__': unittest.main()

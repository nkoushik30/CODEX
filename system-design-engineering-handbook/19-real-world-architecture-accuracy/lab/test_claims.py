import unittest
from claims import validate_claim
class ClaimTests(unittest.TestCase):
 def setUp(self): self.c=dict(claim='service behavior',source_url='https://example.com',accessed='2026-12-08',scope='region',evidence_type='documented',owner='team')
 def test_valid(self): self.assertTrue(validate_claim(self.c))
 def test_missing(self):
  with self.assertRaises(ValueError): validate_claim({'claim':'x'})
 def test_type(self):
  self.c['evidence_type']='guess'
  with self.assertRaises(ValueError): validate_claim(self.c)
if __name__=='__main__': unittest.main()

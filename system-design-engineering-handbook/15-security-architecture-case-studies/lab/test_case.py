import unittest
from case import validate_case
class CaseTests(unittest.TestCase):
 def setUp(self): self.c=dict(asset='tenant data',boundary='API',threat='IDOR',control='object auth',test='cross-tenant denied',owner='team',residual_risk='cache')
 def test_complete(self): self.assertTrue(validate_case(self.c))
 def test_missing(self):
  with self.assertRaises(ValueError): validate_case({'asset':'x'})
 def test_blank(self):
  self.c['owner']=' '
  with self.assertRaises(ValueError): validate_case(self.c)
if __name__=='__main__': unittest.main()

import unittest
from token_claims import validate_claims
class TokenTests(unittest.TestCase):
 def setUp(self): self.c={'iss':'idp','aud':['api'],'exp':200,'scope':'read write'}
 def test_valid(self): self.assertTrue(validate_claims(self.c,'idp','api',100,['read']))
 def test_wrong_audience(self):
  with self.assertRaises(ValueError): validate_claims(self.c,'idp','other',100)
 def test_expired(self):
  with self.assertRaises(ValueError): validate_claims(self.c,'idp','api',200)
if __name__=='__main__': unittest.main()

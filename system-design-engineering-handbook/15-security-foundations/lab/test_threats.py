import unittest
from threats import validate_register
class ThreatTests(unittest.TestCase):
 def test_valid(self): self.assertTrue(validate_register([{'category':'spoofing','asset':'admin','mitigation':'MFA','owner':'platform'}]))
 def test_missing(self):
  with self.assertRaises(ValueError): validate_register([{'category':'spoofing'}])
 def test_invalid_category(self):
  with self.assertRaises(ValueError): validate_register([{'category':'other','asset':'a','mitigation':'m','owner':'o'}])
if __name__=='__main__': unittest.main()

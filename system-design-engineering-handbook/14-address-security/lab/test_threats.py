import unittest
from threats import validate_register
class ThreatTests(unittest.TestCase):
    def test_complete(self): self.assertTrue(validate_register([{'asset':'account','threat':'takeover','impact':'high','control':'MFA','verification':'test','owner':'team'}]))
    def test_missing(self):
        with self.assertRaises(ValueError): validate_register([{'asset':'db'}])
    def test_empty(self):
        with self.assertRaises(ValueError): validate_register([])
if __name__=='__main__': unittest.main()

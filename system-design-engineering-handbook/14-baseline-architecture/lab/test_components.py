import unittest
from components import validate_components
class ComponentTests(unittest.TestCase):
    def test_complete(self): self.assertTrue(validate_components({'api':{'role':'serve','owner':'team','state':'none','failure':'timeout'}}))
    def test_missing(self):
        with self.assertRaises(ValueError): validate_components({'db':{'role':'store'}})
if __name__=='__main__': unittest.main()

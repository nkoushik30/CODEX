import unittest
from canary import should_abort
class CanaryTests(unittest.TestCase):
    def test_threshold(self): self.assertTrue(should_abort(.03,100, .02,200))
    def test_healthy(self): self.assertFalse(should_abort(.01,100,.02,200))
    def test_bad(self):
        with self.assertRaises(ValueError): should_abort(2,10,.1,100)
if __name__=='__main__': unittest.main()

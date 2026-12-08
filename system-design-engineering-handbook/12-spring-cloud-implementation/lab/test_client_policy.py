import unittest
from client_policy import validate_policy
class ClientTests(unittest.TestCase):
    def test_valid_budget(self): self.assertTrue(validate_policy(50,100,2,300))
    def test_over_budget(self):
        with self.assertRaises(ValueError): validate_policy(50,150,2,300)
    def test_invalid(self):
        with self.assertRaises(ValueError): validate_policy(0,50,1,100)
if __name__=='__main__': unittest.main()

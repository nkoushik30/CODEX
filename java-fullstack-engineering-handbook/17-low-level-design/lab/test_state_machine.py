import unittest
from state_machine import transition
class StateTests(unittest.TestCase):
    def test_valid(self): self.assertEqual(transition('available','reserve'),'reserved')
    def test_invalid(self):
        with self.assertRaises(ValueError): transition('checked_out','reserve')
if __name__=='__main__': unittest.main()

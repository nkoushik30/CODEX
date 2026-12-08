import unittest
from bloom import Bloom
class BloomTests(unittest.TestCase):
    def test_inserted_present(self):
        b=Bloom(128,3); b.add('order-1'); b.add('order-2'); self.assertTrue(b.maybe_contains('order-1'))
    def test_empty_absent(self): self.assertFalse(Bloom(128,3).maybe_contains('x'))
    def test_invalid(self):
        with self.assertRaises(ValueError): Bloom(0,2)
if __name__=='__main__': unittest.main()

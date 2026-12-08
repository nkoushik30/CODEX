import unittest
from booking import overlaps,can_book
class BookingTests(unittest.TestCase):
    def test_overlap(self): self.assertTrue(overlaps(1,3,2,4)); self.assertFalse(overlaps(1,2,2,3))
    def test_available(self): self.assertFalse(can_book([(1,3)],2,4))
    def test_invalid(self):
        with self.assertRaises(ValueError): overlaps(2,1,3,4)
if __name__=='__main__': unittest.main()

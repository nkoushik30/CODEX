import unittest
from sequence_metrics import masked_accuracy,pad
class SequenceTests(unittest.TestCase):
    def test_mask(self): self.assertEqual(masked_accuracy([1,2,0],[1,3,9],[1,1,0]),.5)
    def test_pad(self): self.assertEqual(pad([4,5],4),[4,5,0,0])
    def test_empty_mask(self):
        with self.assertRaises(ValueError): masked_accuracy([1],[1],[0])
if __name__=='__main__': unittest.main()

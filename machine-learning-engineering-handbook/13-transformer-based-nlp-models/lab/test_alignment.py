import unittest
from alignment import align_word_labels,apply_attention_mask
class AlignTests(unittest.TestCase):
    def test_subword(self): self.assertEqual(align_word_labels([None,0,0,1],[2,3]),[-100,2,-100,3])
    def test_masked_loss(self): self.assertEqual(apply_attention_mask([1,3,100],[1,1,0]),2)
    def test_bad_index(self):
        with self.assertRaises(ValueError): align_word_labels([2],[1])
if __name__=='__main__': unittest.main()

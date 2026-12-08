import unittest
from splits import validate_group_split,clip_duration
class SplitTests(unittest.TestCase):
    def test_group_disjoint(self): self.assertTrue(validate_group_split({'train':['a'],'test':['b']}))
    def test_leakage(self):
        with self.assertRaises(ValueError): validate_group_split({'train':['seq1'],'test':['seq1']})
    def test_video_duration(self): self.assertEqual(clip_duration(60,30),2)
if __name__=='__main__': unittest.main()

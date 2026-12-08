import unittest
from attention import attention
class AttentionTests(unittest.TestCase):
    def test_mask(self):
        w,out=attention([1,0],[[1,0],[0,1]],[[2,0],[0,9]],[True,False]); self.assertEqual(w,[1,0]); self.assertEqual(out,[2,0])
    def test_weights_sum(self):
        w,_=attention([1,0],[[1,0],[0,1]],[[1],[3]]); self.assertAlmostEqual(sum(w),1)
    def test_empty_mask(self):
        with self.assertRaises(ValueError): attention([1],[[1]],[[1]],[False])
if __name__=='__main__': unittest.main()

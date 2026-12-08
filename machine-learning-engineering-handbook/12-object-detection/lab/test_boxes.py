import unittest
from boxes import iou,greedy_nms
class BoxTests(unittest.TestCase):
    def test_iou(self): self.assertAlmostEqual(iou((0,0,2,2),(1,1,3,3)),1/7)
    def test_nms_stable_and_threshold(self): self.assertEqual(greedy_nms([(0,0,2,2),(0,0,2,2),(4,4,5,5)],[.9,.8,.7],.5),[0,2])
    def test_bad_box(self):
        with self.assertRaises(ValueError): iou((2,0,1,1),(0,0,1,1))
if __name__=='__main__': unittest.main()

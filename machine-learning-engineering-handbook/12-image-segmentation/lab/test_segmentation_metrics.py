import unittest
from segmentation_metrics import per_class_scores
class SegmentationTests(unittest.TestCase):
    def test_per_class_overlap(self):
        r=per_class_scores([0,1,1,0],[0,1,0,0],[0,1]); self.assertAlmostEqual(r[1]['iou'],.5); self.assertAlmostEqual(r[1]['dice'],2/3)
    def test_absent_class_policy(self): self.assertIsNone(per_class_scores([0],[0],[1])[1]['iou'])
    def test_bad_lengths(self):
        with self.assertRaises(ValueError): per_class_scores([0],[0,1],[0])
if __name__=='__main__': unittest.main()

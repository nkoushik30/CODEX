import unittest
import numpy as np
from image_ops import validate_rgb, center_crop_scale

class ImageOpsTests(unittest.TestCase):
    def test_center_crop_and_scale(self):
        image = np.full((5,7,3), 255, dtype=np.uint8)
        result = center_crop_scale(image, 3, 3)
        self.assertEqual(result.shape, (3,3,3))
        self.assertEqual(result.dtype, np.float32)
        self.assertTrue(np.all(result == 1.0))
    def test_rejects_wrong_layout_or_dtype(self):
        with self.assertRaises(ValueError): validate_rgb(np.zeros((4,4), dtype=np.uint8))
        with self.assertRaises(ValueError): validate_rgb(np.zeros((4,4,3), dtype=np.float32))
    def test_rejects_oversized_crop(self):
        with self.assertRaises(ValueError): center_crop_scale(np.zeros((2,2,3), dtype=np.uint8), 3, 1)

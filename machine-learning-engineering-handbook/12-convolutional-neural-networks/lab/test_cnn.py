"""Run with `python -m unittest test_cnn.py` after installing PyTorch."""
import unittest
import torch
from cnn import SmallCNN

class CNNTests(unittest.TestCase):
    def test_output_shape_and_input_contract(self):
        model = SmallCNN(classes=4)
        self.assertEqual(model(torch.randn(2,3,32,32)).shape, (2,4))
        with self.assertRaises(ValueError): model(torch.randn(2,32,32,3))

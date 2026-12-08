"""Run with PyTorch and torchvision installed."""
import unittest
import torch
from model_zoo import build_backbone

class ModelZooTests(unittest.TestCase):
    def test_output_shape(self):
        model = build_backbone('resnet18', classes=5)
        self.assertEqual(model(torch.randn(2,3,64,64)).shape, (2,5))
    def test_rejects_unknown_model(self):
        with self.assertRaises(ValueError): build_backbone('unknown', classes=3)

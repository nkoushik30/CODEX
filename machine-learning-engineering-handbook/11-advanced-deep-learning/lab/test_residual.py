"""Run with `python -m unittest test_residual.py` after installing PyTorch."""
import unittest
import torch
from residual import ResidualBlock

class ResidualBlockTests(unittest.TestCase):
    def test_shape_and_gradient(self):
        layer = ResidualBlock(8)
        x = torch.randn(4, 8, requires_grad=True)
        layer(x).sum().backward()
        self.assertEqual(x.grad.shape, x.shape)
        self.assertTrue(torch.isfinite(x.grad).all())
    def test_eval_disables_dropout_behavior(self):
        layer = ResidualBlock(8, dropout=0.5).eval()
        x = torch.ones(2,8)
        self.assertTrue(torch.equal(layer(x), layer(x)))

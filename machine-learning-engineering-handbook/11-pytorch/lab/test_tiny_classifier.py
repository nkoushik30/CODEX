"""Run with `python -m unittest test_tiny_classifier.py` after installing PyTorch."""
import unittest
import torch
from tiny_classifier import TinyClassifier, train_step

class TinyClassifierTests(unittest.TestCase):
    def test_training_step_returns_finite_loss(self):
        model = TinyClassifier(4)
        optimizer = torch.optim.SGD(model.parameters(), lr=0.05)
        loss = train_step(model, torch.randn(6, 4), torch.tensor([0,1,0,1,0,1]), optimizer)
        self.assertTrue(torch.isfinite(torch.tensor(loss)))
    def test_evaluation_mode_is_explicit(self):
        model = TinyClassifier(4)
        model.eval()
        with torch.inference_mode():
            self.assertEqual(model(torch.zeros(2, 4)).shape, (2,))

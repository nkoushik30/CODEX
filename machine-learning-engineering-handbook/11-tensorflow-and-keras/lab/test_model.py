"""Run with `python -m unittest test_model.py` after installing TensorFlow."""
import unittest
import tensorflow as tf
from model import build_classifier

class KerasModelTests(unittest.TestCase):
    def test_shapes_and_one_training_batch(self):
        model = build_classifier(4)
        self.assertEqual(model(tf.zeros((3,4))).shape, (3,1))
        history = model.fit(tf.ones((6,4)), tf.constant([[0.],[1.],[0.],[1.],[0.],[1.]]), epochs=1, verbose=0)
        self.assertTrue(float(history.history['loss'][0]) >= 0)

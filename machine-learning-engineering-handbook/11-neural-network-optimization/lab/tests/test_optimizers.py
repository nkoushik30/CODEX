import unittest
import numpy as np
from optimizers import MomentumSGD

class OptimizerTests(unittest.TestCase):
    def test_first_and_second_momentum_steps(self):
        opt = MomentumSGD(0.1, momentum=0.5)
        np.testing.assert_allclose(opt.step([1.0], [2.0]), [0.8])
        np.testing.assert_allclose(opt.step([0.8], [2.0]), [0.5])
    def test_shape_and_parameter_validation(self):
        with self.assertRaises(ValueError): MomentumSGD(0)
        with self.assertRaises(ValueError): MomentumSGD(0.1).step([1], [1,2])

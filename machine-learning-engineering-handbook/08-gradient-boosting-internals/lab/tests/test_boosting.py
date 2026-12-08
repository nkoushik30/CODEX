import unittest
import numpy as np
from boosting import model


class BoostingTests(unittest.TestCase):
    def test_fits_nonlinear_signal(self):
        x=np.linspace(-3,3,120).reshape(-1,1); y=np.sin(x[:,0])
        m=model(max_iter=100).fit(x[:90],y[:90]); pred=m.predict(x[90:])
        self.assertEqual(pred.shape,(30,)); self.assertLess(float(np.mean((pred-y[90:])**2)),0.2)

    def test_invalid_configuration(self):
        with self.assertRaises(ValueError): model(learning_rate=0)


if __name__ == "__main__": unittest.main()

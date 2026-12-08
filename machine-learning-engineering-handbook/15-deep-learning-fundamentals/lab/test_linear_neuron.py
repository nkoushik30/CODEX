import unittest
from linear_neuron import loss_and_grad,step
class GradientTests(unittest.TestCase):
    def test_gradient_and_step(self):
        loss,dw,db=loss_and_grad([1,2],[2,4],0,0); self.assertEqual((loss,dw,db),(10,-10,-6))
        _,w,b=step([1,2],[2,4],0,0,.1); self.assertLess(loss_and_grad([1,2],[2,4],w,b)[0],loss)
    def test_invalid(self):
        with self.assertRaises(ValueError): loss_and_grad([1],[1,2],0,0)
if __name__=='__main__': unittest.main()

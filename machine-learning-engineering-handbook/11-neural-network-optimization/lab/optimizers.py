import numpy as np

class MomentumSGD:
    def __init__(self, learning_rate, momentum=0.0):
        if learning_rate <= 0 or not 0 <= momentum < 1: raise ValueError('invalid optimizer parameters')
        self.learning_rate, self.momentum, self.velocity = learning_rate, momentum, None

    def step(self, parameters, gradients):
        p, g = np.asarray(parameters, dtype=float), np.asarray(gradients, dtype=float)
        if p.shape != g.shape or not np.isfinite(p).all() or not np.isfinite(g).all():
            raise ValueError('finite parameters and matching gradients required')
        if self.velocity is None: self.velocity = np.zeros_like(p)
        self.velocity = self.momentum*self.velocity + g
        return p - self.learning_rate*self.velocity

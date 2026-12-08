import math


def sigmoid(z):
    if z >= 0:
        return 1 / (1 + math.exp(-z))
    exp_z = math.exp(z)
    return exp_z / (1 + exp_z)


def loss_and_gradients(weights, bias, features, label):
    if len(weights) != len(features) or label not in (0, 1):
        raise ValueError('weight/feature sizes must match and label must be binary')
    z = sum(w*x for w, x in zip(weights, features)) + bias
    probability = sigmoid(z)
    eps = 1e-12
    loss = -(label*math.log(max(probability, eps)) + (1-label)*math.log(max(1-probability, eps)))
    error = probability - label
    return loss, [error*x for x in features], error

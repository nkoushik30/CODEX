"""Tiny NumPy tanh network with analytic backprop and validation early stopping."""
from dataclasses import dataclass
import numpy as np


@dataclass(frozen=True)
class TrainingResult:
    weights: tuple[np.ndarray, np.ndarray, np.ndarray, np.ndarray]
    best_epoch: int
    train_loss: float
    validation_loss: float


def _sigmoid(values):
    values = np.clip(values, -40.0, 40.0)
    return 1.0 / (1.0 + np.exp(-values))


def forward(inputs, weights):
    x = np.asarray(inputs, dtype=np.float64)
    if x.ndim != 2 or x.shape[1] != weights[0].shape[0]:
        raise ValueError("input feature dimension does not match network")
    w1, b1, w2, b2 = weights
    hidden = np.tanh(x @ w1 + b1)
    output = _sigmoid(hidden @ w2 + b2)
    return hidden, output


def binary_cross_entropy(inputs, targets, weights):
    y = np.asarray(targets, dtype=np.float64).reshape(-1, 1)
    _, predicted = forward(inputs, weights)
    if y.shape != predicted.shape or np.any((y < 0) | (y > 1)):
        raise ValueError("targets must be one binary label per row")
    p = np.clip(predicted, 1e-12, 1 - 1e-12)
    return float(-np.mean(y * np.log(p) + (1 - y) * np.log1p(-p)))


def loss_and_gradients(inputs, targets, weights):
    x = np.asarray(inputs, dtype=np.float64)
    y = np.asarray(targets, dtype=np.float64).reshape(-1, 1)
    hidden, predicted = forward(x, weights)
    if y.shape != predicted.shape or np.any((y < 0) | (y > 1)):
        raise ValueError("targets must be one binary label per row")
    w1, _b1, w2, _b2 = weights
    d2 = (predicted - y) / len(x)
    grad_w2 = hidden.T @ d2
    grad_b2 = np.sum(d2, axis=0, keepdims=True)
    d1 = (d2 @ w2.T) * (1.0 - hidden**2)
    grad_w1 = x.T @ d1
    grad_b1 = np.sum(d1, axis=0, keepdims=True)
    return binary_cross_entropy(x, y, weights), (grad_w1, grad_b1, grad_w2, grad_b2)


def train_xor(*, seed=7, epochs=2500, patience=250, rate=0.03):
    if epochs < 1 or patience < 1 or rate <= 0:
        raise ValueError("epochs, patience and rate must be positive")
    rng = np.random.default_rng(seed)
    corners = np.array([[0, 0], [0, 1], [1, 0], [1, 1]], dtype=np.float64)
    labels = np.array([0, 1, 1, 0], dtype=np.float64)
    train_x = np.repeat(corners, 64, axis=0) + rng.normal(0, 0.04, (256, 2))
    train_y = np.repeat(labels, 64)
    valid_x = np.repeat(corners, 32, axis=0) + rng.normal(0, 0.04, (128, 2))
    valid_y = np.repeat(labels, 32)
    weights = [rng.normal(0, 0.5, (2, 6)), np.zeros((1, 6)), rng.normal(0, 0.5, (6, 1)), np.zeros((1, 1))]
    first = [np.zeros_like(value) for value in weights]
    second = [np.zeros_like(value) for value in weights]
    best = [value.copy() for value in weights]
    best_loss, best_epoch, stale = float("inf"), 0, 0
    beta1, beta2, epsilon = 0.9, 0.999, 1e-8
    for epoch in range(1, epochs + 1):
        _, gradients = loss_and_gradients(train_x, train_y, weights)
        for i, gradient in enumerate(gradients):
            first[i] = beta1 * first[i] + (1 - beta1) * gradient
            second[i] = beta2 * second[i] + (1 - beta2) * gradient**2
            m_hat = first[i] / (1 - beta1**epoch)
            v_hat = second[i] / (1 - beta2**epoch)
            weights[i] -= rate * m_hat / (np.sqrt(v_hat) + epsilon)
        validation = binary_cross_entropy(valid_x, valid_y, weights)
        if validation < best_loss - 1e-8:
            best_loss, best_epoch, stale = validation, epoch, 0
            best = [value.copy() for value in weights]
        else:
            stale += 1
            if stale >= patience:
                break
    result_weights = tuple(best)
    return TrainingResult(result_weights, best_epoch, binary_cross_entropy(train_x, train_y, result_weights), best_loss)

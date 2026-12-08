import torch
from torch import nn

class TinyClassifier(nn.Module):
    def __init__(self, input_features: int):
        super().__init__()
        self.layers = nn.Sequential(nn.Linear(input_features, 8), nn.ReLU(), nn.Linear(8, 1))

    def forward(self, features: torch.Tensor) -> torch.Tensor:
        return self.layers(features).squeeze(-1)  # logits, shape [batch]


def train_step(model, features, targets, optimizer):
    model.train()
    optimizer.zero_grad(set_to_none=True)
    logits = model(features)
    loss = nn.functional.binary_cross_entropy_with_logits(logits, targets.float())
    loss.backward()
    optimizer.step()
    return float(loss.detach())

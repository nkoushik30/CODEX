"""Standard torchvision architecture factory; weights must be selected explicitly."""
from torchvision import models


def build_backbone(name: str, classes: int, pretrained: bool = False):
    if classes < 2:
        raise ValueError('classes must be at least two')
    weights = 'DEFAULT' if pretrained else None
    if name == 'resnet18':
        model = models.resnet18(weights=weights)
        model.fc = __import__('torch').nn.Linear(model.fc.in_features, classes)
        return model
    if name == 'resnet50':
        model = models.resnet50(weights=weights)
        model.fc = __import__('torch').nn.Linear(model.fc.in_features, classes)
        return model
    if name == 'mobilenet_v3_large':
        model = models.mobilenet_v3_large(weights=weights)
        import torch
        model.classifier[-1] = torch.nn.Linear(model.classifier[-1].in_features, classes)
        return model
    raise ValueError('unsupported architecture')

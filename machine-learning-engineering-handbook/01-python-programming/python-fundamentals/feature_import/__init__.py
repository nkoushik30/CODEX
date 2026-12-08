"""Synthetic feature import with explicit record and publication boundaries."""

from .errors import RecordError
from .pipeline import publish

__all__ = ["RecordError", "publish"]

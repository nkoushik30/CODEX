"""Pure local checks for an ML lake partition layout; no AWS API calls."""
import re

_SAFE = re.compile(r"^[a-z0-9][a-z0-9_-]{0,62}$")


def partition_prefix(dataset: str, version: str, year: int, month: int) -> str:
    if not _SAFE.fullmatch(dataset) or not _SAFE.fullmatch(version):
        raise ValueError("dataset and version must be lowercase safe tokens")
    if year < 2000 or not 1 <= month <= 12:
        raise ValueError("invalid calendar partition")
    return f"dataset={dataset}/version={version}/year={year:04d}/month={month:02d}/"

"""Public errors for the synthetic import package."""


class RecordError(ValueError):
    """An invalid row in an otherwise readable feature file."""

    def __init__(self, row: int, code: str):
        self.row = row
        self.code = code
        super().__init__(f"row {row}: {code}")

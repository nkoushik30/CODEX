"""Process-local serialized ledger example; not a distributed transaction."""

from threading import Lock


class IdempotentLedger:
    def __init__(self) -> None:
        self._lock = Lock()
        self._seen: set[str] = set()
        self._balance = 0

    @property
    def balance(self) -> int:
        with self._lock:
            return self._balance

    def apply(self, operation_id: str, delta: int) -> bool:
        if not operation_id:
            raise ValueError("operation_id must be non-empty")
        with self._lock:
            if operation_id in self._seen:
                return False
            self._balance += delta
            self._seen.add(operation_id)
            return True

"""Deterministic process-local TTL cache model, not a Redis client."""


class TtlCache:
    def __init__(self, clock):
        self._clock = clock
        self._entries: dict[str, tuple[str, float]] = {}

    def put(self, key: str, value: str, ttl_seconds: float) -> None:
        if not key or ttl_seconds <= 0:
            raise ValueError("key must be non-empty and TTL positive")
        self._entries[key] = (value, self._clock() + ttl_seconds)

    def get(self, key: str) -> str | None:
        entry = self._entries.get(key)
        if entry is None:
            return None
        value, expires_at = entry
        if self._clock() >= expires_at:
            del self._entries[key]
            return None
        return value

    def delete(self, key: str) -> bool:
        return self._entries.pop(key, None) is not None

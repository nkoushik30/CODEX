"""A process-local teaching model for idempotent redelivery handling."""

from dataclasses import dataclass


@dataclass(frozen=True)
class Message:
    message_id: str
    amount: int


@dataclass
class ConsumerState:
    processed_ids: set[str]
    total: int = 0

    @classmethod
    def empty(cls) -> "ConsumerState":
        return cls(set())

    def handle(self, message: Message) -> bool:
        """Return True for first application, False for a duplicate delivery."""
        if not message.message_id:
            raise ValueError("message_id must be non-empty")
        if message.message_id in self.processed_ids:
            return False
        # A real service must persist the dedupe marker and effect atomically.
        self.total += message.amount
        self.processed_ids.add(message.message_id)
        return True

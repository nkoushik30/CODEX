"""Local DNS record and TTL cache model. It performs no DNS queries."""
from dataclasses import dataclass

@dataclass(frozen=True)
class Answer:
    name: str
    kind: str
    value: str
    ttl: int

def cache_answer(answer: Answer, now: int, expires: int | None = None) -> tuple[Answer, int]:
    if answer.ttl < 0 or now < 0:
        raise ValueError("TTL and clock must be nonnegative")
    deadline = now + answer.ttl
    if expires is not None:
        deadline = min(deadline, expires)
    return answer, deadline

def is_fresh(deadline: int, now: int) -> bool:
    if min(deadline, now) < 0:
        raise ValueError("clock values must be nonnegative")
    return now < deadline

if __name__ == "__main__":
    a = Answer("api.example.test", "A", "192.0.2.10", 60)
    print({"answer": cache_answer(a, 100), "fresh_at_159": is_fresh(160, 159), "fresh_at_160": is_fresh(160, 160)})

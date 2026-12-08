"""Small in-memory event contract and idempotent batch summary."""
from collections import defaultdict


def summarize_events(events):
    seen = set()
    totals = defaultdict(float)
    for event in events:
        if not isinstance(event.get("event_id"), str) or not event["event_id"]:
            raise ValueError("event_id is required")
        if event["event_id"] in seen:
            continue
        seen.add(event["event_id"])
        user = event.get("user_id")
        amount = event.get("amount")
        if not isinstance(user, str) or not user or not isinstance(amount, (int, float)):
            raise ValueError("valid user_id and amount required")
        totals[user] += amount
    return dict(sorted(totals.items()))

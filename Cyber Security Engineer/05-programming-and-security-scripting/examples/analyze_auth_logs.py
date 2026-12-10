"""Summarize a synthetic CSV of authentication events; review before use."""
import csv
from collections import Counter
from pathlib import Path

path = Path("synthetic_auth.csv")
failures = Counter()
successes = Counter()
with path.open(newline="", encoding="utf-8") as source:
    for row in csv.DictReader(source):
        # Expected columns: timestamp, user, result. Use only synthetic data.
        user = row.get("user", "").strip()
        result = row.get("result", "").strip().lower()
        if not user:
            continue
        if result == "failure":
            failures[user] += 1
        elif result == "success":
            successes[user] += 1

for user, count in failures.most_common():
    print(f"{user}: {count} failed sign-ins; successes={successes[user]}")

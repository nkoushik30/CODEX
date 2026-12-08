# Phase 7 worked solution

Use the [practice prompts](PRACTICE.md) first.

## Reference approach

Use `UPDATE account SET balance=balance-80 WHERE id=? AND balance>=80` and require one modified row. For transfer, perform debit and credit in one transaction and take locks in a consistent order. Use a scoped idempotency entry in the same transaction when retries can duplicate work. Distinguish unavailable funds, unknown account and retryable storage conflict per API contract. Route strict read-after-write status to authority or a position-aware replica.

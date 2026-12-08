# Phase 4 practice

Read the [phase chapter](README.md).

## Guided exercise

Take the reservation code and draw `Request → ReservationStore → InMemoryReservationStore`. Add a contract case for a fake test adapter that rejects all requests. Check whether the fake is valid for every client that relies on eventual success when stock exists. Explain the distinction between a controlled test double and a substitute implementation.

## Independent exercise

Design `PriceQuote` with currency, amount, effective time and expiry. Add two discount policies without exposing writable fields. Express invariants and demonstrate that an expired quote cannot be reused in a different currency.

Check the result against the [worked solution](SOLUTIONS.md) after trying it.

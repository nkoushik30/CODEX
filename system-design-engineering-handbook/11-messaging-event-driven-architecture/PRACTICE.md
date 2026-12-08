# Phase 11 practice

Read the [phase chapter](README.md).

## Guided exercise

Model event consumption with an inbox key and a balance credit in one transaction. Simulate receiving message `m1` for +7 twice, including a lost acknowledgment after the first commit. Verify final balance 7 from zero and record two delivery attempts.

## Independent exercise

A processor handles 80 jobs/s and receives 130/s for 20 s. It then receives 50/s. Compute backlog and drain time. Add a poison message case and define visibility for processing age and retries.

Check the result against the [worked solution](SOLUTIONS.md) after trying it.

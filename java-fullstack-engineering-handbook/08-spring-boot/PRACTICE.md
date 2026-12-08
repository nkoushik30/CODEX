# Phase 8 practice

Read the [phase chapter](README.md).

## Guided exercise

Start the catalog server using its local Maven command. Use the health and item endpoints and capture status and JSON. Send invalid creation and a duplicate item identifier and compare `400` and `409` behavior. Run the provided integration fixture and inspect which security rule protects writes.

## Independent exercise

Add stable cursor pagination to `GET /items`. Decide owner authorization, continuation representation, handling of invalid cursors and index ordering. Test insertion between pages and two rows sharing the sort key.

Check the result against the [worked solution](SOLUTIONS.md) after trying it.

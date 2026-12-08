# RabbitMQ scenario solutions

## Scenario 1

Message is removed but business state is missing; ack only after durable processing.

## Scenario 2

Set prefetch and monitor/scale or backpressure.

## Scenario 3

Classify permanent failure and dead-letter after bounded retry.

## Scenario 4

Confirm is publish acceptance, not consumer DB commit; trace end-to-end and use consumer idempotency.

## Scenario 5

Route ordered key to single active consumer/queue or add sequence/resequencing logic.

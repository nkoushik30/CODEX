# RabbitMQ scenarios

## Scenario 1

DB commit succeeds then client dies before ack.

## Scenario 2

Queue depth grows though consumers are online.

## Scenario 3

Mandatory publish returned but confirm ACK arrives.

## Scenario 4

Messages reorder after adding consumers.

## Scenario 5

Poison event cycles immediately.

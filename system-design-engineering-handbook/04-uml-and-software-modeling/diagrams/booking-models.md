# Booking service design views

These proposed views use synthetic booking concepts. They are not a production deployment map.

## Context and containers

```mermaid
flowchart LR
  Guest -->|HTTPS| BookingWeb
  BookingWeb -->|HTTP API| BookingService
  BookingService -->|transaction| RelationalDB
  BookingService -->|outbox relay| MessageBroker
  MessageBroker --> ConfirmationWorker
  ConfirmationWorker -->|provider API| NotificationProvider
```

## Domain class sketch

```mermaid
classDiagram
  class Booking {
    +BookingId id
    +BookingStatus status
    +confirm()
    +cancel()
  }
  class BookingId
  class GuestId
  class BookingRepository {
    <<interface>>
    +get(id)
    +save(booking, expectedVersion)
  }
  Booking --> BookingId
  Booking --> GuestId
  BookingService --> BookingRepository
```

## Reservation lifecycle

```mermaid
stateDiagram-v2
  [*] --> Pending
  Pending --> Confirmed: confirm succeeds
  Pending --> Cancelled: cancel succeeds
  Confirmed --> [*]
  Cancelled --> [*]
```

The transition rules require a durable conditional update or version check in a multi-instance implementation. The state diagram alone does not implement concurrency control.

## Sequence with ambiguous response

```mermaid
sequenceDiagram
  participant C as Client
  participant S as BookingService
  participant DB as Database
  C->>S: POST booking + idempotency key
  S->>DB: insert booking and operation result
  DB-->>S: commit
  S--xC: response lost / timeout
  C->>S: retry same key
  S->>DB: lookup key
  DB-->>S: prior result
  S-->>C: original booking outcome
```

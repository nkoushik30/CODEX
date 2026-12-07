# Practical scenarios

Each case requires a written hypothesis, evidence collection, smallest safe change, independent verification, and cleanup or rollback. Solutions are separate so the exercise can be attempted first.

## 1. DNS answer differs inside and outside VPC

A service hostname resolves publicly from a laptop but to a private address inside a cloud network.

**Learner deliverable:** a diagnostic sequence, expected observations, safe fix, verification evidence, and rollback.

## 2. Health check times out but app works locally

The application responds on loopback but a remote health check times out.

**Learner deliverable:** a diagnostic sequence, expected observations, safe fix, verification evidence, and rollback.

## 3. TLS error after certificate rotation

Clients report hostname or trust errors after a certificate change.

**Learner deliverable:** a diagnostic sequence, expected observations, safe fix, verification evidence, and rollback.

## 4. Intermittent connection reset

Requests reset under load although DNS and route checks succeed.

**Learner deliverable:** a diagnostic sequence, expected observations, safe fix, verification evidence, and rollback.

## 5. Two networks cannot be peered

A proposed private connection between networks is rejected or routes behave ambiguously.

**Learner deliverable:** a diagnostic sequence, expected observations, safe fix, verification evidence, and rollback.

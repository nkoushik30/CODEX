# AWS Messaging scenario solutions

## Scenario 1

Publisher retries and duplicates; unique event id plus transactional inbox makes business effect idempotent.

## Scenario 2

Extend visibility or tune timeout; otherwise concurrent duplicate consumers may run.

## Scenario 3

Message group serializes that key; isolate poison work and assess ordering requirements.

## Scenario 4

Restrict SQS queue policy to exact SNS topic ARN and service principal.

## Scenario 5

Alert on DLQ depth/age and provide controlled operator redrive with dedupe.

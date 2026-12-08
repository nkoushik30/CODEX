# Java abstraction and interfaces practical scenarios

Attempt the five independent cases before reading [reference solutions](solutions/scenarios.md).

## PAY-01

A regional retailer needs two interchangeable payment providers. Extend the local gateway abstraction, inject each provider and verify equivalent request validation with stable references. Use synthetic cents and fake responses only. Deliver code, two contract tests and a provider-selection explanation.

## PAY-02

A gateway sometimes returns an unrelated order reference. Reproduce this in the fake integration. Design an adapter that catches the mismatch before the receipt reaches checkout.

## PAY-03

A commerce API returns null on some provider timeouts and incorrectly tells customers their order was declined. Define which outcomes are expected and which failures propagate.

## PAY-04

The payment API evolves with a new dispute status and multiple consumers. Propose a source-safe versioning and deployment sequence for the sealed result.

## PAY-05

A provider SDK owns sessions and callbacks while the checkout application wants only charge and lookup. Design a small adapter and state its ownership/lifecycle rules.

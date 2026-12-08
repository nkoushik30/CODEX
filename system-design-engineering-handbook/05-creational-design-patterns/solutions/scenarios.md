# Creational design pattern scenario responses

## CREATE-01
Use a builder when optional values make constructor calls ambiguous; validate required fields at build and keep final result immutable.

## CREATE-02
Create per-application/tenant scoped client through composition root and inject it; close at lifecycle boundary, avoid static mutable config.

## CREATE-03
Use one abstract factory per dialect to produce a compatible product family, or explicit typed wiring; contract-test family consistency.

## CREATE-04
Define deep copy for mutable map or use immutable shared map; test mutation isolation and document identity fields.

## CREATE-05
Factory either owns and closes resource or transfers ownership explicitly; expose AutoCloseable scope and test failure cleanup.

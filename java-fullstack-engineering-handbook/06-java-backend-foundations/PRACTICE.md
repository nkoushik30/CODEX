# Phase 6 practice

Read the [phase chapter](README.md).

## Guided exercise

Build the catalog backend with Java 21 and Maven using its documented verification command. Observe the Maven compilation, tests and package steps. Inspect the generated artifact and trace one request into the controller, service and data access. Identify where a JDBC connection is borrowed behind JPA.

## Independent exercise

Write a JDBC check that performs two updates in one operation. Inject a failure between updates and prove neither remains committed. Include ownership of transaction, close and exception handling.

Check the result against the [worked solution](SOLUTIONS.md) after trying it.

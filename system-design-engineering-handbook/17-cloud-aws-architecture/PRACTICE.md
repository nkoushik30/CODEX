# Phase 17 practice

Read the [phase chapter](README.md).

## Guided exercise

Draw an internet-to-ALB-to-private-app-to-database deployment, labeling AZ boundaries, permissions and failure behavior. Place an object store access path and monitoring signals. Identify the cheapest local component that can model each boundary. Use Compose for a local study if available, with synthetic data.

## Independent exercise

A steady app serves 40 requests/s and a burst reaches 500/s. Compare ECS autoscaling and Lambda for a short job. Identify cold start, throttling, downstream connection and recovery tests. Prepare a cost worksheet without committing rates and state what can remain billable after teardown.

Check the result against the [worked solution](SOLUTIONS.md) after trying it.

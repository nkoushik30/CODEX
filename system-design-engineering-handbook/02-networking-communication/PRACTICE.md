# Phase 2 practice

Read the [phase chapter](README.md).

## Guided exercise

Trace a request using `curl -v --connect-timeout 2 --max-time 4 http://127.0.0.1:8080/health` against a local service. Compare a listening process, no listener and a delayed response above the client budget. Record phase and result. Avoid sharing headers with credentials.

## Independent exercise

A service has DNS 20 ms, TCP 35 ms, TLS 45 ms, server work 80 ms and response transit 20 ms. Estimate serial latency for new and reused connections. Design bounded retry of a POST after apparent response loss, including a test.

Check the result against the [worked solution](SOLUTIONS.md) after trying it.

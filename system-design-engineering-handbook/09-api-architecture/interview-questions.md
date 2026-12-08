# API Architecture interview questions and answers

1. **Question:** Explain: When is gRPC useful?
   **Answer:** Typed efficient RPC/streaming where client infrastructure and protocol compatibility support it.

2. **Question:** Explain: What makes messaging asynchronous?
   **Answer:** Producer/consumer decoupling in time, with delivery/order/retry semantics that must be designed.

3. **Question:** Explain: Does versioning alone ensure compatibility?
   **Answer:** No; schemas, semantics, errors and rollout need compatibility testing and client telemetry.

4. **Question:** Explain: Why propagate deadline?
   **Answer:** To cap end-to-end work and avoid downstream requests continuing after caller timeout.

5. **Question:** Explain: What does API idempotency solve?
   **Answer:** Repeated delivery/retry of one logical operation without repeating its side effect.

6. **Question:** How would you test: When is gRPC useful?
   **Answer:** Typed efficient RPC/streaming where client infrastructure and protocol compatibility support it.

7. **Question:** How would you test: What makes messaging asynchronous?
   **Answer:** Producer/consumer decoupling in time, with delivery/order/retry semantics that must be designed.

8. **Question:** How would you test: Does versioning alone ensure compatibility?
   **Answer:** No; schemas, semantics, errors and rollout need compatibility testing and client telemetry.

9. **Question:** How would you test: Why propagate deadline?
   **Answer:** To cap end-to-end work and avoid downstream requests continuing after caller timeout.

10. **Question:** How would you test: What does API idempotency solve?
   **Answer:** Repeated delivery/retry of one logical operation without repeating its side effect.

11. **Question:** What failure mode affects: When is gRPC useful?
   **Answer:** Typed efficient RPC/streaming where client infrastructure and protocol compatibility support it.

12. **Question:** What failure mode affects: What makes messaging asynchronous?
   **Answer:** Producer/consumer decoupling in time, with delivery/order/retry semantics that must be designed.

13. **Question:** What failure mode affects: Does versioning alone ensure compatibility?
   **Answer:** No; schemas, semantics, errors and rollout need compatibility testing and client telemetry.

14. **Question:** What failure mode affects: Why propagate deadline?
   **Answer:** To cap end-to-end work and avoid downstream requests continuing after caller timeout.

15. **Question:** What failure mode affects: What does API idempotency solve?
   **Answer:** Repeated delivery/retry of one logical operation without repeating its side effect.

16. **Question:** What metric would you use for: When is gRPC useful?
   **Answer:** Typed efficient RPC/streaming where client infrastructure and protocol compatibility support it.

17. **Question:** What metric would you use for: What makes messaging asynchronous?
   **Answer:** Producer/consumer decoupling in time, with delivery/order/retry semantics that must be designed.

18. **Question:** What metric would you use for: Does versioning alone ensure compatibility?
   **Answer:** No; schemas, semantics, errors and rollout need compatibility testing and client telemetry.

19. **Question:** What metric would you use for: Why propagate deadline?
   **Answer:** To cap end-to-end work and avoid downstream requests continuing after caller timeout.

20. **Question:** What metric would you use for: What does API idempotency solve?
   **Answer:** Repeated delivery/retry of one logical operation without repeating its side effect.

21. **Question:** What tradeoff applies to: When is gRPC useful?
   **Answer:** Typed efficient RPC/streaming where client infrastructure and protocol compatibility support it.

22. **Question:** What tradeoff applies to: What makes messaging asynchronous?
   **Answer:** Producer/consumer decoupling in time, with delivery/order/retry semantics that must be designed.

23. **Question:** What tradeoff applies to: Does versioning alone ensure compatibility?
   **Answer:** No; schemas, semantics, errors and rollout need compatibility testing and client telemetry.

24. **Question:** What tradeoff applies to: Why propagate deadline?
   **Answer:** To cap end-to-end work and avoid downstream requests continuing after caller timeout.

25. **Question:** What tradeoff applies to: What does API idempotency solve?
   **Answer:** Repeated delivery/retry of one logical operation without repeating its side effect.

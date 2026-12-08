# System Design Case Studies for Java Engineers interview questions and answers

1. **Question:** Why separate catalog and inventory?
   **Answer:** Different ownership, update/read patterns and correctness constraints.

2. **Question:** What is inventory reservation?
   **Answer:** Temporary conditional hold reducing available stock.

3. **Question:** Why idempotency in checkout?
   **Answer:** Client retries must not create duplicate orders/charges.

4. **Question:** What is saga compensation?
   **Answer:** Business action to address completed step when workflow cannot proceed.

5. **Question:** What is ambiguous payment outcome?
   **Answer:** Timeout leaves uncertainty whether provider committed transaction.

6. **Question:** What is outbox?
   **Answer:** Atomically persist business state and event intent.

7. **Question:** What is chat cursor?
   **Answer:** Position marker to resume message stream after reconnect.

8. **Question:** Why persist chat messages?
   **Answer:** Pub/sub may not retain data needed for offline replay.

9. **Question:** What is WebSocket?
   **Answer:** Bidirectional full-duplex protocol over a connection.

10. **Question:** What is slow consumer?
   **Answer:** Client unable to process delivery at producer rate.

11. **Question:** How protect hot room?
   **Answer:** Partition fanout and cap resource use while preserving order requirements.

12. **Question:** What is signed upload URL?
   **Answer:** Time-scoped permission for client to upload directly to object store.

13. **Question:** Why quarantine media?
   **Answer:** Validate and scan before serving untrusted content.

14. **Question:** What is multipart upload?
   **Answer:** Chunked large object transfer allowing parallel/retry parts.

15. **Question:** Why checksum upload?
   **Answer:** Detect corruption/integrity issue.

16. **Question:** What is DLQ?
   **Answer:** Store for messages repeatedly failing processing.

17. **Question:** What is job idempotency?
   **Answer:** Repeated work for same asset/version has one effect.

18. **Question:** Why retention policy?
   **Answer:** Bound storage/privacy/legal lifecycle.

19. **Question:** What is CDN invalidation?
   **Answer:** Removing/refreshing cached edge copy.

20. **Question:** Why payment tokenization?
   **Answer:** Reduce handling/storage of raw card data.

21. **Question:** What is RTO?
   **Answer:** Target recovery time.

22. **Question:** What is order state machine?
   **Answer:** Allowed lifecycle states/transitions and side effects.

23. **Question:** What should dashboard show?
   **Answer:** Backlog age, failure, mismatches, conversion, latency and resource saturation.

24. **Question:** Why define open questions?
   **Answer:** Expose assumptions requiring stakeholder/data validation.

25. **Question:** What makes case answer robust?
   **Answer:** Requirements trace to APIs, data, scaling, failure, security and operation.

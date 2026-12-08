# JWT and Token Security interview questions and answers

1. **Question:** Explain: What does signing provide?
   **Answer:** Integrity/authenticity under key trust, not payload confidentiality.

2. **Question:** Explain: Why validate audience?
   **Answer:** It prevents a token intended for another relying service from being accepted here.

3. **Question:** Explain: What is kid used for?
   **Answer:** Selecting a trusted verification key during rotation; do not trust arbitrary key URLs from token headers.

4. **Question:** Explain: Does JWT prevent replay?
   **Answer:** No; bearer tokens can be replayed until expiry/revocation unless additional controls apply.

5. **Question:** Explain: Why is subject not sufficient authorization?
   **Answer:** Identity does not establish current action/resource permission.

6. **Question:** How would you validate: What does signing provide?
   **Answer:** Integrity/authenticity under key trust, not payload confidentiality.

7. **Question:** How would you validate: Why validate audience?
   **Answer:** It prevents a token intended for another relying service from being accepted here.

8. **Question:** How would you validate: What is kid used for?
   **Answer:** Selecting a trusted verification key during rotation; do not trust arbitrary key URLs from token headers.

9. **Question:** How would you validate: Does JWT prevent replay?
   **Answer:** No; bearer tokens can be replayed until expiry/revocation unless additional controls apply.

10. **Question:** How would you validate: Why is subject not sufficient authorization?
   **Answer:** Identity does not establish current action/resource permission.

11. **Question:** What failure mode affects: What does signing provide?
   **Answer:** Integrity/authenticity under key trust, not payload confidentiality.

12. **Question:** What failure mode affects: Why validate audience?
   **Answer:** It prevents a token intended for another relying service from being accepted here.

13. **Question:** What failure mode affects: What is kid used for?
   **Answer:** Selecting a trusted verification key during rotation; do not trust arbitrary key URLs from token headers.

14. **Question:** What failure mode affects: Does JWT prevent replay?
   **Answer:** No; bearer tokens can be replayed until expiry/revocation unless additional controls apply.

15. **Question:** What failure mode affects: Why is subject not sufficient authorization?
   **Answer:** Identity does not establish current action/resource permission.

16. **Question:** What test would you add for: What does signing provide?
   **Answer:** Integrity/authenticity under key trust, not payload confidentiality.

17. **Question:** What test would you add for: Why validate audience?
   **Answer:** It prevents a token intended for another relying service from being accepted here.

18. **Question:** What test would you add for: What is kid used for?
   **Answer:** Selecting a trusted verification key during rotation; do not trust arbitrary key URLs from token headers.

19. **Question:** What test would you add for: Does JWT prevent replay?
   **Answer:** No; bearer tokens can be replayed until expiry/revocation unless additional controls apply.

20. **Question:** What test would you add for: Why is subject not sufficient authorization?
   **Answer:** Identity does not establish current action/resource permission.

21. **Question:** What tradeoff applies to: What does signing provide?
   **Answer:** Integrity/authenticity under key trust, not payload confidentiality.

22. **Question:** What tradeoff applies to: Why validate audience?
   **Answer:** It prevents a token intended for another relying service from being accepted here.

23. **Question:** What tradeoff applies to: What is kid used for?
   **Answer:** Selecting a trusted verification key during rotation; do not trust arbitrary key URLs from token headers.

24. **Question:** What tradeoff applies to: Does JWT prevent replay?
   **Answer:** No; bearer tokens can be replayed until expiry/revocation unless additional controls apply.

25. **Question:** What tradeoff applies to: Why is subject not sufficient authorization?
   **Answer:** Identity does not establish current action/resource permission.

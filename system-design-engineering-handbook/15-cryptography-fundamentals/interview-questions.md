# Cryptography Fundamentals interview questions and answers

1. **Question:** What is encryption at rest?
   **Answer:** Cryptographic protection for persisted data under key policy.

2. **Question:** What is encryption in transit?
   **Answer:** Protecting communication channel against interception/tampering.

3. **Question:** What is AEAD?
   **Answer:** Authenticated encryption providing confidentiality and integrity for ciphertext plus associated data.

4. **Question:** What is nonce?
   **Answer:** Value required by some cryptographic modes to be unique or otherwise constrained per key.

5. **Question:** What is envelope encryption?
   **Answer:** Encrypt data with data key and protect that key with a key-encryption key.

6. **Question:** What is KMS?
   **Answer:** Service managing cryptographic keys and controlled cryptographic operations.

7. **Question:** What is HSM?
   **Answer:** Hardware security module protecting key operations/material in a hardened boundary.

8. **Question:** Why never reuse nonce?
   **Answer:** Certain modes become insecure under nonce reuse with same key.

9. **Question:** What is key rotation?
   **Answer:** Replacing keys under lifecycle policy and migrating dependent data/configuration.

10. **Question:** Why test restore with keys?
   **Answer:** Encrypted backups are useless if required keys or permissions cannot be recovered.

11. **Question:** How store passwords?
   **Answer:** Use salted, slow/memory-hard password hashing rather than reversible encryption.

12. **Question:** What is salt?
   **Answer:** Unique random value added to password hash to defeat precomputed table attacks.

13. **Question:** What is certificate validation?
   **Answer:** Check trusted chain, hostname, validity and policy for peer identity.

14. **Question:** What is TLS?
   **Answer:** Protocol protecting transport with authentication, confidentiality and integrity.

15. **Question:** Why avoid custom crypto?
   **Answer:** Subtle implementation/protocol errors are difficult to review and can break security.

16. **Question:** What is key separation?
   **Answer:** Use different keys/roles for distinct purposes to limit blast radius.

17. **Question:** What is rewrapping?
   **Answer:** Encrypting a data-encryption key under a new key without decrypting data content.

18. **Question:** What is cryptographic inventory?
   **Answer:** Record of algorithms, keys, owners, purposes, dependencies and lifecycle.

19. **Question:** What is crypto agility?
   **Answer:** Ability to migrate algorithms/keys without redesigning all dependent systems.

20. **Question:** What should associated data do?
   **Answer:** Authenticate context such as record identity without encrypting that context.

21. **Question:** Why rotate certificates automatically?
   **Answer:** Reduce expiration outages and manual errors.

22. **Question:** What is key revocation?
   **Answer:** Marking a key/certificate no longer trusted or usable.

23. **Question:** Does encryption prevent authorized misuse?
   **Answer:** No; access control and auditing remain necessary.

24. **Question:** How handle compromised key?
   **Answer:** Contain/revoke, assess exposure, rotate/migrate and investigate use.

25. **Question:** What is data minimization?
   **Answer:** Reducing stored sensitive information and therefore cryptographic exposure.

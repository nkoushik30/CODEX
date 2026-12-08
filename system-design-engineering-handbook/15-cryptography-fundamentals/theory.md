# Cryptography Fundamentals

Cryptography depends on correct algorithms, protocols, implementation and key lifecycle. Use established libraries and managed primitives; do not design custom cryptographic schemes. Encryption protects data under a defined threat model, but it does not decide who should access plaintext once a service has decrypted it.

## Data protection primitives

Use modern authenticated encryption (AEAD) to provide confidentiality and integrity. Respect nonce/IV uniqueness requirements for the selected algorithm and key. Bind relevant record/context metadata as associated data. Use TLS with certificate/hostname validation for network channels. Hashes detect changes only when compared to a trusted value; MACs/signatures authenticate integrity under key assumptions. Passwords require salted, slow or memory-hard password hashing, not reversible encryption or a fast general-purpose digest.

## Key lifecycle

Use envelope encryption: a data key protects content, and a key-encryption key in a managed KMS/HSM boundary protects the data key. Separate key roles and access permissions. Inventory each key's purpose, owner, algorithm, dependent systems, rotation, expiry and recovery plan. Rotation may require rewrapping keys, re-encrypting data and coordinating caches/replicas. Backups, disaster recovery, deletion and emergency revocation must account for key availability and authorization.

## Operations and migration

Monitor key use and certificate expiry, automate renewal, audit privileged operations and test restores with keys in isolated recovery procedures. Crypto agility requires versioned ciphertext metadata and migration tests. On compromise, revoke/contain, assess affected data and systems, rotate, preserve evidence and follow notification policy. Encryption at rest/transit is one layer alongside least privilege, minimization and audit.

## References

- [NIST SP 800-57 Key Management](https://csrc.nist.gov/pubs/sp/800/57/pt1/r5/final)
- [NIST SP 800-38D GCM](https://csrc.nist.gov/pubs/sp/800/38/d/final)
- [OWASP Cryptographic Storage Cheat Sheet](https://cheatsheetseries.owasp.org/cheatsheets/Cryptographic_Storage_Cheat_Sheet.html)
- [Mozilla TLS configuration](https://wiki.mozilla.org/Security/Server_Side_TLS)

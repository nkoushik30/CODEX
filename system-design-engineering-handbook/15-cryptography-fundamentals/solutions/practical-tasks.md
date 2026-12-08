# Cryptography Fundamentals practical task solutions

1. **Solution:** Inventory confidentiality/integrity/availability needs, legal scope, flow, key owners and retention.
2. **Solution:** Identify TLS hops, storage, backups, replicas, logs and client exports; document plaintext execution boundaries.
3. **Solution:** Use envelope encryption with separate data-encryption and key-encryption roles and scoped access.
4. **Solution:** Define versioning, re-encryption/re-wrap strategy, cache lifetime, rollback, audit and emergency revocation.
5. **Solution:** Use memory-hard password hashing with unique salt and policy-managed work factor; never reversible encryption.
6. **Solution:** Choose vetted AEAD mode, unique nonce per key and verify tag before consuming plaintext.
7. **Solution:** Store in managed KMS/HSM boundary, restrict use, log operations and prohibit source/log exposure.
8. **Solution:** Use supported protocol/cipher defaults, validate certificates/hostname and plan renewal.
9. **Solution:** Revoke key/cert, determine affected ciphertext and access, rotate, notify and preserve evidence.
10. **Solution:** Ensure backup copies, restore environment and key access are available and separately controlled.
11. **Solution:** Use reviewed libraries/protocols, avoid custom crypto and add misuse-focused tests.
12. **Solution:** Record algorithm, key ID/owner, purpose, storage, rotation, dependent systems and expiry.

# Encoding, encryption, hashing and message authentication

Encoding changes representation so data can be stored or transported; Base64 is not secret. Encryption uses a key to protect confidentiality and must be paired with sound key handling. A cryptographic hash maps input to a fixed-size digest and is designed to resist finding a preimage or collision; it does not authenticate who created the data. A MAC, such as HMAC, combines a secret key and message to provide integrity/authenticity to parties sharing that key. Digital signatures use private/public key pairs for verifiable integrity and origin claims, subject to key protection and certificate trust.

```mermaid
flowchart LR
  M[Message] --> H[Hash] --> D[Digest]
  K[Secret key] --> A[HMAC over message]
  M --> A --> T[Tag]
  M --> E[Encryption with key] --> C[Ciphertext]
```

A checksum detects accidental changes but an attacker can replace both file and checksum if neither is authenticated. An authenticated encryption mode protects both confidentiality and integrity. Use maintained libraries and high-level APIs; do not implement primitives yourself.

## Password storage

Passwords are low-entropy human choices, so fast general-purpose hashes permit too many guesses. Store passwords using a dedicated password hashing function with a unique salt and appropriately configured cost, such as Argon2id, scrypt, bcrypt or PBKDF2 where supported by current guidance. A salt is not a secret; it prevents identical passwords from producing identical stored hashes and frustrates precomputed tables. A pepper is an optional separately protected secret with operational trade-offs.

MD5 and SHA-1 have known collision weaknesses and are unsuitable for new security-sensitive designs. DES has a small key space; 3DES is legacy and should be retired according to current standards.

## Exercise

For four cases—transporting a binary file, storing a password, verifying a download, and proving a release signature—choose an appropriate primitive and state what it does not guarantee.

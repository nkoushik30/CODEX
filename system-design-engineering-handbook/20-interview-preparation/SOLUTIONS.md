# Phase 20 worked solution

Use the [practice prompts](PRACTICE.md) first.

## Reference approach

Average is about `2,000,000/86,400 = 23.15 messages/s`, peak around 231.5 before fanout. Persist messages in conversation order and deduplicate by client message ID and authorized actor. Resume from sequence and tolerate replay. Enforce membership at history and delivery, and partition by conversation to preserve order. Split fanout work from ordering authority for hot groups. Measure end-to-end delivery and gap recovery, with clear target sizes and load assumptions.

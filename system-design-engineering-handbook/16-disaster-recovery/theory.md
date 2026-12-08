# Disaster Recovery

Disaster recovery (DR) restores service and data after a disruption beyond routine component failure. Recovery design follows business impact analysis: define service scope, process criticality, dependencies and impact over time. Set Recovery Time Objective (RTO) and Recovery Point Objective (RPO) per tier and prove them with exercises.

## Copies and recovery architecture

Backups provide point-in-time recovery; replication improves failover currency but can copy corruption/deletion. Use encrypted, immutable or offline copies with separate credentials/account boundaries and retention. Verify application consistency, keys, schemas and dependencies. Standby options range from cold to active-active, trading cost/complexity against activation time and data consistency. Size recovery capacity and account for identity, DNS, network, secrets, artifacts, people and third parties.

## Failover, restoration and failback

Define triggers, authority, communication, fencing and data-loss handling. On promotion, prevent old primary writes and measure replication lag against RPO. Run ordered recovery steps and verify integrity, authorization, application behavior and monitoring before declaring service restored. Failback requires reconciling writes/queues, confirming authoritative state, staged routing and rollback path.

## Exercise and improve

Test isolated restore, regional/provider loss, key access and clean-room recovery. Record actual RTO/RPO, missing dependencies, failed controls and corrective owners. Update plans after architecture, vendor or business changes.

## References

- [NIST SP 800-34 Rev. 1](https://csrc.nist.gov/pubs/sp/800/34/r1/upd1/final)
- [AWS Disaster Recovery of Workloads](https://docs.aws.amazon.com/whitepapers/latest/disaster-recovery-workloads-on-aws/disaster-recovery-workloads-on-aws.html)
- [Google Cloud DR planning guide](https://cloud.google.com/architecture/dr-scenarios-planning-guide)

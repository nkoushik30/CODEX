# Phase 3 — AWS cloud engineering

See the [detailed phase guide](../DETAILED-GUIDES.md#phase-3--aws-cloud-engineering) for IAM, VPC, compute, storage, observability, cost and troubleshooting examples.

AWS engineering combines identity, network boundaries, compute, data, managed services and operational controls. Design the account and network before creating resources; understand who can call each API and how the workload is monitored and removed.

## Modules

- [IAM and account security](iam-and-account-security/README.md)
- [VPC networking](vpc-networking/README.md)
- [Compute and load balancing](compute-and-load-balancing/README.md)
- [Storage, data and operations](storage-data-and-operations/README.md)

## Account safety

Enable MFA for privileged identities, use temporary credentials and roles, apply least privilege, and separate workloads/environments when warranted. Prefer IAM Identity Center or federation for human access. Workloads should use roles rather than stored access keys. Use CloudTrail for API audit history and CloudWatch for metrics/logs/alarms; these services have their own retention, coverage and cost settings.

A VPC is a regional logical network. Subnets are associated with route tables and occupy one Availability Zone each. Security groups are stateful virtual firewalls attached to network interfaces/resources; network ACLs are stateless subnet controls. Public reachability requires an appropriate route and an address path as well as permissive controls. A public IP alone does not create a public route.

## Cost-aware lab rules

No AWS lab here provisions resources. Before a lab, select a region, check current pricing and service availability, identify required permissions and resource dependencies, set a budget alert, apply owner/expiry tags, and write teardown commands. NAT Gateways, managed clusters, load balancers, databases, data transfer and persistent storage may cost while idle. Budget alerts do not stop spending.

## Assessment

Review an architecture for identity scope, ingress/egress, data encryption, availability zones, backups, monitoring, cost and deletion. Demonstrate least-privilege access and explain how to prove every lab resource was removed.

# AWS Fundamentals for ML practical task solutions

1. **Solution:** Use environment/account separation, data zones, immutable manifests, lifecycle, encryption, access point/policy and object version controls.
2. **Solution:** Grant only required S3/KMS/ECR/log/compute actions to specific resources and use short-lived workload identity.
3. **Solution:** Place jobs in private subnets, define S3/ECR endpoints/NAT, DNS/security group and outbound restrictions.
4. **Solution:** Select SSE-S3/SSE-KMS/client-side based on threat/requirements and specify key policy, cross-account access and recovery.
5. **Solution:** Partition/columnar formats, bound scan/cost, use workgroups and ensure Lake Formation/IAM filtering.
6. **Solution:** Define schema/partition evolution, crawler controls and ownership; test metadata matches data.
7. **Solution:** Pin image digest, restrict pull/push, scan/attest and separate build from runtime permission.
8. **Solution:** Log job/endpoint version, data/model IDs, metrics and safe errors with retention/access controls.
9. **Solution:** Account for instance type/count, duration, storage, data transfer, idle/failed retries and spot interruption.
10. **Solution:** Use scoped role trust, KMS grants/policies, S3 bucket policy and test principal/resource boundary.
11. **Solution:** Check region/model instance/network limits, request increases, test fallback and capacity before release.
12. **Solution:** Restrict bucket/key, preserve logs, determine accessed objects and notify per policy; fix account guardrails.

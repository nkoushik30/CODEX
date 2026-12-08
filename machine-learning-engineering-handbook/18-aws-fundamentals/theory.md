# AWS Fundamentals for Machine Learning

ML workloads on AWS combine data storage, identity, network, compute, orchestration and telemetry. Service use does not remove customer responsibility for data governance, IAM, encryption, network, artifacts and recovery. Verify regional service/instance availability and quotas before committing architecture.

## Data and security

S3 stores datasets, checkpoints and artifacts; organize zones, versions, manifests and retention. Restrict public access, use scoped bucket policies, encryption/KMS and audit. Glue Data Catalog records schemas/partitions; Athena query cost depends on scanned bytes and layout. Lake Formation adds governed data permissions. Cross-account access requires coordinated trust, bucket and KMS policy. Never solve access failures with broad administrator grants.

## Compute and connectivity

SageMaker provides managed training/jobs/endpoints and related ML workflows. ECR stores versioned training/serving images. Use execution roles with least privilege and private VPC connectivity where needed; plan S3/ECR endpoints, DNS, NAT and security group paths. Spot capacity needs checkpoints. CloudWatch logs/metrics and CloudTrail API audit require redaction, retention and protected access.

## Cost and operation

Estimate instance type/count/duration, storage, data movement, retries, idle endpoint capacity, logs and support. Set budgets/tags; request service quotas early. Pin image/model digests and track data/run lineage. Test failed training, endpoint scale, key recovery and account boundary.

## References

- [Amazon SageMaker](https://docs.aws.amazon.com/sagemaker/latest/dg/whatis.html)
- [Amazon S3](https://docs.aws.amazon.com/AmazonS3/latest/userguide/Welcome.html)
- [AWS Glue Data Catalog](https://docs.aws.amazon.com/glue/latest/dg/catalog-and-crawler.html)
- [AWS Lake Formation](https://docs.aws.amazon.com/lake-formation/latest/dg/what-is-lake-formation.html)

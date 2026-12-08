# AWS messaging lab

- [Spring Boot / PostgreSQL / SNS / SQS application](aws-spring/README.md)
- [CloudFormation infrastructure](aws-spring/infra.yaml)
- [Local duplicate/failure simulation](simulation/README.md)
- [Service selection guide](../AWS-SERVICE-SELECTION.md)

Run the simulation with `python -m unittest discover -s tests -v` from `simulation/`. The AWS application was not built or run because SDK dependencies and an AWS account are unavailable. No cloud resources were created.

# Local failure simulation

Run `python -m unittest discover -s tests -v` from this directory. It models outbox duplicate publication and inbox deduplication only; it is not an AWS emulator. The Spring Boot/PostgreSQL/SNS/SQS sample and CloudFormation template are in `../aws-spring/`.

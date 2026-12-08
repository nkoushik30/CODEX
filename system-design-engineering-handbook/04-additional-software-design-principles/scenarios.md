# Additional software design principles scenarios

## DESIGN-01 · DRY creates coupling
Two teams shared a validator but their rules diverge; every change now breaks one team. Separate knowledge owners.

## DESIGN-02 · YAGNI removes retry handling
A refactor deletes retries that protect a required transient failure contract. Restore requirement-based behavior.

## DESIGN-03 · Fail-fast crashes on user input
Malformed request triggers process-wide fatal validation. Place validation at correct boundary.

## DESIGN-04 · Law of Demeter overapplied
Team replaces a clear immutable value chain with dozens of forwarding methods. Balance encapsulation and navigation.

## DESIGN-05 · Clever compact configuration
One integer encodes attempts, exponent and cap. Make units and invalid states explicit.

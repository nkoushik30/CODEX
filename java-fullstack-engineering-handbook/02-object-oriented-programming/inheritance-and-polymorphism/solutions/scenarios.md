# Java policy dispatch scenario solutions

Compare with the [scenarios](../scenarios.md).

## ROUTE-01 · Add an overnight service

Extend StandardPolicy only if its base contract is stable, override quote(Shipment) with super.quote(shipment) plus 9, and mark it Override. Dispatch through StandardPolicy at each mass. The base quotes 5, 6 and 34 yield 14, 15 and 43. A fixed fee configuration composed with the base can offer the same behavior with fewer types.

## ROUTE-02 · Simplify overload-dependent diagnostics

Record the general and specialized signatures first. Introduce a stable one-signature diagnostic, such as policyLabel(), on the base and override it for each policy. Call it from new sites regardless of shipment type and keep the old overloads during migration. Verify the new label matches through both static shipment types. Remove scratch output.

## ROUTE-03 · Diagnose a missing override

The subtype parameter supplies an overload, so the general invocation retains the inherited method. Apply Override and implement int quote(Shipment) on the intended base chain. With ColdChainPolicy as base, call super.quote(shipment) plus five. Verify both typed calls through the intended receiver return 19.

## ROUTE-04 · Prevent invalid prices

A 1 g shipment has base quote five, so subtracting six gives −1. If the business policy permits zero, apply a clamp after safe arithmetic and check 0 for 1 g. If the business requires a minimum fee, reject or bound the discount in configuration. Test base valid domain and capacity extremes as well as rejection.

## ROUTE-05 · Integrate pricing rules independently

Model a QuotePolicy dependency and compose adjustment behaviors supplied by configuration. Use a base six-credit quote, add eight to get 14 and add five to get 19. Establish arithmetic bounds and output validity in a common test suite. Publish tariff versions explicitly and use an actual currency representation at a future service boundary.

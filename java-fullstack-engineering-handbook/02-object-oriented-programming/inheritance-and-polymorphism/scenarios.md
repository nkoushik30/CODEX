# Java policy dispatch engineering scenarios

Use local fixtures and record results before checking the [reference decisions](solutions/scenarios.md).

## ROUTE-01 · Add an overnight service

A publishing distributor has an inventory API and local Java routing service. Only standard quotes are available, so overnight orders need manual tickets. Add a policy for every valid shipment with a fixed 9-credit surcharge. Use JDK 21 and the lab. Keep amount bounds, ownership and the caller's base reference unchanged. Submit a class, test what happens at 1 g, 1,500 g and 30 kg, and assess whether configuration could replace a new class. Acceptance requires quotes 14, 15 and 43 in the three cases and no regression in prior policies. Run the verifier and remove scratch classes.

## ROUTE-02 · Simplify overload-dependent diagnostics

A fulfillment company's support team reads diagnostic logs made by two integrations. Both use the same chilled shipment object and selected policy, but one sees a cold-chain explanation and one sees a standard explanation. The root class has two explain overloads. Simplify the API while leaving price results stable. Produce a reproduction typed both ways, a migration and a golden check for the replacement. Preserve both paths for older callers during a staged migration. Verify consistent labels for the new API, quote 14 for 1,500 g and no customer data in logs.

## ROUTE-03 · Diagnose a missing override

A packaging retailer deploys a Java plugin for rush quotes. Logs show price 6 on a 1,500 g request, despite the rush class declaring live quote logic. The diagnostic source declares quote(ChilledShipment) and callers own a Shipment reference. Reproduce both calls, correct the method contract and verify a cold-chain urgent quote of 19. Deliver a trace and regression for base-typed consumers. Keep external quote interactions synthetic and delete temporary compiled artifacts.

## ROUTE-04 · Prevent invalid prices

A commerce team's discounts can produce negative locker prices at the minimum mass. Callers previously relied on a nonnegative result and began issuing inappropriate credits. Reproduce a minimum-mass case using a 1 g shipment and a scratch discount of six. Update the policy with a defined floor or reject configuration before publication. Submit contract and regression checks for valid mass boundaries and invalid shipment input. Verify negative quotes are impossible under the admitted policy and remove scratch output.

## ROUTE-05 · Integrate pricing rules independently

An expanding logistics marketplace needs optional service fees, warehouse rules and dated tariffs without a class for every combination. The current local Java service loads chained policies. Model a quote contract, additive rate configuration and a replaceable tariff provider without real external credentials. Submit two composition examples and compare their totals and checked failure behavior against the existing hierarchy. Verify stable semantics for existing consumers, validate any adjustment before use, and archive only synthetic traces.

# Python feature pipeline engineering scenarios

Use local fixtures and record results before checking the [reference decisions](solutions/scenarios.md).

## FEATURE-OO-01 · Adopt a feature pipeline

A greenhouse scheduling firm prototypes a classifier on sensor features but has separate train and serving code. The current train path reads raw values (4, −1) before scaling and clamping, while inference prepares values in another order. Assemble one versioned transform pipeline and train a simple classifier on a synthetic split with explicit labels. Deliver exact transform checks, a stored config and a small held-out prediction check. Keep the dataset synthetic, document how labels are assigned and clean scratch artifacts.

## FEATURE-OO-02 · Reduce redundant transforms

A support-ticket classifier clamped the normalized features twice. Maintenance added one clamp before scaling and another after. Logs show training examples no longer match historical reference values. Rebuild a representative local case, state when two clamps really are idempotent, and deliver a correctly ordered pipeline and tests. Measure stage counts and output equality against the desired transform instead of claiming speed from timing a tiny fixture. Keep ticket text and customer paths out of logs.

## FEATURE-OO-03 · Reproduce a deployment-only mixin bug

A sensor team uses audit and schema mixins in a serving application. A new base order changes the trace. Development only tested the audit class in isolation. Rebuild the diamond, capture the MRO and exact call order, and choose a defensible mixin or explicit composition design. Submit a fix and a full-policy test. Acceptance requires a once-only terminal method and intended schema/audit ordering. Use a scratch environment and remove traces afterwards.

## FEATURE-OO-04 · Prevent train input mutation

A retail model caches feature rows for two trainers. A mutable list in a frozen record lets one trainer change the other's data, invalidating comparisons. Use a synthetic list shared by two players, capture original digest or equality and show the mutation. Design immutable value ownership and one rejection case for nonnumeric data. Deliver a test and a shape/equality contract, with no raw customer features in diagnostics.

## FEATURE-OO-05 · Introduce a staged transform upgrade

An analytics deployment compares a current normalization policy with a candidate that changes schema width. Each stage declares apply, but one accidentally drops a feature and the service compares scores under incompatible schemas. Design a configuration registry, runtime output contract and separate shadow replay. Deliver a rollback point and acceptance checks for compatible transformation, rejected shape and matched provenance. Use a small public sample and clean internal configuration artifacts.

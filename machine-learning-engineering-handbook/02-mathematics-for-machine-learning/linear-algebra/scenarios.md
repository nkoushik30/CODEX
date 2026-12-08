# Linear algebra scenarios

Use synthetic, fully specified shapes and data. Attempt the derivation before reading [solutions](solutions/scenarios.md).

## LA-01 · Feature schema mismatch
A batch has shape (16,8), while trained weights expect eight features and serving supplies seven. Diagnose the boundary and prevent a silent misalignment. Deliver a shape assertion and ordered schema check.

## LA-02 · Low-rank features
A sensor matrix contains duplicate and linearly dependent columns. Explain rank and how a factorization can expose redundant directions. State why this does not by itself prove a better predictor.

## LA-03 · Ill-conditioned solve
A fitted least-squares routine becomes unstable for nearly dependent features. Compare explicit inverse with a stable factorization approach, inspect conditioning and propose a validation method.

## LA-04 · Projection review
A team projects embeddings onto a normalized vector but forgets to divide by its squared norm. Derive the projection and test orthogonal residual on a small example.

## LA-05 · Batch transformation
A design maps 32 rows of 10 features to 4 outputs. Specify matrix shapes, bias broadcast, and a dimension check. Demonstrate one hand-calculated output row and identify the library convention used.

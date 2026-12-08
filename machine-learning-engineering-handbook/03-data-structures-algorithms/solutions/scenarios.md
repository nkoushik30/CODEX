# ML engineering algorithm scenario responses

## MDSA-01
Sort paired `(row_id, features, label)` records or compute one permutation and apply it to both. Assert row IDs and labels maintain mapping; test duplicates/stability.

## MDSA-02
Use explicit stack/queue with visited states; define cycle error vs DAG order. Test long chain, cycle and disconnected components.

## MDSA-03
Maintain size-k heap and deterministic secondary tie key; document whether highest or lowest score wins and handle NaNs.

## MDSA-04
Enforce input length/cardinality, choose robust hashing/encoding, monitor worst-case time and reject malformed requests. Do not rely on expected complexity for unlimited adversarial input.

## MDSA-05
Chunk transforms, reuse buffers where safe and measure peak resident memory plus latency. Compare same input/output contract under target hardware and load.

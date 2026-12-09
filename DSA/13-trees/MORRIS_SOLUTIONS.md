# Morris answers

For2(1,3),thread1.right→2onfirstarrival. Inorder emits1beforefollowingthread,clearsitandemits2onsecondarrival,then3. Preorder emits2beforethreading,then1,clearswithoutre-emitting2,then3. Leftchain3→2→1uses2→3and1→2threads;inorder1/2/3,preorder3/2/1,boththreadsclearedonreturns. The chapter sample gives inorder4/2/5/1/3/6andpreorder1/2/4/5/3/6;5→1and4→2areindependentreturnthreads.

Snapshot each proper-tree node identity and its exact original left/right references using an independent queue/map. After every traversal,compare all references,then repeat. Output agreement alone can miss an unrestored pointer. Production workspace is constant,while returned list and test snapshots are linear. Exclusive access and normal completion are required;exception/early-return restoration is not promised.

[Complete code](examples/TreeMorris.java) · [335,429focused checks](tests/TreeMorrisChecks.java) · [Proof/traces](08-morris-traversal/README.md) · [Exercises](MORRIS_EXERCISES.md)

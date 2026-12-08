# Creational design patterns scenarios

## CREATE-01 · Constructor overload explosion
A configuration type has many ambiguous overloads. Clarify required and optional settings.

## CREATE-02 · Singleton leaks test state
Static client retains credentials/config across tests and tenants. Replace global lifecycle.

## CREATE-03 · Factory returns incompatible family
Database dialect factory mixes connection and transaction adapters from different engines. Preserve family consistency.

## CREATE-04 · Prototype shares mutable cache
Cloned request context unexpectedly shares a mutable map. Define copy semantics.

## CREATE-05 · Factory hides resource leak
Factory creates a client but no owner closes it. Define lifecycle.

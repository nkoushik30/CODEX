# Entity Relationships with JPA

Object relationships map domain associations to relational foreign keys. A mapping must make ownership, cardinality, lifecycle, fetch strategy and transaction scope explicit. This chapter covers one-to-one, many-to-one, one-to-many and many-to-many; owning/inverse sides; cascade; orphan removal; lazy loading; N+1 queries; join tables; DTO boundaries and schema constraints.

## Ownership and lifecycle

The owning side writes the foreign key or join table; the inverse side uses `mappedBy`. Keep both sides synchronized in helper methods if the object model expects a bidirectional association. Cascade only lifecycle operations the aggregate truly owns. `orphanRemoval` deletes children removed from a parent collection and can be destructive if ownership is misunderstood. Prefer a join entity when a many-to-many relationship has attributes or independent lifecycle.

## Fetch and performance

Lazy relationships can trigger N+1 queries during iteration or serialization. Eager relationships can create huge joins and unpredictable loading. Fetch the required shape with explicit repository queries/entity graphs/projections per use case. Keep collections bounded or paginate them. Avoid exposing entities to JSON serializers, which can recurse, load lazily or leak fields. Test query counts and generated SQL with the actual JPA provider/database.

## Integrity and transactions

Database foreign keys, unique constraints and not-null/check rules remain authoritative under concurrent writers. Application object graphs do not replace relational constraints. `equals`/`hashCode` must respect entity identity and proxy behavior; mutable generated IDs complicate hash collections. Define transaction boundaries around aggregate updates and optimistic version checks where concurrent modification matters. References: [Jakarta Persistence](https://jakarta.ee/specifications/persistence/), [Hibernate ORM user guide](https://docs.jboss.org/hibernate/orm/current/userguide/html_single/Hibernate_User_Guide.html). The SQLite fixture validates a relational schema example only, not JPA mapping behavior.

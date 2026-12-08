# TypeScript for Full Stack Applications

TypeScript adds static checking to JavaScript and erases most type syntax during compilation. It can catch mismatched assumptions while coding; it cannot validate JSON, enforce authorization or guarantee runtime behavior. Accept network data as `unknown`, narrow it with runtime checks, and enforce security and business invariants on the server.

## Inference and structural contracts

Inference works well for local values with obvious initializers. Annotate public function contracts, complex generic relationships and trust boundaries. TypeScript is structurally typed: compatible members matter more than nominal class identity. `interface` and `type` overlap for object shapes; teams often reserve interfaces for extendable contracts and aliases for unions/compositions. `any` opts out of checking. `unknown` requires narrowing before use.

## Unions, narrowing and nullability

Discriminated unions represent states that cannot coexist, such as loading, success and error. Narrow on a literal tag and use an exhaustive `never` check so adding a state reveals missing handling. `strictNullChecks` makes absent values explicit. Type guards connect a runtime condition to a refined type. Non-null assertions silence the compiler without checking anything at runtime.

## Generics and ownership

Generics preserve input/output relationships and constraints describe capabilities without naming a concrete class. Keep advanced conditional types readable; a domain type often communicates intent better. `readonly` communicates mutation restrictions to TypeScript callers but does not freeze runtime objects and can be shallow.

## Trust boundaries and build

Never cast decoded JSON directly to a trusted domain type. Check object shape, types, bounds and semantic invariants, then map to domain values. Keep compiler options (`strict`, `noUncheckedIndexedAccess`, module resolution) aligned with the actual toolchain. Run typechecking separately from bundling and runtime tests. References: [TypeScript Handbook](https://www.typescriptlang.org/docs/handbook/intro.html), [Everyday Types](https://www.typescriptlang.org/docs/handbook/2/everyday-types.html), [Narrowing](https://www.typescriptlang.org/docs/handbook/2/narrowing.html), [OWASP Input Validation](https://cheatsheetseries.owasp.org/cheatsheets/Input_Validation_Cheat_Sheet.html).

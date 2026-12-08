export type SearchState =
  | { status: "loading" }
  | { status: "success"; items: readonly string[] }
  | { status: "error"; message: string };

export function parsePage(value: unknown): number {
  if (typeof value !== "number" || !Number.isSafeInteger(value) || value < 1 || value > 10000) {
    throw new RangeError("page must be an integer from 1 to 10000");
  }
  return value;
}

export function describe(state: SearchState): string {
  switch (state.status) {
    case "loading": return "Loading";
    case "success": return `${state.items.length} results`;
    case "error": return state.message;
    default: return assertNever(state);
  }
}
function assertNever(value: never): never { throw new Error(`unhandled state: ${String(value)}`); }

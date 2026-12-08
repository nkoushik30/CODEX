import { StrictMode, useEffect, useState } from "react";
import { createRoot } from "react-dom/client";
import "./styles.css";

type Item = { sku: string; name: string; price: number; stock: number };
type State = { phase: "loading" } | { phase: "ready"; items: Item[] } | { phase: "error"; message: string };

function isItem(value: unknown): value is Item {
  if (typeof value !== "object" || value === null) return false;
  const item = value as Record<string, unknown>;
  return typeof item.sku === "string" && typeof item.name === "string" &&
    typeof item.price === "number" && Number.isFinite(item.price) && item.price >= 0 &&
    typeof item.stock === "number" && Number.isSafeInteger(item.stock) && item.stock >= 0;
}

function Catalog() {
  const [limit, setLimit] = useState(25);
  const [refresh, setRefresh] = useState(0);
  const [state, setState] = useState<State>({ phase: "loading" });

  useEffect(() => {
    const request = new AbortController();
    setState({ phase: "loading" });
    async function load() {
      try {
        const response = await fetch(`/api/items?limit=${limit}`, { signal: request.signal });
        if (!response.ok) throw new Error(`Catalog returned HTTP ${response.status}.`);
        const payload: unknown = await response.json();
        if (!Array.isArray(payload) || !payload.every(isItem)) throw new Error("Catalog response was invalid.");
        if (!request.signal.aborted) setState({ phase: "ready", items: payload });
      } catch (error) {
        if (!request.signal.aborted) {
          setState({ phase: "error", message: error instanceof Error ? error.message : "Catalog unavailable." });
        }
      }
    }
    void load();
    return () => request.abort();
  }, [limit, refresh]);

  return <main>
    <h1>Catalog</h1>
    <div className="toolbar">
      <label htmlFor="limit">Items to show</label>
      <select id="limit" value={limit} onChange={event => setLimit(Number(event.target.value))}>
        <option value={10}>10</option><option value={25}>25</option><option value={50}>50</option>
      </select>
      <button onClick={() => setRefresh(value => value + 1)}>Refresh</button>
    </div>
    {state.phase === "loading" && <p role="status">Loading catalog…</p>}
    {state.phase === "error" && <p role="alert">{state.message}</p>}
    {state.phase === "ready" && (state.items.length ?
      <table><caption>Items and available stock</caption><thead><tr><th scope="col">SKU</th><th scope="col">Name</th>
      <th scope="col">Price (USD)</th><th scope="col">Stock</th></tr></thead><tbody>
        {state.items.map(item => <tr key={item.sku}><th scope="row">{item.sku}</th><td>{item.name}</td>
          <td>{item.price.toFixed(2)}</td><td>{item.stock}</td></tr>)}
      </tbody></table> : <p role="status">No items available.</p>)}
  </main>;
}

const root = document.getElementById("root");
if (!root) throw new Error("Catalog mount element is missing.");
createRoot(root).render(<StrictMode><Catalog /></StrictMode>);

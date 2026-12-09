/** Parse every authored Mermaid block. Usage: node verify_diagrams.mjs TOOL_PREFIX */
import { createRequire } from 'node:module';
import { pathToFileURL, fileURLToPath } from 'node:url';
import path from 'node:path';
import fs from 'node:fs/promises';
const toolPrefix = process.argv[2];
if (!toolPrefix) throw new Error('Pass the directory where mermaid@11.12.2 and jsdom@27.2.0 are installed.');
const require = createRequire(path.resolve(toolPrefix, 'package.json'));
const { JSDOM } = require('jsdom');
const dom = new JSDOM('<!doctype html><html><body></body></html>');
globalThis.window = dom.window;
globalThis.document = dom.window.document;
const { default: mermaid } = await import(pathToFileURL(require.resolve('mermaid')).href);
mermaid.initialize({ startOnLoad: false, securityLevel: 'strict' });
const root = path.resolve(path.dirname(fileURLToPath(import.meta.url)), '..');
async function* files(dir) {
  for (const entry of await fs.readdir(dir, { withFileTypes: true })) {
    const full = path.join(dir, entry.name);
    if (entry.isDirectory()) yield* files(full);
    else if (entry.name.endsWith('.md') && entry.name !== 'ORIGINAL_BRIEF.md') yield full;
  }
}
let count = 0;
for await (const file of files(root)) {
  const markdown = await fs.readFile(file, 'utf8');
  for (const block of markdown.matchAll(/```mermaid\s*\n([\s\S]*?)```/g)) {
    try { await mermaid.parse(block[1]); }
    catch (error) { throw new Error(path.relative(root, file) + ': ' + error.message); }
    count++;
  }
}
console.log(`Mermaid blocks parsed: ${count}; parser 11.12.2. This is syntax validation, not a GitHub rendering screenshot.`);

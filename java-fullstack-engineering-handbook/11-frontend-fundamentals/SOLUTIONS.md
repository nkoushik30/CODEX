# Phase 11 worked solution

Use the [practice prompts](PRACTICE.md) first.

## Reference approach

Associate a label with a native input, keep the submit behavior explicit and use `AbortController` or request generations for obsolete work. Validate JSON before rendering. Announce genuine result or failure states without repeatedly announcing keystrokes. Test only the latest request can update the UI, and preserve focus on error.

# Python exceptions, files, modules and packages interview bank

| # | Question | Short answer and reasoning | Common error | Follow-up |
|---:|---|---|---|---|
| 1 | How do syntax and runtime errors differ? | Syntax errors arise in parsing or compilation. Runtime errors arise when executing operations. | Catch a SyntaxError inside the source which failed to compile. | Where can an import caller catch one? |
| 2 | What should a narrow except include? | Only operations and types that the handler can interpret and recover or report accurately. | Wrap an entire pipeline in except Exception and return success. | Where is parser translation appropriate? |
| 3 | What does else on try mean? | Run only when the try body completes without an exception and continues normally. | Assume it runs after a handled exception. | How can it narrow the caught scope? |
| 4 | What is finally for? | Work that normally runs when control exits try, including after a raise or return. | Put a return in finally and hide the prior failure. | What if cleanup itself raises? |
| 5 | What does raise from preserve? | A selected outer exception and its explicit causal exception accessible through __cause__. | Lose original parser diagnostics. | What details belong in CLI errors versus logging? |
| 6 | What does bare raise do? | Re-raise the active exception within the exception-handling context. | Construct a new generic error and lose classification. | How would you add cleanup without translating? |
| 7 | Why use a domain exception? | Library callers can distinguish invalid records and choose their own exit or remediation policy. | Call sys.exit inside a parser. | Which fields identify the failing row? |
| 8 | What does a file context manager provide? | It closes the owned handle when leaving the context under normal exception semantics. | Assume it closes caller-owned resources passed elsewhere. | When can close itself fail? |
| 9 | How distinguish EOF and a blank line? | readline returns an empty string at EOF and a string containing a newline for a blank text row. | Silently treat blank data as EOF. | What happens on a final row without LF? |
| 10 | What is newline normalization? | Text input with newline=None accepts common newline forms and translates them to LF. | Treat host spelling as a parser contract. | How can you pin output to LF? |
| 11 | What can explicit UTF-8 accomplish? | It removes dependence on host default encoding and can reject corrupt bytes using strict errors. | Ignore error sequences and preserve apparent success. | What status is used for decoding failure? |
| 12 | Is a character cap a byte cap? | A decoded code point can occupy multiple UTF-8 bytes. | Claim 4,096 decoded characters means 4,096 source bytes. | What separate resource cap would you add? |
| 13 | How can duplicate JSON fields be rejected? | Inspect ordered pairs before making a dict, where later equal keys would otherwise replace prior values. | Check for duplicate keys after standard decoding. | Where do you put the row classification? |
| 14 | Why reject true as a feature? | Python bool subclasses int, but the schema treats boolean signals as distinct from numeric measurements. | Accept all isinstance(value, int) inputs. | Do non-finite values pass the numeric bounds? |
| 15 | Why use a temporary sibling? | It stages output privately on the same filesystem before a verified successful replace. | Write into the existing output and hope to roll back. | How do late validation failures affect readers? |
| 16 | What do atomic rename semantics provide? | On supported local filesystems a successful replacement changes name visibility together. | Promise physical persistence after power loss. | What filesystem evidence would improve the durability claim? |
| 17 | What if a destination reader already opened it? | It can keep the previous handle and see its prior file contents under the supporting filesystem semantics. | Assume replacement edits all open handles. | How can a reader refresh its version? |
| 18 | Can two writers safely use this function concurrently? | They stage separately, but successful publication can overwrite the other's result. The example has no writer coordination. | Assume atomic install implies serialization of workflow or conflict detection. | How might versioned paths help? |
| 19 | Why reject a same-file path? | Replacing the source would destroy the input name or cause misleading artifact ownership. | Compare unnormalized path strings only. | How detect existing hard links? |
| 20 | Can file buffering affect line attribution? | A decoder may read ahead and fail while buffering several logical rows. | Treat every UnicodeDecodeError as having exact logical row attribution. | What can the CLI safely report? |
| 21 | What is a module? | An importable code unit, typically with its own global namespace. | Assume importing a module is equivalent to calling its CLI. | How does sys.modules affect ordinary imports? |
| 22 | What does __init__.py represent? | It initializes a regular package, and can expose a stable public API. | Assume no packages can exist without it. | What is a namespace package? |
| 23 | What is the purpose of __main__.py? | The package's executable module when Python runs it with -m. | Call internal files directly and depend on package-relative imports. | Why test both import and execute? |
| 24 | What does __all__ define? | Intended names for wildcard import and a public surface convention. | Treat it as access control. | Can an internal name still be referenced? |
| 25 | What can shadow a standard-library import? | An identically named module found earlier on the import search path. | Name a scratch local file json.py and expect stdlib always. | What evidence would confirm shadowing? |

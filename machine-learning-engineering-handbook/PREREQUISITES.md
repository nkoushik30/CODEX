# Prerequisites

Know how to navigate folders, edit a source file and run a shell command. Install a maintained CPython 3.12 build for the opening module. Confirm your interpreter with `python --version` and `python -c 'import sys; print(sys.executable)'`. On machines where the launcher is `python3`, use it in the initial environment creation command.

The runtime examples and unit tests require only the standard library. To reproduce the notebook validation in a separate environment, run these commands from the repository root on Bash:

```sh
python -m venv .venv
. .venv/bin/activate
python -m pip install -r requirements-notebook.txt
```

Use that environment for the Python kernel when opening the notebook in an editor. The dependency file records the Linux validation environment for `nbclient` and `ipykernel`. An editor with notebook support or your own notebook frontend is sufficient. To run the notebook headlessly, execute the following from the repository root with the environment active:

```sh
python - <<'PY'
from pathlib import Path
import nbformat
from nbclient import NotebookClient

folder = Path('01-python-programming/python-fundamentals/notebooks').resolve()
notebook = nbformat.read(folder / '01-latency-profile.ipynb', as_version=4)
nbformat.validate(notebook)
NotebookClient(notebook, timeout=30, kernel_name='python3',
               resources={'metadata': {'path': str(folder)}}).execute()
print('Notebook executed')
PY
```

The opening materials use a tiny local fixture and require no accounts, accelerator, AWS infrastructure or training run. Later modules add versioned dependencies as runnable work is written.

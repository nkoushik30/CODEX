# Prerequisites and lab setup

Basic programming and command-line familiarity are enough to start. Refresh Python, Git, HTTP, SQL and probability as needed. A GPU is not required for the early phases; begin with CPU-sized datasets and hosted/free-tier access only after checking limits and privacy terms.

## Local environment

Use a supported Python release, virtual environment, Git and an editor. Pin dependencies with a lockfile or equivalent. Keep notebooks reproducible by recording environment, inputs, seeds where applicable, and execution order. Separate secrets into environment/secret stores; never commit `.env`, tokens, API keys, private datasets or model credentials.

```bash
python3 -m venv .venv
. .venv/bin/activate
python -m pip install --upgrade pip
python --version
```

Framework, CUDA, driver and accelerator compatibility changes frequently. Follow current official installation matrices instead of copying stale commands. Managed APIs and GPU instances may incur costs; set usage limits and budgets first.

## Data and model guardrails

Before downloading or uploading data, review privacy, consent, retention and license. Use synthetic/public data for labs. Do not send confidential or personal information to external model APIs unless approved for that data classification. Record model-card/license details and intended-use limits for weights you use.

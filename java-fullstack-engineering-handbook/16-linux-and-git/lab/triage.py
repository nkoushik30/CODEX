import re
SECRET=re.compile(r'(?i)(password|token|secret|api[_-]?key)=([^\s&]+)')
def redact(text): return SECRET.sub(lambda m:f'{m.group(1)}=[REDACTED]',text)
def parse_pid(value):
    if not value.isdigit() or int(value)<1: raise ValueError('PID must be positive integer')
    return int(value)
def termination_signal(graceful=True): return 'TERM' if graceful else 'KILL'

# Prerequisites and local verification

Start with elementary Java, data structures, terminal navigation and arithmetic. It helps to recognize basic HTTP requests and relational keys. The first phase introduces how these concepts connect in a system. Learn the examples before adopting frameworks or remote infrastructure.

Install a full JDK 21 and Bash. Check `java -version` and `javac -version`. Set `JAVA_HOME` if needed so both refer to the same installation. The opening example has no Java dependency manager because its domain, adapter and verifier use only the Java standard library. From the root run:

```sh
./scripts/verify-foundations.sh
```

The verifier uses `mktemp` and removes the output on exit. On Windows run in WSL with a JDK installed inside WSL, or use a Bash environment that can invoke your JDK. Mermaid diagrams can be viewed in a renderer that supports the fenced blocks. The starter module can be studied offline after checkout. It deploys no cloud services and reads no credentials.

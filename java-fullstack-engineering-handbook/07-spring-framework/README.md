# Spring dependency injection, AOP and MVC

Spring's application context creates beans, resolves dependencies and applies lifecycle processing. Constructor injection makes required collaborators explicit and helps tests build a service without a container. Bean selection depends on type, qualifiers, configuration and conditions. Singleton scope means one bean per container definition, so avoid mutable per-request fields in services. Requests can be handled concurrently. Use `@Configuration` and factory methods for explicit composition when component scanning would hide important choices.

Spring AOP commonly uses proxies to wrap intercepted methods with cross-cutting behavior such as transactions. A call from one method to another on the same target can bypass a proxy in proxy-based configurations. Keep transaction boundaries on externally invoked service methods and verify actual rollback behavior. Spring MVC routes the request through `DispatcherServlet`, handler mapping, argument resolution, validation and return conversion. Filters handle concerns before MVC such as security, while controller advice maps application errors consistently. Draw the order when investigating a status code.

## Interview and revision

Explain why a Spring container testing slice can verify MVC routing without proving a complete deployed transaction and security configuration.

## Practice

Complete the [guided and independent exercises](PRACTICE.md), then compare with the [worked solution](SOLUTIONS.md).

## References

Supporting source locations accessed on 2026-12-08. Reference versions support the cited mechanism areas and do not constitute a verified compatibility matrix for later integration exercises.

- [Spring 6.2.15 IoC introduction](https://raw.githubusercontent.com/spring-projects/spring-framework/v6.2.15/framework-docs/modules/ROOT/pages/core/beans/introduction.adoc)
- [Spring Security 6.5 Servlet architecture](https://raw.githubusercontent.com/spring-projects/spring-security/6.5.x/docs/modules/ROOT/pages/servlet/architecture.adoc)

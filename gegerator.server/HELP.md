# Getting Started

### Reference Documentation
For further reference, please consider the following sections:

* [Official Apache Maven documentation](https://maven.apache.org/guides/index.html)
* [Spring Boot Maven Plugin Reference Guide](https://docs.spring.io/spring-boot/docs/2.6.4/maven-plugin/reference/html/)
* [Create an OCI image](https://docs.spring.io/spring-boot/docs/2.6.4/maven-plugin/reference/html/#build-image)

### Gotchas

* **HTTP/3 will not work out of the box**: the native libraries it needs (`netty-codec-native-quic`, 12 MB) are
  excluded from `spring-boot-starter-webflux` in the `pom.xml`, because the application only serves plain HTTP.
  To use HTTP/3 one day, remove that exclusion first.

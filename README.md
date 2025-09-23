# ⚠️ This starter is not recommended ⚠️

**This starter is not recommended for new Vaadin Flow applications. Instead, visit [start.vaadin.com](https://start.vaadin.com/) to configure and download a Vaadin project that reflects the current best practices.**

---
## Teste Git CLI


👥 Developed and maintained by **@Grupo2**.  
Members:  
-Anilson Mário 110917
-André Sampaio 111610
-Simão Afonso 122642

---

# Running the Project in Development Mode

`mvn spring-boot:run` or just `mvn`

Wait for the application to start

Open http://localhost:8080/ to view the application.

Default credentials are admin@vaadin.com/admin for admin access and
barista@vaadin.com/barista for normal user access.

Note that when running in development mode, the application will not work in IE11.

# Running Integration Tests and Linter

Integration tests are implemented using TestBench. The tests take a couple of minutes to run and are therefore included in a separate profile. We recommend running tests with a production build to minimize the chance of development time toolchains affecting test stability. To run the tests, execute

`mvn verify -Pit,production`

and make sure you have a valid TestBench license installed.

Profile `it` adds the following parameter to run integration tests:
```sh
-Dcom.vaadin.testbench.Parameters.runLocally=chrome

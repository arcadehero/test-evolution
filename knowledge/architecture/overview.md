# Architecture

Generated stack: Java / Gradle / JUnit 5 / Selenide.
The project contains browser tests against the configured application; no API client, mock server or separate API test layer is generated.

## System under test

- SUT — java-spring + typescript-react.
- URL: `https://autotests.ai/stack/backend-java-spring/frontend-typescript-react`.
- Testing model — blackbox: External surface only: checks go through UI flows, product internals are out of reach.
- Test layers:
  - manual — manual checklists
  - ui — browser UI scenarios — generated in this project

## Source map
- Build/dependencies: [build.gradle](../../build.gradle).
- Test modules: [LoginTest.java](../../src/test/java/tests/LoginTest.java), [HomeTest.java](../../src/test/java/tests/HomeTest.java).
- Shared setup/teardown: [src/test/java/tests/BaseTest.java](../../src/test/java/tests/BaseTest.java).
- Page Object conventions: [../pageobjects/style.md](../pageobjects/style.md).
- Lifecycle contract: [lifecycle.md](lifecycle.md).
- Data/environment: [test-data.md](test-data.md).
- Test commands: [../testing/run-tests.md](../testing/run-tests.md).
- Checks placement: [../testing/assertions.md](../testing/assertions.md).
- No remote-farm contract is generated for `embedded`.

## Existing scenarios

Reference IDs, steps and expected outcomes are in the [course scenario map](https://start.qa.guru/js/test-evolution-map.js). The [course generator](https://start.qa.guru/js/test-evolution-gen.js) defines the fluent Java/Selenide form with assertions in tests.
- Successful login.
- Wrong password.
- Unknown username.
- Missing username, missing password, and both fields empty.
- Username and password below their minimum lengths, in separate scenarios.
- Home after login: welcome message and application layout.
- Anonymous home: application layout and absent welcome message.

Canonical test shape — verbatim from this project:

```java
    @Test
    void successfulLoginTest() {
        loginPage.openPage()
                .setUserName(USERNAME)
                .setPassword(PASSWORD)
                .submit()
                .welcomeMessage().shouldHave(text("Welcome, " + USERNAME + "!"));
    }
```

## Checks and synchronization
Assertions stay in tests, using the elements exposed by Page Objects.
Reuse Selenide conditions and their retrying shouldHave/shouldBe checks.
Use one retrying assertion per expected outcome. The login cases have one outcome each. The two home cases explicitly check two distinct outcomes each, in the order defined by the reference. Never prepend weaker precondition checks or repeat a check.
No component-object layer is generated; do not document nonexistent components.

## Configuration and CI
CI template: [Jenkinsfile](../../Jenkinsfile). Its presence does not prove a successful CI run.
Integration files, if present, are templates, not evidence of live TestOps/Jira/Confluence integration.
Do not import the course pack's Gradle wrappers, tags, mock environments or testE2e task: they are not configured in this project.

# Assertions

Canonical: checks stay inline in test bodies against the elements/state the code exposes.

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

## Do
- Assert in the test; reach page state through the exposed elements/methods, not new locators.
- Reuse the framework's retrying conditions; the expected texts come from the test data source.
- Match the reference scenario's ordered steps and check count. For login, keep one terminal assertion. For home, assert both independent outcomes specified by the reference, once each and in order.

## Don't
- No weakened assertions, arbitrary sleeps or expected-text edits to obtain a green run.
- No redundant checks: a retrying assertion already waits for the element state; never prepend visibility checks to a text/state assertion.
- No assertion padding: assert exactly the scenario's expected outcome — no extra visibility checks, no re-verifying page or form state after the terminal assertion.

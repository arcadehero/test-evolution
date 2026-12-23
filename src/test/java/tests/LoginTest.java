package tests;

import org.junit.jupiter.api.Test;

import static com.codeborne.selenide.Condition.text;
import static testdata.TestData.*;

public class LoginTest extends BaseTest {  // тестовый класс
    // Логин валидной парой
    @Test
    void successfulLoginTest() {
        loginPage.openPage()
                .setUserName(USERNAME)
                .setPassword(PASSWORD)
                .submit()
                .welcomeMessage().shouldHave(text("Welcome, " + USERNAME + "!"));
    }

    // Неверный пароль
    @Test
    void wrongPasswordTest() {
        loginPage.openPage()
                .setUserName(USERNAME)
                .setPassword(WRONG_PASSWORD)
                .submitExpectingError()
                .errorMessage().shouldHave(text(WRONG_CREDENTIALS_MESSAGE));
    }

    @Test
    void missingPasswordTest() {
        loginPage.openPage()
                .setUserName(USERNAME)
                .submitExpectingError()
                .errorMessage().shouldHave(text(NO_PASSWORD_MESSAGE));
    }

    @Test
    void wrongUsernameTest() {
        loginPage.openPage()
                .setUserName(NO_SUCH_USERNAME)
                .setPassword(PASSWORD)
                .submitExpectingError()
                .errorMessage().shouldHave(text(WRONG_CREDENTIALS_MESSAGE));
    }

    @Test
    void emptyUsernameTest() {
        loginPage.openPage()
                .setPassword(PASSWORD)
                .submitExpectingError()
                .errorMessage().shouldHave(text(NO_USERNAME_MESSAGE));
    }

    @Test
    void missingCredentialsTest() {
        loginPage.openPage()
                .submitExpectingError()
                .errorMessage().shouldHave(text(NO_CREDENTIALS_MESSAGE));
    }

    @Test
    void shortUsernameTest() {
        loginPage.openPage()
                .setUserName(SHORT_USERNAME)
                .setPassword(PASSWORD)
                .submitExpectingError()
                .errorMessage().shouldHave(text(SHORT_USERNAME_MESSAGE));
    }

    @Test
    void shortPasswordTest() {
        loginPage.openPage()
                .setUserName(USERNAME)
                .setPassword(SHORT_PASSWORD)
                .submitExpectingError()
                .errorMessage().shouldHave(text(SHORT_PASSWORD_MESSAGE));
    }
}

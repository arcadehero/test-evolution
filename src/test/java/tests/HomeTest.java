package tests;

import org.junit.jupiter.api.Test;
import pages.HomePage;

import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Condition.visible;
import static testdata.TestData.PASSWORD;
import static testdata.TestData.USERNAME;

public class HomeTest extends BaseTest {
    private final HomePage homePage = new HomePage();

    @Test
    void homeLayoutAfterLoginTest() {
        loginPage.openPage()
                .setUserName(USERNAME)
                .setPassword(PASSWORD)
                .submit()
                .welcomeMessage().shouldHave(text("Welcome, " + USERNAME + "!"));
        homePage.layout().shouldBe(visible);
    }

    @Test
    void anonymousHomeTest() {
        homePage.openPage()
                .layout().shouldBe(visible);
        homePage.welcomeMessage().shouldNotBe(visible);
    }
}

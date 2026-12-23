package tests;

import com.codeborne.selenide.Configuration;
import com.codeborne.selenide.logevents.SelenideLogger;
import io.qameta.allure.selenide.AllureSelenide;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import pages.*;
import config.ProjectConfig;

import static com.codeborne.selenide.Selenide.closeWebDriver;  // освободить сессию

public class BaseTest {  // общий lifecycle: setup, ресурсы, teardown

    protected static final Logger log = LoggerFactory.getLogger(BaseTest.class);

    protected final LoginPage loginPage = new LoginPage();  // page object'ы теста

    @BeforeAll  // setup: конфигурация браузера на класс
    static void beforeAll() {
        Configuration.baseUrl = ProjectConfig.get("baseUrl");  // адрес тестируемого приложения
        Configuration.browser = ProjectConfig.get("browser");  // браузер прогона
        Configuration.browserSize = ProjectConfig.get("browserSize");  // размер окна
        Configuration.headless = Boolean.parseBoolean(ProjectConfig.get("headless"));  // без видимого окна
        Configuration.timeout = Long.parseLong(ProjectConfig.get("timeout"));  // таймаут ожиданий
        SelenideLogger.addListener("allure", new AllureSelenide());  // скриншот и page source на падении
        log.info("beforeAll: suite configured");
    }

    @AfterEach  // закрытие сессии после теста
    void afterEach() {
        closeWebDriver();  // освободить сессию
        log.info("teardown: browser closed");
    }
}

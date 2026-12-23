package pages;

import com.codeborne.selenide.SelenideElement;
import org.openqa.selenium.TimeoutException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.closeWebDriver;
import static com.codeborne.selenide.Selenide.open;

public class BasePage {  // общая база страниц
    private static final Logger log = LoggerFactory.getLogger(BasePage.class);

    protected SelenideElement el(String testId) {  // элемент по data-testid
        return $("[data-testid=" + testId + "]");
    }

    protected void openInitialPage(String path) {
        try {
            open(path);
        } catch (TimeoutException firstTimeout) {
            log.warn("Повтор открытия {} в новой сессии после таймаута навигации", path, firstTimeout);
            try {
                closeWebDriver();
                open(path);
            } catch (RuntimeException retryFailure) {
                retryFailure.addSuppressed(firstTimeout);
                throw retryFailure;
            }
        }
    }
}

package iscteiul.ista.blackbattleship.selenide.membro1;

import com.codeborne.selenide.Configuration;
import com.codeborne.selenide.logevents.SelenideLogger;
import io.qameta.allure.selenide.AllureSelenide;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.AfterEach;
import java.util.UUID;
import static com.codeborne.selenide.Selenide.closeWebDriver;

/** Configura uma sessão Selenide independente e recolhe eventos para Allure. */
abstract class SelenideTestBase {
    protected String nickname;

    @BeforeEach
    void setUp() {
        Configuration.browser = "chrome";
        Configuration.browserSize = "1920x1080";
        Configuration.timeout = 25000;
        Configuration.headless = false;
        Configuration.browserCapabilities.setCapability("goog:chromeOptions",
                java.util.Map.of("args", java.util.List.of("--lang=en-US")));
        nickname = "BB" + UUID.randomUUID().toString().substring(0, 8);
        SelenideLogger.addListener("AllureSelenide", new AllureSelenide()
                .screenshots(true).savePageSource(true));
    }

    @AfterEach
    void tearDown() {
        try { closeWebDriver(); }
        finally { SelenideLogger.removeListener("AllureSelenide"); }
    }
}

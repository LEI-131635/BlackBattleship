package iscteiul.ista.blackbattleship.selenide.lei_130497.;

import com.codeborne.selenide.Configuration;
import com.codeborne.selenide.Selenide;

import io.qameta.allure.selenide.AllureSelenide;
import com.codeborne.selenide.logevents.SelenideLogger;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.AfterEach;

import java.util.UUID;

import static com.codeborne.selenide.Selenide.*;
import static com.codeborne.selenide.Condition.*;

class SelenideTestBase {

    protected String nickname;

    @BeforeEach
    void setUp() {

        Configuration.browser = "chrome";
        Configuration.browserSize = "1920x1080";
        Configuration.timeout = 10000;

        SelenideLogger.addListener(
                "AllureSelenide",
                new AllureSelenide()
                        .screenshots(true)
                        .savePageSource(true)
        );

        nickname = "BB" + UUID.randomUUID()
                .toString().substring(0, 8);
    }

    /**
     * Fecha a janela de consentimento de cookies,
     * caso esteja visível.
     */
    protected void dismissConsent() {

        try {

            $$("button, [role='button']")
                    .findBy(
                            matchText("(?i)^(reject|reject all|refuse|refuse all|decline|decline all)$")
                    )
                    .click();

            System.out.println(
                    "Janela de consentimento fechada."
            );

        } catch (Exception e) {

            System.out.println(
                    "Janela de consentimento não encontrada."
            );
        }
    }

    @AfterEach
    void tearDown() {
        Selenide.closeWebDriver();
    }
}

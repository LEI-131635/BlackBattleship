package iscteiul.ista.blackbattleship.selenium;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import iscteiul.ista.blackbattleship.selenium.pages.UserStory2;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

/** Teste de aceitação da US02 com Selenium WebDriver. */
class UserStory2Test extends SeleniumTestBase {
    /** Verifica o critério de aceitação da história. */
    @Test
    @DisplayName("US02 — Jogar contra um robot")
    void canPlayAgainstRobot() {
        UserStory2 page = new UserStory2(driver);
        page.startGuestRobotGame(nickname);
        assertTrue(page.matchVisible(), "A partida não iniciou");
        assertTrue(page.robotIdentified(), "A interface não identificou o robot; confirme o nome visível do adversário");
    }
}

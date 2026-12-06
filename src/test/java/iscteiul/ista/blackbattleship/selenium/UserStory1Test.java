package iscteiul.ista.blackbattleship.selenium;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import iscteiul.ista.blackbattleship.selenium.pages.UserStory1;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

/** Teste de aceitação da US01 com Selenium WebDriver. */
class UserStory1Test extends SeleniumTestBase {
    /** Verifica o critério de aceitação da história. */
    @Test
    @DisplayName("US01 — Jogar como convidado")
    void guestCanStartMatch() {
        UserStory1 page = new UserStory1(driver);
        page.startGuestRobotGame(nickname);
        assertTrue(page.guestMatchStarted(), "O convidado não chegou à partida");
    }
}

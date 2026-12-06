package iscteiul.ista.blackbattleship.selenium.membro2;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import iscteiul.ista.blackbattleship.selenium.membro2.pages.UserStory18;

import static org.junit.jupiter.api.Assertions.*;

/** Teste de aceitação da US18 com Selenium. */
class UserStory18Test extends iscteiul.ista.blackbattleship.selenium.membro2.SeleniumTestBase {
    /** Valida o critério de aceitação através da interface gráfica. */
    @Test
    @DisplayName("US18 — Receber armas iniciais (Selenium)")
    void startsWithTwoBigMissiles() {
        UserStory18 page = new UserStory18(driver);
        page.startGuestRobotGame(nickname);
        assertEquals(2, page.initialMissiles(), "Devem existir dois mísseis grandes no início");
    }
}

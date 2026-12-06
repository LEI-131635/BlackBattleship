package iscteiul.ista.blackbattleship.selenium.membro2;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import iscteiul.ista.blackbattleship.selenium.membro2.pages.UserStory8;
import iscteiul.ista.blackbattleship.selenium.membro2.pages.BoardGeometry;

import static org.junit.jupiter.api.Assertions.*;

/** Teste de aceitação da US08 com Selenium. */
class UserStory8Test extends iscteiul.ista.blackbattleship.selenium.membro2.SeleniumTestBase {
    /** Valida o critério de aceitação através da interface gráfica. */
    @Test
    @DisplayName("US08 — Posicionamento automático da frota (Selenium)")
    void fleetIsAutomaticallyPlaced() {
        UserStory8 page = new UserStory8(driver);
        page.startGuestRobotGame(nickname);
        var fleet = page.fleet();
        assertEquals(17, fleet.size(), "A frota deve ocupar 17 células");
        assertTrue(BoardGeometry.validFleet(fleet), "A disposição deve admitir navios de 5, 4, 3, 3 e 2 células");
    }
}

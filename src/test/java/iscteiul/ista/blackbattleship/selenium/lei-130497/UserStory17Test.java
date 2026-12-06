package iscteiul.ista.blackbattleship.selenium.membro2;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import iscteiul.ista.blackbattleship.selenium.membro2.pages.UserStory17;
import iscteiul.ista.blackbattleship.selenium.membro2.pages.BoardGeometry;

import static org.junit.jupiter.api.Assertions.*;

/** Teste de aceitação da US17 com Selenium. */
class UserStory17Test extends iscteiul.ista.blackbattleship.selenium.membro2.SeleniumTestBase {
    /** Valida o critério de aceitação através da interface gráfica. */
    @Test
    @DisplayName("US17 — Utilizar um míssil de grande dimensão (Selenium)")
    void bigMissileHitsCrossAndConsumesAmmo() {
        UserStory17 page = new UserStory17(driver);
        page.startGuestRobotGame(nickname);
        int initial = page.missiles();
        assertTrue(initial > 0, "É necessário um míssil disponível");
        var before = page.shots();
        assertTrue(before.isEmpty(), "O tabuleiro adversário deve estar intacto");
        var actual = page.shootBig(before, 4, 4);
        assertEquals(BoardGeometry.cross(4,4), actual, "O míssil deve atingir cinco células em cruz");
        assertEquals(initial - 1, page.remainingMissiles(initial), "Deve consumir exatamente um míssil");
    }
}

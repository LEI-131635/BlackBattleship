package iscteiul.ista.blackbattleship.selenide.lei_130497;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import iscteiul.ista.blackbattleship.selenide.lei_130497.pages.UserStory8;
import iscteiul.ista.blackbattleship.selenium.membro2.pages.BoardGeometry;

import static org.junit.jupiter.api.Assertions.*;
import static com.codeborne.selenide.Selenide.page;

/** Teste de aceitação da US08 com Selenide. */
class UserStory8Test extends SelenideTestBase {
    /** Valida o critério de aceitação através da interface gráfica. */
    @Test
    @DisplayName("US08 — Posicionamento automático da frota (Selenide)")
    void fleetIsAutomaticallyPlaced() {
        UserStory8 page = page(UserStory8.class);
        page.startGuestRobotGame(nickname);
        var fleet = page.fleet();
        assertEquals(17, fleet.size(), "A frota deve ocupar 17 células");
        assertTrue(BoardGeometry.validFleet(fleet), "A disposição deve admitir navios de 5, 4, 3, 3 e 2 células");
    }
}

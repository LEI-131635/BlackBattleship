package iscteiul.ista.blackbattleship.selenide.membro1;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import iscteiul.ista.blackbattleship.selenide.membro1.pages.UserStory1;
import java.util.List;
import static com.codeborne.selenide.Selenide.page;
import static org.junit.jupiter.api.Assertions.*;

/** Teste de aceitação da US01 com Selenide. */
class UserStory1Test extends SelenideTestBase {
    /** Verifica o critério de aceitação da história. */
    @Test
    @DisplayName("US01 — Jogar como convidado (Selenide)")
    void guestCanStartMatch() {
        UserStory1 page = page(UserStory1.class);
        page.startGuestRobotGame(nickname);
        assertTrue(page.guestMatchStarted(), "O convidado não chegou à partida");
    }
}

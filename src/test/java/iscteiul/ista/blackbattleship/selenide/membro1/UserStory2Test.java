package iscteiul.ista.blackbattleship.selenide.membro1;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import iscteiul.ista.blackbattleship.selenide.membro1.pages.UserStory2;
import java.util.List;
import static com.codeborne.selenide.Selenide.page;
import static org.junit.jupiter.api.Assertions.*;

/** Teste de aceitação da US02 com Selenide. */
class UserStory2Test extends SelenideTestBase {
    /** Verifica o critério de aceitação da história. */
    @Test
    @DisplayName("US02 — Jogar contra um robot (Selenide)")
    void canPlayAgainstRobot() {
        UserStory2 page = page(UserStory2.class);
        page.startGuestRobotGame(nickname);
        assertTrue(page.matchVisible(), "A partida não iniciou");
        assertTrue(page.robotIdentified(), "A interface não identificou o robot; confirme o nome visível do adversário");
    }
}

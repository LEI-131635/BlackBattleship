package iscteiul.ista.blackbattleship.selenide.membro1;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import iscteiul.ista.blackbattleship.selenide.membro1.pages.UserStory7;
import java.util.List;
import static com.codeborne.selenide.Selenide.page;
import static org.junit.jupiter.api.Assertions.*;

/** Teste de aceitação da US07 com Selenide. */
class UserStory7Test extends SelenideTestBase {
    /** Verifica o critério de aceitação da história. */
    @Test
    @DisplayName("US07 — Visualizar o tabuleiro adversário (Selenide)")
    void opponentBoardHasTenByTenCells() {
        UserStory7 page = page(UserStory7.class);
        page.startGuestRobotGame(nickname);
        List<Integer> rows = page.opponentRows();
        assertEquals(10, rows.size(), "Número de linhas do tabuleiro adversário");
        assertTrue(rows.stream().allMatch(n -> n == 10), "Cada linha deve ter 10 células");
    }
}

package iscteiul.ista.blackbattleship.selenide.membro1;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import iscteiul.ista.blackbattleship.selenide.membro1.pages.UserStory6;
import java.util.List;
import static com.codeborne.selenide.Selenide.page;
import static org.junit.jupiter.api.Assertions.*;

/** Teste de aceitação da US06 com Selenide. */
class UserStory6Test extends SelenideTestBase {
    /** Verifica o critério de aceitação da história. */
    @Test
    @DisplayName("US06 — Visualizar o tabuleiro próprio (Selenide)")
    void ownBoardHasTenByTenCells() {
        UserStory6 page = page(UserStory6.class);
        page.startGuestRobotGame(nickname);
        List<Integer> rows = page.ownRows();
        assertEquals(10, rows.size(), "Número de linhas do tabuleiro próprio");
        assertTrue(rows.stream().allMatch(n -> n == 10), "Cada linha deve ter 10 células");
    }
}

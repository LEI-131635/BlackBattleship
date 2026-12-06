package iscteiul.ista.blackbattleship.selenium;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import iscteiul.ista.blackbattleship.selenium.pages.UserStory7;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

/** Teste de aceitação da US07 com Selenium WebDriver. */
class UserStory7Test extends SeleniumTestBase {
    /** Verifica o critério de aceitação da história. */
    @Test
    @DisplayName("US07 — Visualizar o tabuleiro adversário")
    void opponentBoardHasTenByTenCells() {
        UserStory7 page = new UserStory7(driver);
        page.startGuestRobotGame(nickname);
        List<Integer> rows = page.opponentRows();
        assertEquals(10, rows.size(), "Número de linhas do tabuleiro adversário");
        assertTrue(rows.stream().allMatch(n -> n == 10), "Cada linha deve ter 10 células");
    }
}

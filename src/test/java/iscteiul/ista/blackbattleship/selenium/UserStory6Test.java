package iscteiul.ista.blackbattleship.selenium;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import iscteiul.ista.blackbattleship.selenium.pages.UserStory6;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

/** Teste de aceitação da US06 com Selenium WebDriver. */
class UserStory6Test extends SeleniumTestBase {
    /** Verifica o critério de aceitação da história. */
    @Test
    @DisplayName("US06 — Visualizar o tabuleiro próprio")
    void ownBoardHasTenByTenCells() {
        UserStory6 page = new UserStory6(driver);
        page.startGuestRobotGame(nickname);
        List<Integer> rows = page.ownRows();
        assertEquals(10, rows.size(), "Número de linhas do tabuleiro próprio");
        assertTrue(rows.stream().allMatch(n -> n == 10), "Cada linha deve ter 10 células");
    }
}

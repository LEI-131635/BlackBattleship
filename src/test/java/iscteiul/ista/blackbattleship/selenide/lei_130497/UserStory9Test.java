package iscteiul.ista.blackbattleship.selenide.lei_130497;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import iscteiul.ista.blackbattleship.selenide.lei_130497.pages.UserStory9;
import iscteiul.ista.blackbattleship.selenium.membro2.pages.BoardGeometry.Cell;
import java.util.Set;
import static org.junit.jupiter.api.Assertions.*;
import static com.codeborne.selenide.Selenide.page;

/** Teste de aceitação da US09 com Selenide. */
class UserStory9Test extends SelenideTestBase {
    /** Valida o critério de aceitação através da interface gráfica. */
    @Test
    @DisplayName("US09 — Disparar sobre o adversário (Selenide)")
    void canFireAtOpponent() {
        UserStory9 page = page(UserStory9.class);
        page.startGuestRobotGame(nickname);
        var before = page.shots();
        assertTrue(before.isEmpty(), "O tabuleiro adversário deve estar intacto");
        var actual = page.shoot(before, 4, 4);
        assertEquals(Set.of(new Cell(4,4)), actual, "O disparo simples deve marcar apenas a célula alvo");
    }
}

package iscteiul.ista.blackbattleship.selenide.lei_130497;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import iscteiul.ista.blackbattleship.selenide.lei_130497.pages.UserStory18;

import static org.junit.jupiter.api.Assertions.*;
import static com.codeborne.selenide.Selenide.page;

/** Teste de aceitação da US18 com Selenide. */
class UserStory18Test extends SelenideTestBase {
    /** Valida o critério de aceitação através da interface gráfica. */
    @Test
    @DisplayName("US18 — Receber armas iniciais (Selenide)")
    void startsWithTwoBigMissiles() {
        UserStory18 page = page(UserStory18.class);
        page.startGuestRobotGame(nickname);
        assertEquals(2, page.initialMissiles(), "Devem existir dois mísseis grandes no início");
    }
}

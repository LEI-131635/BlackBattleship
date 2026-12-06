package iscteiul.ista.blackbattleship.selenide.membro1.pages;

import java.util.List;
import static iscteiul.ista.blackbattleship.selenium.pages.BattleshipLocators.*;

/** US07 — Visualizar o tabuleiro adversário. */
public class UserStory7 extends BattleshipPage {
    /** @return quantidade de células jogáveis em cada linha do tabuleiro adversário */
    public List<Integer> opponentRows() { return rowSizes(opponentBoard); }
}

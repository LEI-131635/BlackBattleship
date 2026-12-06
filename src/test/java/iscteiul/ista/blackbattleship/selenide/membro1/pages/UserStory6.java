package iscteiul.ista.blackbattleship.selenide.membro1.pages;

import java.util.List;
import static iscteiul.ista.blackbattleship.selenium.pages.BattleshipLocators.*;

/** US06 — Visualizar o tabuleiro próprio. */
public class UserStory6 extends BattleshipPage {
    /** @return quantidade de células jogáveis em cada linha do tabuleiro próprio */
    public List<Integer> ownRows() { return rowSizes(ownBoard); }
}

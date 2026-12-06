package iscteiul.ista.blackbattleship.selenide.lei_130497.pages;

import java.util.Set;
import iscteiul.ista.blackbattleship.selenium.membro2.pages.BoardGeometry.Cell;
import static iscteiul.ista.blackbattleship.selenium.membro2.pages.BattleshipLocators.*;

/** Page Object da US08: Posicionamento automático da frota. */
public class UserStory8 extends BattleshipPage {
    /** Devolve a frota visível no tabuleiro próprio. */
    public Set<Cell> fleet() { return com.codeborne.selenide.Selenide.Wait().until(d -> {
            Set<Cell> cells = marked(ownBoard, SHIP);
            return cells.isEmpty() ? null : cells;
        }); }
}

package iscteiul.ista.blackbattleship.selenium.membro2.pages;

import java.util.Set;
import iscteiul.ista.blackbattleship.selenium.membro2.pages.BoardGeometry.Cell;
import static iscteiul.ista.blackbattleship.selenium.membro2.pages.BattleshipLocators.*;

/** Page Object da US08: Posicionamento automático da frota. */
public class UserStory8 extends BattleshipPage {
    /** @param driver navegador do teste */
    public UserStory8(org.openqa.selenium.WebDriver driver) { super(driver); }
    /** Devolve a frota visível no tabuleiro próprio. */
    public Set<Cell> fleet() { return wait.until(d -> {
            Set<Cell> cells = marked(OWN_BOARD, SHIP);
            return cells.isEmpty() ? null : cells;
        }); }
}

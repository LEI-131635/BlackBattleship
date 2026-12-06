package iscteiul.ista.blackbattleship.selenium.membro2.pages;

import java.util.Set;
import iscteiul.ista.blackbattleship.selenium.membro2.pages.BoardGeometry.Cell;
import static iscteiul.ista.blackbattleship.selenium.membro2.pages.BattleshipLocators.*;

/** Page Object da US09: Disparar sobre o adversário. */
public class UserStory9 extends BattleshipPage {
    /** @param driver navegador do teste */
    public UserStory9(org.openqa.selenium.WebDriver driver) { super(driver); }
    /** Devolve as células já atacadas. */
    public Set<Cell> shots() { return marked(OPPONENT_BOARD, SHOT); }
    /** Efetua o disparo normal e aguarda o resultado. */
    public Set<Cell> shoot(Set<Cell> before, int row, int col) {
        selectSimpleMissile();
        fireAt(row,col);
        return awaitShot(before, Set.of(new Cell(row,col)));
    }
}

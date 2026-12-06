package iscteiul.ista.blackbattleship.selenium.membro2.pages;

import java.util.Set;
import iscteiul.ista.blackbattleship.selenium.membro2.pages.BoardGeometry.Cell;
import static iscteiul.ista.blackbattleship.selenium.membro2.pages.BattleshipLocators.*;

/** Page Object da US17: Utilizar um míssil de grande dimensão. */
public class UserStory17 extends BattleshipPage {
    /** @param driver navegador do teste */
    public UserStory17(org.openqa.selenium.WebDriver driver) { super(driver); }
    /** Devolve o número de mísseis grandes. */
    public int missiles() { return ammo(); }
    /** Devolve as células já atacadas. */
    public Set<Cell> shots() { return marked(OPPONENT_BOARD, SHOT); }
    /** Dispara um míssil grande no alvo e aguarda o resultado em cruz. */
    public Set<Cell> shootBig(Set<Cell> before, int row, int col) {
        selectBigMissile();
        fireAt(row,col);
        return awaitShot(before, BoardGeometry.cross(row,col));
    }
    /** Aguarda o consumo do míssil e devolve a quantidade atual. */
    public int remainingMissiles(int previous) { return awaitAmmoChange(previous); }
}

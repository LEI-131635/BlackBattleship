package iscteiul.ista.blackbattleship.selenium.pages;

import org.openqa.selenium.WebDriver;
import java.util.List;
import static iscteiul.ista.blackbattleship.selenium.pages.BattleshipLocators.*;

/** US07 — Visualizar o tabuleiro adversário. */
public class UserStory7 extends BattleshipPage {
    /** @param driver navegador utilizado pelo teste */
    public UserStory7(WebDriver driver) { super(driver); }

    /** @return quantidade de células jogáveis em cada linha do tabuleiro adversário */
    public List<Integer> opponentRows() { return rowSizes(OPPONENT_BOARD); }
}

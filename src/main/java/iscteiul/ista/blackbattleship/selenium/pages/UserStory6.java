package iscteiul.ista.blackbattleship.selenium.pages;

import org.openqa.selenium.WebDriver;
import java.util.List;
import static iscteiul.ista.blackbattleship.selenium.pages.BattleshipLocators.*;

/** US06 — Visualizar o tabuleiro próprio. */
public class UserStory6 extends BattleshipPage {
    /** @param driver navegador utilizado pelo teste */
    public UserStory6(WebDriver driver) { super(driver); }

    /** @return quantidade de células jogáveis em cada linha do tabuleiro próprio */
    public List<Integer> ownRows() { return rowSizes(OWN_BOARD); }
}

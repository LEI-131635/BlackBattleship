package iscteiul.ista.blackbattleship.selenium.pages;

import org.openqa.selenium.WebDriver;
import java.util.List;
import static iscteiul.ista.blackbattleship.selenium.pages.BattleshipLocators.*;

/** US01 — Jogar como convidado. */
public class UserStory1 extends BattleshipPage {
    /** @param driver navegador utilizado pelo teste */
    public UserStory1(WebDriver driver) { super(driver); }

    /** @return verdadeiro se a partida foi aberta sem autenticação explícita */
    public boolean guestMatchStarted() { return matchVisible(); }
}

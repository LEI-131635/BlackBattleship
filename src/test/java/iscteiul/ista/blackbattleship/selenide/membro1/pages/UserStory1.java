package iscteiul.ista.blackbattleship.selenide.membro1.pages;

import java.util.List;
import static iscteiul.ista.blackbattleship.selenium.pages.BattleshipLocators.*;

/** US01 — Jogar como convidado. */
public class UserStory1 extends BattleshipPage {
    /** @return verdadeiro se a partida foi aberta sem autenticação explícita */
    public boolean guestMatchStarted() { return matchVisible(); }
}

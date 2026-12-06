package iscteiul.ista.blackbattleship.selenium.membro2.pages;

/** Page Object da US18: Receber armas iniciais. */
public class UserStory18 extends BattleshipPage {
    /** @param driver navegador do teste */
    public UserStory18(org.openqa.selenium.WebDriver driver) { super(driver); }
    /** Devolve a quantidade inicial de mísseis grandes indicada pela interface. */
    public int initialMissiles() { return ammo(); }
}

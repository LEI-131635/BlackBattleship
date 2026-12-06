package iscteiul.ista.blackbattleship.selenium.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import java.util.List;
import static iscteiul.ista.blackbattleship.selenium.pages.BattleshipLocators.*;

/** US02 — Jogar contra um robot. */
public class UserStory2 extends BattleshipPage {
    /** @param driver navegador utilizado pelo teste */
    public UserStory2(WebDriver driver) { super(driver); }

    /** @return verdadeiro quando a área do adversário identifica o robot */
    /*public boolean robotIdentified() {
        String pattern = System.getProperty("battleship.robotNameRegex", ROBOT_NAME);
        return opponentText().matches(pattern);
    } */

    public boolean robotIdentified() {
        String pattern = System.getProperty(
                "battleship.robotNameRegex", ROBOT_NAME
        );

        return wait.until(d ->
                d.findElement(By.tagName("body"))
                        .getText()
                        .matches(pattern)
        );
    }
}

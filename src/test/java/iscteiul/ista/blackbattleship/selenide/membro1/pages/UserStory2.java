package iscteiul.ista.blackbattleship.selenide.membro1.pages;

import static com.codeborne.selenide.Selenide.*;
import static com.codeborne.selenide.Condition.*;
import static iscteiul.ista.blackbattleship.selenium.pages.BattleshipLocators.*;

import java.time.Duration;

/**
 * US02 — Jogar contra um robot.
 */
public class UserStory2 extends BattleshipPage {

    /**
     * Verifica se o robot é identificado na interface.
     *
     * @return true se o nome do robot estiver presente.
     */
    public boolean robotIdentified() {
        String pattern = System.getProperty(
                "battleship.robotNameRegex", ROBOT_NAME
        );

        $("body").shouldHave(
                matchText(pattern),
                Duration.ofSeconds(10)
        );

        return $("body").getText().matches(pattern);
    }
}
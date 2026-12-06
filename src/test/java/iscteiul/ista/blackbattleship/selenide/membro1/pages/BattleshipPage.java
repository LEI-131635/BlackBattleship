package iscteiul.ista.blackbattleship.selenide.membro1.pages;

import com.codeborne.selenide.SelenideElement;
import org.openqa.selenium.support.FindBy;
import java.util.List;
import static com.codeborne.selenide.Selenide.*;
import static com.codeborne.selenide.Condition.*;
import static iscteiul.ista.blackbattleship.selenium.pages.BattleshipLocators.*;
import com.codeborne.selenide.WebDriverRunner;
import org.openqa.selenium.By;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;
import java.time.Duration;

/** Page Object comum dos cenários Selenide, inicializado por Selenide.page(). */
public class BattleshipPage {
    @FindBy(css = OWN_BOARD)
    protected SelenideElement ownBoard;
    @FindBy(css = OPPONENT_BOARD)
    protected SelenideElement opponentBoard;
    @FindBy(css = OPPONENT)
    protected SelenideElement opponent;

    /** Abre o jogo no modo robot sem efetuar autenticação. */
    public void startGuestRobotGame(String nickname) {
        open(URL);

        acceptCookies();
        Wait().until(d -> {
            SelenideElement cookie = $$x(COOKIES).findBy(visible);
            if (cookie.isDisplayed() && cookie.isEnabled()) cookie.click();
            return $$x(PLAY_ROBOT).findBy(visible).isDisplayed();
        });
        $$x(PLAY_ROBOT).findBy(visible).shouldBe(enabled).scrollIntoCenter().click();
        SelenideElement input = $$(NICKNAME).findBy(visible);
        Wait().until(d -> matchVisible() || input.isDisplayed());
        if (!matchVisible() && input.isDisplayed()) {
            input.setValue(nickname);
            SelenideElement confirm = $$x(CONFIRM).findBy(visible);
            if (confirm.isDisplayed() && confirm.isEnabled()) confirm.click();
            else input.pressEnter();
        }
        Wait().until(d -> matchVisible());
    }

    /** @return verdadeiro quando os tabuleiros estão visíveis e têm células */
    public boolean matchVisible() {
        return ownBoard.isDisplayed() && opponentBoard.isDisplayed()
                && !ownBoard.findAll(CELL).isEmpty() && !opponentBoard.findAll(CELL).isEmpty();
    }

    /** @return texto visível do adversário */
    protected String opponentText() {
        return Wait().until(d -> {
            String text = opponent.shouldBe(visible).getText();
            return text.isBlank() ? null : text;
        });
    }

    /** Obtém as dimensões das linhas jogáveis. */
    protected List<Integer> rowSizes(SelenideElement board) {
        return board.shouldBe(visible).findAll("tr").stream()
                .map(row -> row.findAll(CELL).size()).filter(n -> n > 0).toList();
    }

    public void acceptCookies() {
        try {
            WebDriverWait cookieWait = new WebDriverWait(
                    WebDriverRunner.getWebDriver(),
                    Duration.ofSeconds(5)
            );

            cookieWait.until(
                    ExpectedConditions.elementToBeClickable(
                            By.cssSelector(COOKIES)
                    )
            ).click();

        } catch (TimeoutException e) {
            // Consentimento não apresentado ou botão não encontrado.
        }
    }
}

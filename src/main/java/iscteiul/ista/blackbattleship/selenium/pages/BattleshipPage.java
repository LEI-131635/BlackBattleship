package iscteiul.ista.blackbattleship.selenium.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;
import java.util.List;
import static iscteiul.ista.blackbattleship.selenium.pages.BattleshipLocators.*;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.support.ui.ExpectedConditions;

/** Operações comuns aos cenários Selenium, sem asserções JUnit. */
public class BattleshipPage {
    protected final WebDriver driver;
    protected final WebDriverWait wait;

    /** @param driver navegador utilizado pelo teste */
    public BattleshipPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(25));
        this.wait.ignoring(StaleElementReferenceException.class);
    }

    /** Abre a página inicial e seleciona o modo robot sem efetuar autenticação. */
    public void startGuestRobotGame(String nickname) {
        driver.get(URL);

        acceptCookies();

        WebElement play = wait.until(d -> {
            WebElement button = firstVisible(By.xpath(PLAY_ROBOT));

            return button != null && button.isEnabled()
                    ? button : null;
        });

        play.click();

        wait.until(d -> matchVisible() ||
                firstVisible(By.cssSelector(NICKNAME)) != null);

        if (!matchVisible()) {
            WebElement input = firstVisible(By.cssSelector(NICKNAME));

            if (input != null) {
                input.clear();
                input.sendKeys(nickname);

                WebElement confirm = firstVisible(By.xpath(CONFIRM));

                if (confirm != null && confirm.isEnabled()) {
                    confirm.click();
                } else {
                    input.sendKeys(Keys.ENTER);
                }
            }
        }

        wait.until(d -> matchVisible());
    }

    /** @return verdadeiro quando os dois tabuleiros contêm células visíveis */
    public boolean matchVisible() {
        return hasCells(OWN_BOARD) && hasCells(OPPONENT_BOARD);
    }

    /** @return texto da área pública do adversário */
    protected String opponentText() {
        return wait.until(d -> {
            WebElement e = firstVisible(By.cssSelector(OPPONENT));
            return e != null && !e.getText().isBlank() ? e.getText() : null;
        });
    }

    /** Obtém o número de células jogáveis de cada linha do tabuleiro. */
    protected List<Integer> rowSizes(String selector) {
        WebElement board = wait.until(d -> firstVisible(By.cssSelector(selector)));
        return board.findElements(By.cssSelector("tr")).stream()
                .map(row -> row.findElements(By.cssSelector(CELL)).size())
                .filter(size -> size > 0).toList();
    }

    private boolean hasCells(String selector) {
        WebElement board = firstVisible(By.cssSelector(selector));
        return board != null && !board.findElements(By.cssSelector(CELL)).isEmpty();
    }

    private WebElement firstVisible(By by) {
        return driver.findElements(by).stream().filter(WebElement::isDisplayed)
                .findFirst().orElse(null);
    }

    public void acceptCookies() {
        try {
            WebDriverWait cookieWait =
                    new WebDriverWait(driver, Duration.ofSeconds(5));

            cookieWait.until(
                    ExpectedConditions.elementToBeClickable(
                            By.cssSelector(COOKIES)
                    )
            ).click();

        } catch (TimeoutException e) {
            // A janela de consentimento não apareceu
            // ou o botão não foi encontrado.
        }
    }
}

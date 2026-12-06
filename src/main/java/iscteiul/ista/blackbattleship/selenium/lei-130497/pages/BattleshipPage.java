package iscteiul.ista.blackbattleship.selenium.membro2.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.ElementClickInterceptedException;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;
import java.util.Set;
import java.util.HashSet;

import iscteiul.ista.blackbattleship.selenium.membro2.pages.BoardGeometry.Cell;

import static iscteiul.ista.blackbattleship.selenium.membro2.pages.BattleshipLocators.*;

/** Operações comuns aos cenários Selenium, sem asserções JUnit. */
public class BattleshipPage {

    protected final WebDriver driver;
    protected final WebDriverWait wait;

    public BattleshipPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(25));
        this.wait.ignoring(StaleElementReferenceException.class);
    }

    /** Abre a página inicial e seleciona o modo robot sem efetuar autenticação. */
    public void startGuestRobotGame(String nickname) {

        driver.get(URL);
        // Tratar popup de consentimento, caso apareça.
        try {
            WebDriverWait cookieWait = new WebDriverWait(driver, Duration.ofSeconds(10));

            WebElement cookies = cookieWait.until(d -> {
                List<WebElement> buttons = d.findElements(By.xpath(
                        "//button | //*[@role='button']"
                ));

                return buttons.stream()
                        .filter(WebElement::isDisplayed)
                        .filter(WebElement::isEnabled)
                        .filter(button -> {
                            String text = button.getText().trim().toLowerCase();
                            return text.contains("accept")
                                    || text.contains("consent")
                                    || text.contains("agree")
                                    || text.contains("reject")
                                    || text.contains("decline")
                                    || text.contains("necessary");
                        })
                        .findFirst()
                        .orElse(null);
            });

            safeClick(cookies);

        } catch (org.openqa.selenium.TimeoutException e) {
            System.out.println("Não foi encontrado um botão de consentimento.");
        }

        // Esperar pelo botão de iniciar jogo.
        WebElement play = wait.until(d -> {
            WebElement button = firstVisible(By.xpath(PLAY_ROBOT));
            return button != null && button.isEnabled() ? button : null;
        });

        safeClick(play);

        // Esperar pelo formulário ou pelo início do jogo.
        wait.until(d ->
                matchVisible() ||
                        firstVisible(By.cssSelector(NICKNAME)) != null
        );

        if (!matchVisible()) {

            // Esperar que o campo esteja realmente visível e disponível.
            WebElement input = wait.until(
                    ExpectedConditions.elementToBeClickable(
                            By.cssSelector(NICKNAME)
                    )
            );

            input.clear();
            input.sendKeys(nickname);

            // Confirmar o formulário.
            WebElement confirm = firstVisible(By.xpath(CONFIRM));

            if (confirm != null && confirm.isDisplayed() && confirm.isEnabled()) {
                safeClick(confirm);
            } else {
                input.sendKeys(Keys.ENTER);
            }
        }

        // Esperar que os dois tabuleiros estejam carregados.
        wait.until(d -> matchVisible());
    }

    /** Executa um clique com espera e scroll. */
    private void safeClick(WebElement element) {

        wait.until(d -> element.isDisplayed() && element.isEnabled());

        ((JavascriptExecutor) driver).executeScript(
                "arguments[0].scrollIntoView({block:'center', inline:'center'});",
                element
        );

        wait.until(d -> {
            try {
                return element.isDisplayed() && element.isEnabled();
            } catch (StaleElementReferenceException e) {
                return false;
            }
        });

        try {
            element.click();
        } catch (ElementClickInterceptedException e) {

            ((JavascriptExecutor) driver).executeScript(
                    "arguments[0].scrollIntoView({block:'center'});",
                    element
            );

            wait.until(ExpectedConditions.elementToBeClickable(element)).click();
        }
    }

    /** @return verdadeiro quando os dois tabuleiros contêm células visíveis */
    public boolean matchVisible() {
        return hasCells(OWN_BOARD) && hasCells(OPPONENT_BOARD);
    }

    private boolean hasCells(String selector) {
        WebElement board = firstVisible(By.cssSelector(selector));
        return board != null &&
                !board.findElements(By.cssSelector(CELL)).isEmpty();
    }

    private WebElement firstVisible(By by) {
        return driver.findElements(by).stream()
                .filter(WebElement::isDisplayed)
                .findFirst()
                .orElse(null);
    }

    /** Aguarda um tabuleiro de 10 por 10 e devolve as suas células por linha. */
    protected List<List<WebElement>> grid(String selector) {
        return wait.until(d -> {
            WebElement board = firstVisible(By.cssSelector(selector));
            if (board == null) return null;

            List<List<WebElement>> rows = board.findElements(By.cssSelector("tr"))
                    .stream()
                    .map(row -> row.findElements(By.cssSelector(CELL)))
                    .filter(row -> !row.isEmpty())
                    .toList();

            return rows.size() == 10 &&
                    rows.stream().allMatch(row -> row.size() == 10)
                    ? rows : null;
        });
    }

    /** Lê as posições com indicadores visíveis. */
    protected Set<Cell> marked(String board, String marker) {
        var rows = grid(board);
        Set<Cell> result = new HashSet<>();

        for (int r = 0; r < 10; r++) {
            for (int c = 0; c < 10; c++) {
                if (rows.get(r).get(c)
                        .findElements(By.cssSelector(marker))
                        .stream()
                        .anyMatch(WebElement::isDisplayed)) {
                    result.add(new Cell(r, c));
                }
            }
        }

        return result;
    }

    /** Lê o número visível de mísseis grandes disponíveis. */
    protected int ammo() {
        return wait.until(d -> {
            WebElement weapon = firstVisible(By.cssSelector(BIG_MISSILE));
            if (weapon == null) return null;

            return weapon.findElements(By.cssSelector(AMMO))
                    .stream()
                    .filter(WebElement::isDisplayed)
                    .map(WebElement::getText)
                    .map(String::trim)
                    .filter(t -> t.matches("[0-9]+"))
                    .map(Integer::parseInt)
                    .findFirst()
                    .orElse(null);
        });
    }

    /** Espera pelo controlo de turno. */
    protected void awaitTurn() {
        if (!TURN.isBlank()) {
            wait.until(d -> firstVisible(By.cssSelector(TURN)) != null);
        }
    }

    /** Seleciona o disparo normal. */
    protected void selectSimpleMissile() {
        awaitTurn();

        WebElement simple = firstVisible(By.cssSelector(SIMPLE_MISSILE));

        if (simple != null) {
            wait.until(d -> simple.isEnabled());
            safeClick(simple);
        }
    }

    /** Seleciona o míssil grande. */
    protected void selectBigMissile() {
        awaitTurn();

        WebElement weapon = wait.until(d -> {
            WebElement element = firstVisible(By.cssSelector(BIG_MISSILE));
            return element != null && element.isEnabled() ? element : null;
        });

        safeClick(weapon);
    }

    /** Clica uma vez na célula indicada do tabuleiro adversário. */
    protected void fireAt(int row, int col) {
        awaitTurn();

        WebElement target = wait.until(d -> {
            WebElement cell = grid(OPPONENT_BOARD).get(row).get(col);
            return cell.isDisplayed() && cell.isEnabled() ? cell : null;
        });

        safeClick(target);
    }

    /** Aguarda o resultado visual do ataque. */
    protected Set<Cell> awaitShot(Set<Cell> before, Set<Cell> expected) {
        return wait.until(d -> {
            Set<Cell> after = marked(OPPONENT_BOARD, SHOT);
            after.removeAll(before);

            return after.containsAll(expected) ? after : null;
        });
    }

    /** Aguarda uma alteração na quantidade de mísseis. */
    protected int awaitAmmoChange(int previous) {
        return wait.until(d -> {
            int current = ammo();
            return current != previous ? current : null;
        });
    }
}

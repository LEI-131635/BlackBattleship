package iscteiul.ista.blackbattleship.selenide.lei_130497.pages;

import com.codeborne.selenide.SelenideElement;
import org.openqa.selenium.support.FindBy;
import java.util.List;
import java.util.Set;
import java.util.HashSet;
import iscteiul.ista.blackbattleship.selenium.membro2.pages.BoardGeometry.Cell;
import static com.codeborne.selenide.Selenide.*;
import static com.codeborne.selenide.Condition.*;
import static iscteiul.ista.blackbattleship.selenium.membro2.pages.BattleshipLocators.*;

/** Page Object comum dos cenários Selenide, inicializado por Selenide.page(). */
public class BattleshipPage {
    @FindBy(css = OWN_BOARD)
    protected SelenideElement ownBoard;
    @FindBy(css = OPPONENT_BOARD)
    protected SelenideElement opponentBoard;

    /** Abre o jogo no modo robot sem efetuar autenticação. */
    public void startGuestRobotGame(String nickname) {
        open(URL);
        Wait().until(d -> {
            SelenideElement cookie = $$x(COOKIES).findBy(visible);
            if (cookie.isDisplayed() && cookie.isEnabled()) cookie.click();
            return $$x(PLAY_ROBOT).findBy(visible).isDisplayed();
        });
        $$x(PLAY_ROBOT).findBy(visible).shouldBe(enabled).scrollIntoView(true).click();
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



    @FindBy(css = BIG_MISSILE)
    protected SelenideElement bigMissile;

    /** Obtém as dez linhas jogáveis com dez células cada. */
    protected List<List<SelenideElement>> grid(SelenideElement board) {
        board.shouldBe(visible);
        return Wait().until(d -> {
            var rows = board.findAll("tr").stream()
                    .map(row -> row.findAll(CELL).stream().toList())
                    .filter(row -> !row.isEmpty()).toList();
            return rows.size() == 10 && rows.stream().allMatch(row -> row.size() == 10) ? rows : null;
        });
    }

    /** Lê as posições com indicadores visíveis. */
    protected Set<Cell> marked(SelenideElement board, String marker) {
        var rows = grid(board);
        Set<Cell> result = new HashSet<>();
        for (int r = 0; r < 10; r++) {
            for (int c = 0; c < 10; c++) {
                if (rows.get(r).get(c).findAll(marker).stream()
                        .anyMatch(SelenideElement::isDisplayed)) result.add(new Cell(r,c));
            }
        }
        return result;
    }

    /** Lê o indicador público da quantidade de mísseis. */
    protected int ammo() {
        SelenideElement badge = bigMissile.shouldBe(visible).$(AMMO).shouldBe(visible);
        return Wait().until(d -> {
            String text = badge.getText().trim();
            return text.matches("[0-9]+") ? Integer.parseInt(text) : null;
        });
    }

    /** Aguarda o turno quando o localizador foi configurado. */
    protected void awaitTurn() {
        if (!TURN.isBlank()) $(TURN).shouldBe(visible);
    }

    /** Seleciona explicitamente o disparo normal, se houver um botão próprio. */
    protected void selectSimpleMissile() {
        awaitTurn();
        SelenideElement simple = $$(SIMPLE_MISSILE).findBy(visible);
        if (simple.isDisplayed()) simple.shouldBe(enabled).click();
    }

    /** Seleciona o míssil grande. */
    protected void selectBigMissile() {
        awaitTurn();
        bigMissile.shouldBe(visible, enabled).click();
    }

    /** Clica uma vez na célula indicada. */
    protected void fireAt(int row, int col) {
        awaitTurn();
        grid(opponentBoard).get(row).get(col).shouldBe(visible, enabled).click();
    }

    /** Aguarda as marcas esperadas e devolve as novas posições atingidas. */
    protected Set<Cell> awaitShot(Set<Cell> before, Set<Cell> expected) {
        return Wait().until(d -> {
            Set<Cell> after = marked(opponentBoard, SHOT);
            after.removeAll(before);
            return after.containsAll(expected) ? after : null;
        });
    }

    /** Aguarda a alteração da quantidade de mísseis. */
    protected int awaitAmmoChange(int previous) {
        return Wait().until(d -> { int current = ammo(); return current != previous ? current : null; });
    }
}

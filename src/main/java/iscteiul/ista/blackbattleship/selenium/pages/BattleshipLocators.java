package iscteiul.ista.blackbattleship.selenium.pages;

/** Localizadores dos elementos públicos da interface da Batalha Naval. */
public final class BattleshipLocators {
    private BattleshipLocators() {}
    public static final String URL = "https://papergames.io/en/battleship";
    // Confirmar os localizadores do fluxo inicial com o Selenium IDE.
    public static final String PLAY_ROBOT = "//*[self::button or self::a or @role='button'][normalize-space(.)='Play vs robot' or .//*[normalize-space(.)='Play vs robot']]";
    public static final String NICKNAME = "input[name='nickname'], input[name='username'], input[placeholder*='nickname' i], input[placeholder*='name' i], input[formcontrolname='nickname']";
    public static final String CONFIRM = "//*[self::button or @role='button'][normalize-space(.)='Play' or normalize-space(.)='Continue' or normalize-space(.)='Start' or normalize-space(.)='OK' or normalize-space(.)='Play as guest' or normalize-space(.)='Confirm']";
    public static final String COOKIES = "button.fc-cta-consent";
    // O localizador do adversário e o padrão de células foram encontrados em código público de terceiros.
    public static final String OPPONENT_BOARD = ".opponent app-battleship-board table";
    public static final String OWN_BOARD = "app-battleship-board:not(.opponent app-battleship-board) table";
    public static final String CELL = "td[class*='cell-']";
    public static final String OPPONENT = ".opponent";
    public static final String ROBOT_NAME = "(?is).*\\bPaper Man\\b.*";
}

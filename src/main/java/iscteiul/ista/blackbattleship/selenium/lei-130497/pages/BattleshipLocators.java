package iscteiul.ista.blackbattleship.selenium.membro2.pages;

/** Localizadores dos elementos públicos da interface da Batalha Naval. */
public final class BattleshipLocators {
    private BattleshipLocators() {}
    public static final String URL = "https://papergames.io/en/battleship";
    // Confirmar os localizadores do fluxo inicial com o Selenium IDE.
    public static final String PLAY_ROBOT = "//*[self::button or self::a or @role='button'][normalize-space(.)='Play vs robot' or .//*[normalize-space(.)='Play vs robot']]";
    public static final String NICKNAME = "input[name='nickname'], input[name='username'], input[placeholder*='nickname' i], input[placeholder*='name' i], input[formcontrolname='nickname']";
    public static final String CONFIRM = "//*[self::button or @role='button'][normalize-space(.)='Play' or normalize-space(.)='Continue' or normalize-space(.)='Start' or normalize-space(.)='OK' or normalize-space(.)='Play as guest' or normalize-space(.)='Confirm']";
    public static final String COOKIES = "//*[self::button or @role='button'][normalize-space(.)='Accept all' or normalize-space(.)='Accept All' or normalize-space(.)='Allow all' or normalize-space(.)='Allow All' or normalize-space(.)='I agree']";
    // O localizador do adversário e o padrão de células foram encontrados em código público de terceiros.
    public static final String OPPONENT_BOARD = ".opponent app-battleship-board table";
    public static final String OWN_BOARD = "app-battleship-board:not(.opponent app-battleship-board) table";
    public static final String CELL = "td[class*='cell-']";
    public static final String OPPONENT = ".opponent";
    public static final String ROBOT_NAME = "(?is).*\\b(robot|bot|computer)\\b.*";

    // Referências de terceiros; confirmar no DOM da partida atual.
    public static final String BIG_MISSILE = ".weapon-button:has(img[alt='missile'])";
    public static final String SIMPLE_MISSILE = ".weapon-button:has(img[alt='default'])";
    public static final String AMMO = ".badge";
    public static final String SHOT = ".hit.fire, .hit.skull, svg.intersection.no-hit, .miss, .ship-cell.circle-dark";
    // Hipótese para as células da frota própria; ajustar após inspeção.
    public static final String SHIP = ".ship-cell";
    // O estado inactive foi referido por código de terceiros. Confirmar no browser.
    public static final String TURN = System.getProperty("battleship.turnSelector",
            OPPONENT_BOARD + ":not(.inactive):not(.inactive *)");
}

package iscteiul.ista.blackbattleship.selenium.lei_130497;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.AfterEach;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import java.util.UUID;

/** Abre uma sessão independente de Chrome por teste. */
abstract class SeleniumTestBase {
    protected WebDriver driver;
    protected String nickname;

    @BeforeEach
    void setUp() {
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--window-size=1920,1080", "--lang=en-US");
        driver = new ChromeDriver(options);
        nickname = "BB" + UUID.randomUUID().toString().substring(0, 8);
    }

    @AfterEach
    void tearDown() {
        if (driver != null) driver.quit();
    }
}

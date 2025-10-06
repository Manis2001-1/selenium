package edu.mcneese;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.junit.jupiter.api.*;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import java.time.Duration;

class McNeeseMetaTest {

    private WebDriver driver;

    @BeforeEach
    void setUp() {
        WebDriverManager.chromedriver().setup();
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--window-size=1366,768");
        driver = new ChromeDriver(options);
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(30));
    }

    @AfterEach
    void tearDown() {
        if (driver != null) driver.quit();
    }

    @Test
    void getTitleUrlAndMetaDescription() {
        driver.get("https://www.mcneese.edu/");

        String title = driver.getTitle();
        String currentUrl = driver.getCurrentUrl();

        String metaDescription;
        try {
            WebElement meta = driver.findElement(By.cssSelector("meta[name='description']"));
            metaDescription = meta.getAttribute("content");
        } catch (NoSuchElementException e) {
            metaDescription = "(No <meta name='description'> found)";
        }

        System.out.println("=== McNeese.edu Meta Check ===");
        System.out.println("Title: " + title);
        System.out.println("URL:   " + currentUrl);
        System.out.println("Desc:  " + metaDescription);

        Assertions.assertNotNull(title, "Title should not be null");
        Assertions.assertTrue(currentUrl.startsWith("https://"), "URL should be https");
        Assertions.assertNotNull(metaDescription, "Meta description string should not be null");
    }
}

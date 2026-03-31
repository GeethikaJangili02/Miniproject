package base;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import java.time.Duration;
import utils.BrowserFactory;

public class BaseTest {

    protected WebDriver driver;
    protected WebDriverWait wait;
    @BeforeMethod
    public void launchBrowser() {
        driver = BrowserFactory.getDriver("chrome");
        wait = new WebDriverWait(driver, Duration.ofSeconds(20));
        driver.get("https://www.pepperfry.com/");   
    }
    @AfterMethod
    public void closeBrowser() {
        if (driver != null) {
            driver.quit();
        }
    }
}
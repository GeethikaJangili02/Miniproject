package utils;

import org.openqa.selenium.*;
import java.io.File;
import org.openqa.selenium.io.FileHandler;

public class ScreenshotUtil {

    public static void takeScreenshot(WebDriver driver, String name) {
        try {
            File src = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
            File dest = new File("./screenshots/" + name + ".png");
            FileHandler.copy(src, dest);
        } catch (Exception e) {
            System.out.println("Screenshot failed: " + e.getMessage());
        }
    }
}
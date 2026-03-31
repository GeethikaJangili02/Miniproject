package pages;


import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class HomePage {

    WebDriver driver;
    WebDriverWait wait;
    Actions actions;


    private By loginsign=By.xpath("//div[text()='Sign Up Now']");
    private By clicklogin=By.xpath("//span[text()='LOGIN/SIGNUP']");
    private By cross=By.xpath("//a[@class='close-modal']");
    private By furnitureMenu = By.xpath("//a[text()=' Furniture ']");
    private By showAllCategoriesBtn = By.xpath("//div[text()=' Show all Categories (24) -> ']");
    private By setteesAndBenches = By.xpath("//a[text()=' Settees & Benches ']");

    public HomePage(WebDriver driver, WebDriverWait wait) {
        this.driver = driver;
        this.wait = wait;
    }


    public void validateTitle() {
        String title = driver.getTitle();
        if (title.contains("Pepperfry")) {
            System.out.println("Title validated successfully");
        } else {
            System.out.println("Title validation failed");
        }
    }


    public void navigateToSetteesAndBenches() {
    
        // Click Furniture
    	wait.until(ExpectedConditions.elementToBeClickable(loginsign)).click();
    	wait.until(ExpectedConditions.elementToBeClickable(clicklogin)).click();
      	wait.until(ExpectedConditions.elementToBeClickable(cross)).click();
        wait.until(ExpectedConditions.elementToBeClickable(furnitureMenu)).click();


        JavascriptExecutor js = (JavascriptExecutor) driver;
       // js.executeScript("window.scrollBy(0,300);");
        

        WebElement showAll =
                wait.until(ExpectedConditions.presenceOfElementLocated(showAllCategoriesBtn));
        // 3. Force scroll into stable viewport
        js.executeScript(
                "arguments[0].scrollIntoView({block:'center'});",
                showAll);
        //  4. ONLY JavaScript click — NO element.click()
        js.executeScript("arguments[0].click();", showAll);

        
        WebElement sb =
                wait.until(ExpectedConditions.presenceOfElementLocated(setteesAndBenches));
        //  3. Force scroll into stable viewport
        js.executeScript(
                "arguments[0].scrollIntoView({block:'center'});",
                sb);
        // 4. ONLY JavaScript click — NO element.click()
        js.executeScript("arguments[0].click();", sb);

       // System.out.println(" Navigated to Settees & Benches page");
    }
}
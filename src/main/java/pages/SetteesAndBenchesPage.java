package pages;


import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import utils.ScreenshotUtil;

import java.util.List;

public class SetteesAndBenchesPage {

    WebDriver driver;
    WebDriverWait wait;

    
    private By benchCount = By.xpath("//div[text()='130 options']");
    private By setteeCount = By.xpath("//div[text()='20 options']");
    private By recamierCount = By.xpath("//div[text()='33 options']");

   
    private By moreFilters = By.xpath("//span[text()=' More Filters ']");
    private By materialFilter = By.xpath("//accordion-heading[text()=' Material ']");
    private By metalCheckbox = By.xpath("//label[text()=' Metal ']");
    private By applyFilterBtn = By.xpath("//span[text()='APPLY']");

    
    private By productList = By.xpath("//div[contains(@class,'clip-product-card')]");

    public SetteesAndBenchesPage(WebDriver driver, WebDriverWait wait) {
        this.driver = driver;
        this.wait = wait;
    }

    
    public void displayCounts() {

        System.out.println("Benches Count   : " + driver.findElement(benchCount).getText());
        System.out.println("Settees Count   : " + driver.findElement(setteeCount).getText());
        System.out.println("Recamiers Count : " + driver.findElement(recamierCount).getText());
    }

    
    public void applyMetalBenchFilter() {
    	JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("window.scrollBy(0,300);");
        
    	WebElement mf =
                wait.until(ExpectedConditions.presenceOfElementLocated(moreFilters));
        js.executeScript(
                "arguments[0].scrollIntoView({block:'center'});",
                mf);
        js.executeScript("arguments[0].click();", mf);
        
        wait.until(ExpectedConditions.elementToBeClickable(materialFilter)).click();
        
        WebElement mc =
                wait.until(ExpectedConditions.presenceOfElementLocated(metalCheckbox));
        js.executeScript(
                "arguments[0].scrollIntoView({block:'center'});",
                mc       );
        js.executeScript("arguments[0].click();", mc);
        


        wait.until(ExpectedConditions.elementToBeClickable(applyFilterBtn)).click();

        //System.out.println("Metal filter applied successfully");
    }


    public void displayFilteredResults() {
    	

    	WebElement firstProduct =
            wait.until(ExpectedConditions.visibilityOfElementLocated(
                    By.xpath("//div[contains(@class,'product-card')]")));

    	JavascriptExecutor js = (JavascriptExecutor) driver;
    	js.executeScript("arguments[0].scrollIntoView({block:'center'});", firstProduct);

    	
    	
        List<WebElement> benches =
                wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(productList));

        System.out.println("Metal Benches Displayed: " + benches.size());

        ScreenshotUtil.takeScreenshot(driver, "Metal_Benches2");
    }
}


package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class HomePage {
    private final WebDriver driver;

    private final By pageTitle = By.cssSelector("[behavior=\"alternate\"]");
    private final By mngrHeading = By.cssSelector("[align=\"center\"][class=\"heading3\"]");



    public HomePage(WebDriver userDriver){
        this.driver = userDriver;
    }

    public String getPageTitle(){
        return driver.findElement(pageTitle).getText();
    }

    public String getMngrID(){
        String fullMsg = driver.findElement(mngrHeading).getText();
        String keyword = "Manger Id : ";
        return fullMsg.substring(fullMsg.indexOf(keyword) + keyword.length());
    }
}

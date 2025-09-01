package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import utils.ReusableMethods;

public class BalanceEnquiry {
    private final WebDriver driver;

    private final By accNoTxtBx = By.name("accountno");
    private final By submitBtn = By.name("AccSubmit");
    private final By mainMsg = By.id("main-message");

    public BalanceEnquiry(WebDriver userDriver){
        this.driver = userDriver;
    }

    public void enterAccIDAndSubmit(String accID){
        ReusableMethods.typeintoTxtBx(driver, accNoTxtBx, accID);
        clickSubmitBtn();
    }

    public void clickSubmitBtn(){
        ReusableMethods.clickelement(driver, submitBtn);
    }

    public String getBalance(){
        return driver.findElement(mainMsg).getText();
    }
}

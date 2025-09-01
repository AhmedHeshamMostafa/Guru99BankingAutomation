package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.Select;
import utils.ReusableMethods;

public class NewAccount {
    private final WebDriver driver;
    private final byte locatorsNo = 3;
    private final By[] formLocators = new By[locatorsNo];

    
    private final By custIDTxtBx = By.name("cusid");
    private final By accTypeDrpDwn = By.name("selaccount");
    private final By initDepTxtBx = By.name("inideposit");

    private final By submitBtn = By.name("button2");

    private final By newAccMsgHead = By.className("heading3");
    private final By newAccID = By.cssSelector("tbody table tr:nth-child(4) td:nth-child(2)");

    public NewAccount(WebDriver userDriver){
        this.driver = userDriver;
    }


    public void fillFormAndSubmit(String[] newAccData){
        Select select = new Select(driver.findElement(accTypeDrpDwn));

        ReusableMethods.typeintoTxtBx(driver,custIDTxtBx , newAccData[0]);
        select.selectByVisibleText(newAccData[1]);
        ReusableMethods.typeintoTxtBx(driver,initDepTxtBx , newAccData[2]);

        clickSubmitBtn();
    }


    public void clickSubmitBtn(){
        ReusableMethods.clickelement(driver, submitBtn);
    }


    public boolean isNewAccCreated(){
        String expected = "Account Generated Successfully!!!";
        String actual = driver.findElement(newAccMsgHead).getText();
        return actual.equals(expected);
    }


    public String getNewAccID(){
        return driver.findElement(newAccID).getText();
    }


}

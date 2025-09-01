package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import utils.ReusableMethods;

public class NewCustomer {
    private final WebDriver driver;
    private final byte locatorsNo = 9;
    private final By[] formLocators = new By[locatorsNo];

//    private final By custNameTxtBx = By.name("name");
//    private final By dateofBirthCal = By.id("dob");
//    private final By addressTxtBx = By.name("addr");
//    private final By cityTxtBx = By.name("city");
//    private final By stateTxtBx = By.name("state");
//    private final By pinTxtBx = By.name("pinno");
//    private final By mobileNoTxtBx = By.name("telephoneno");
//    private final By emailTxtBx = By.name("emailid");
//    private final By passwordTxtBx = By.name("password");

    private final By submitBtn = By.name("sub");

    private final By newCustMsgHead = By.className("heading3");
    private final By newCustID = By.cssSelector("tbody table tr:nth-child(4) td:nth-child(2)");


    public NewCustomer(WebDriver userDriver){
        this.driver = userDriver;
        formLocators[0] = By.name("name");
        formLocators[1] = By.id("dob");
        formLocators[2] = By.name("addr");
        formLocators[3] = By.name("city");
        formLocators[4] = By.name("state");
        formLocators[5] = By.name("pinno");
        formLocators[6] = By.name("telephoneno");
        formLocators[7] = By.name("emailid");
        formLocators[8] = By.name("password");
    }

    public void fillFormAndSubmit(String[] newCustData){
        for(byte i=0; i<locatorsNo; i++){
            ReusableMethods.typeintoTxtBx(driver, formLocators[i], newCustData[i]);
        }
        clickSubmitBtn();
    }


    public void clickSubmitBtn(){
        ReusableMethods.clickelement(driver, submitBtn);
    }

    public boolean isNewCustCreated(){
        String expected = "Customer Registered Successfully!!!";
        String actual = driver.findElement(newCustMsgHead).getText();
        return actual.equals(expected);
    }

    public String getNewCustID(){
        return driver.findElement(newCustID).getText();
    }



}

package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage {
    private final WebDriver driver;

    private final By userIDTxtBx = By.name("uid");
    private final By passwordTxtBx = By.name("password");
    private final By loginBtn = By.name("btnLogin");


    public LoginPage(WebDriver userDriver){
        this.driver = userDriver;
    }


    public HomePage logInUser(String userID, String password){
        driver.findElement(userIDTxtBx).sendKeys(userID);
        driver.findElement(passwordTxtBx).sendKeys(password);
        driver.findElement(loginBtn).click();

        return new HomePage(driver);
    }






}

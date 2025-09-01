package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class Deposit {
    private final WebDriver driver;

    private final By accNoTxtBx = By.name("accountno");
    private final By amountTxtBx = By.name("balance");
    private final By descTxtBx = By.name("desc");
    private final By submitBtn = By.name("AccSubmit");


    public Deposit(WebDriver userDriver){
        this.driver = userDriver;
    }
}

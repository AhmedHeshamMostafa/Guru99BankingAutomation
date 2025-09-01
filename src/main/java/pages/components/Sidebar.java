package pages.components;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import pages.BalanceEnquiry;
import pages.Deposit;
import pages.NewAccount;
import pages.NewCustomer;
import utils.ReusableMethods;

public class Sidebar {
    private final WebDriver driver;

    private final By newCustLnk = By.cssSelector("[href=\"addcustomerpage.php\"]");
    private final By newAccLnk = By.cssSelector("[href=\"addAccount.php\"]");
    private final By depositLnk = By.cssSelector("[href=\"DepositInput.php\"]");
    private final By balancEnqLnk = By.cssSelector("href=\"BalEnqInput.php\"");


    public Sidebar(WebDriver userDriver){
        this.driver = userDriver;
    }

    public NewCustomer clickNewCust(){
        ReusableMethods.clickelement(driver, newCustLnk);
        return new NewCustomer(driver);
    }

    public NewAccount clickNewAcc(){
        ReusableMethods.clickelement(driver, newAccLnk);
        return new NewAccount(driver);
    }

    public Deposit clickDeposit(){
        ReusableMethods.clickelement(driver, depositLnk);
        return new Deposit(driver);
    }

    public BalanceEnquiry clickBalancEnq(){
        ReusableMethods.clickelement(driver, balancEnqLnk);
        return new BalanceEnquiry(driver);
    }


}

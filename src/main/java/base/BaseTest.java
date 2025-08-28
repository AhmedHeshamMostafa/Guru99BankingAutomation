package base;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import pages.LoginPage;

public class BaseTest {
    public WebDriver driver;
    protected LoginPage login;

    @BeforeClass
    public void testClassSetUp(){
        System.setProperty("webdriver.gecko.driver", "C:\\Browser Drivers\\geckodriver.exe");
        driver = new FirefoxDriver();
        login = testMethodSetup();
    }

    @BeforeMethod
    public LoginPage testMethodSetup(){
        driver.get("http://www.demo.guru99.com/V4/");
        return new LoginPage(driver);
    }

    @AfterClass
    public void tearDown(){
        driver.quit();
    }
}

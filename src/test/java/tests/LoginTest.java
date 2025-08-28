package tests;

import base.BaseTest;
import dataproviders.DataProviders;
import org.testng.annotations.Test;
import static org.testng.Assert.*;

public class LoginTest extends BaseTest {
    @Test(dataProvider = "LoginData", dataProviderClass = DataProviders.class)
    public void testLogin(String userID, String password){
        var home = login.logInUser(userID, password);
        String homeTitleAct = home.getPageTitle();
        String mngrIDAct = home.getMngrID();

        assertEquals(homeTitleAct.trim(), "Welcome To Manager's Page of Guru99 Bank", "Invalid Credemtials or Incorrect Home Page Title!, Debug your code" );
        assertEquals(mngrIDAct, userID, "Manager ID in the Page is NOT Correct!");


    }
}

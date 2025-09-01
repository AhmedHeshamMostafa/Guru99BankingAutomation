package tests;

import base.BaseTest;
import org.testng.annotations.Test;
import pages.components.Sidebar;

public class ManagerOnly extends BaseTest {
    @Test
    public void SYS_MGR_001 (String[] mngrAcc, String[] newCustData, String[] newAccData, String depAmount){
        var home = login.logInUser(mngrAcc[0], mngrAcc[1]);
        var sidebar = new Sidebar()

    }
}

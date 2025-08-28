package dataproviders;

import org.testng.annotations.DataProvider;
import utils.ExcelUtils;

public class DataProviders {
    @DataProvider(name = "LoginData")
    public Object[][] getLoginData(){
        String filePath = "C:\\Users\\Ahmed Hesham Hany\\IdeaProjects\\Sel\\src\\test\\resources\\testdata\\LoginData.xlsx";
        return ExcelUtils.getSheetData(filePath, "Login");
    }
}

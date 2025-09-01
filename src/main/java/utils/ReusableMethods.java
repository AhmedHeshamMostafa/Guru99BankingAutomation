package utils;


import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class ReusableMethods {

    private ReusableMethods(){
        throw new IllegalStateException("Utility class");
    }

    public static void clickelement(WebDriver driver, By elemLocator){
        WebDriverWait waitTime = new WebDriverWait(driver, Duration.ofSeconds(1));
        WebElement btnToClick = waitTime.until(ExpectedConditions.elementToBeClickable(elemLocator));
        btnToClick.click();
    }


    public static void typeintoTxtBx(WebDriver driver, By elemLocator, String txtToType){
        WebDriverWait waitTime = new WebDriverWait(driver, Duration.ofSeconds(1));
        WebElement txtBx = waitTime.until(ExpectedConditions.visibilityOfElementLocated(elemLocator));
        txtBx.clear();
        txtBx.sendKeys(txtToType);
    }


}

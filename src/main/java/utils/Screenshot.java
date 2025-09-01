package utils;


import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.testng.ITestResult;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;

import java.awt.*;
import java.awt.image.BufferedImage;
import java.util.Arrays;
import javax.imageio.ImageIO;

public class Screenshot {

    private Screenshot(){
        throw new IllegalStateException("Utility class");
    }

    public static String takeScreenshot(WebDriver driver, ITestResult result, String testStatus) {
        String testData = "";
        if (result.getParameters() != null && result.getParameters().length > 0) {
            testData = "_" + Arrays.toString(result.getParameters())
                    .replaceAll("[^a-zA-Z0-9]", "_");
        }
            File srcFile = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
            String scrShotName = result.getMethod().getMethodName() + testData + testStatus + ".png";
            String destPath = System.getProperty("user.dir") + "/reports/screenshots/" + scrShotName;
            try {
                Files.createDirectories(Paths.get(System.getProperty("user.dir") + "/reports/screenshots/"));
                Files.copy(srcFile.toPath(), Paths.get(destPath));
            } catch (IOException e) {
                e.printStackTrace();
            }
            return "screenshots/" + scrShotName;
    }



    public static String takeFullScreenshot(String testName) {
        String destPath = System.getProperty("user.dir") + "/reports/screenshots/" + testName + ".png";
        try {
            Robot robot = new Robot();
            Rectangle screenRect = new Rectangle(Toolkit.getDefaultToolkit().getScreenSize());
            BufferedImage screenFullImage = robot.createScreenCapture(screenRect);
            ImageIO.write(screenFullImage, "png", new File(destPath));
        } catch (Exception e) {
            e.printStackTrace();
        }
        return destPath;
    }
}

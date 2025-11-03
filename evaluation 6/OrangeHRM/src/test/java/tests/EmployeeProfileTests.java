package tests;

import org.openqa.selenium.*;
import org.openqa.selenium.io.FileHandler;
import org.testng.Assert;
import org.testng.annotations.Test;
import java.io.File;
import java.io.IOException;

public class EmployeeProfileTests extends BaseTest {

    @Test
    public void uploadProfileImageTest() throws IOException, InterruptedException {
        driver.findElement(By.name("username")).sendKeys("Admin");
        driver.findElement(By.name("password")).sendKeys("admin123");
        driver.findElement(By.xpath("//button[@type='submit']")).click();
        Thread.sleep(2000);
        driver.findElement(By.xpath("//span[text()='My Info']")).click();
        Thread.sleep(2000);
        WebElement uploadBtn = driver.findElement(By.xpath("//input[@type='file']"));
        uploadBtn.sendKeys(System.getProperty("user.dir") + "/src/test/java/tests/profile.jpg");
        File src = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
        FileHandler.copy(src, new File("./screenshots/profile_upload.png"));
        Assert.assertTrue(uploadBtn.isDisplayed());
    }
}

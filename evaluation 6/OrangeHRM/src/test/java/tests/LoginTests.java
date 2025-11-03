package tests;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;

public class LoginTests extends BaseTest {

    @Test(priority = 1)
    public void validLoginTest() {
        driver.findElement(By.name("username")).sendKeys("Admin");
        driver.findElement(By.name("password")).sendKeys("admin123");
        driver.findElement(By.xpath("//button[@type='submit']")).click();
        String expectedUrl = "dashboard";
        Assert.assertTrue(driver.getCurrentUrl().contains(expectedUrl), "Login failed!");
    }

    @Test(priority = 2)
    public void invalidLoginTest() {
        driver.findElement(By.name("username")).sendKeys("WrongUser");
        driver.findElement(By.name("password")).sendKeys("WrongPass");
        driver.findElement(By.xpath("//button[@type='submit']")).click();
        String errorMsg = driver.findElement(By.xpath("//p[contains(@class,'oxd-alert-content-text')]")).getText();
        Assert.assertTrue(errorMsg.contains("Invalid credentials"));
    }
}

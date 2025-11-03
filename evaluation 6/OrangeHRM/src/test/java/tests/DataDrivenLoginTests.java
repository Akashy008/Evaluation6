package tests;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class DataDrivenLoginTests extends BaseTest {

    @DataProvider(name = "loginData")
    public Object[][] loginData() {
        return new Object[][] {
            {"Admin", "admin123", true},
            {"Admin", "wrongpass", false},
            {"WrongUser", "admin123", false}
        };
    }

    @Test(dataProvider = "loginData")
    public void loginValidation(String user, String pass, boolean expectedResult) {
        driver.findElement(By.name("username")).sendKeys(user);
        driver.findElement(By.name("password")).sendKeys(pass);
        driver.findElement(By.xpath("//button[@type='submit']")).click();

        if (expectedResult) {
            Assert.assertTrue(driver.getCurrentUrl().contains("dashboard"));
        } else {
            String errorMsg = driver.findElement(By.xpath("//p[contains(@class,'oxd-alert-content-text')]")).getText();
            Assert.assertTrue(errorMsg.contains("Invalid credentials"));
        }
    }
}

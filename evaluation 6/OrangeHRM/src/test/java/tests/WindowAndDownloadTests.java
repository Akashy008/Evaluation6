package tests;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;
import java.util.Set;

public class WindowAndDownloadTests extends BaseTest {

    @Test
    public void handleMultipleWindows() throws InterruptedException {
        String mainWindow = driver.getWindowHandle();
        driver.findElement(By.xpath("//a[text()='OrangeHRM, Inc']")).click();
        Thread.sleep(2000);
        Set<String> allWindows = driver.getWindowHandles();
        for (String win : allWindows) {
            if (!win.equals(mainWindow)) {
                driver.switchTo().window(win);
                Assert.assertTrue(driver.getTitle().contains("OrangeHRM"));
                driver.close();
            }
        }
        driver.switchTo().window(mainWindow);
    }
}

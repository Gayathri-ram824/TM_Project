package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import utilities.driver_factory;
import utilities.utilityFetchProperty;

import java.io.IOException;
import java.time.Duration;

public class loginPage {
    public static void loginSetup() throws IOException {
        driver_factory.initializeddriver();
        driver_factory.getDriver().get(utilityFetchProperty.fetchPropertyValue("url2"));
        driver_factory.getDriver().manage().window().maximize();
    }

    public static void logincred(String username, String password) {
        driver_factory.getDriver().findElement(By.id("txt-email")).sendKeys(username);
        driver_factory.getDriver().findElement(By.id("txt-password")).sendKeys(password);
        WebElement login = driver_factory.getDriver().findElement(By.xpath("//button[text()='Login']"));

        JavascriptExecutor js = (JavascriptExecutor) driver_factory.getDriver();
        js.executeScript("arguments[0].scrollIntoView(true);", login);

        WebDriverWait wait = new WebDriverWait(driver_factory.getDriver(), Duration.ofSeconds(10));
        wait.until(ExpectedConditions.elementToBeClickable(login));
        js.executeScript("arguments[0].click();", login);
    }

    public static void verify(String result) {
        System.out.println("Test result: " + result);
        String title = driver_factory.getDriver().getTitle();
        System.out.println("Page Title: " + title);

        // 2. Verify page title
        Assert.assertFalse(title.isEmpty(),
                "Page title is empty");
        if (title.equals("TMcart")) {
            System.out.println("Page Title Verification: PASS");
            driver_factory.getDriver().quit();
        }else {
            System.out.println("Page Title Verification: FAIL");
            driver_factory.getDriver().quit();
        }
    }
}
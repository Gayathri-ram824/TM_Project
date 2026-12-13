package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import utilities.driver_factory;
import utilities.utilityFetchProperty;

import java.io.IOException;

public class registrationPage {
 static WebDriver driver;
    public static void setup() throws IOException {
        driver_factory.initializeddriver();
        //driver = new ChromeDriver();
        driver_factory.getDriver().get(utilityFetchProperty.fetchPropertyValue("url"));
        driver_factory.getDriver().manage().window().maximize();
    }
    public static void registerCred(String username, String email, String password, String confirmPassword) {

        driver_factory.getDriver().findElement(By.id("txt-name")).sendKeys(username);
        driver_factory.getDriver().findElement(By.id("txt-email")).sendKeys(email);
        driver_factory.getDriver().findElement(By.id("txt-password")).sendKeys(password);
        driver_factory.getDriver().findElement(By.id("txt-password-confirmation")).sendKeys(confirmPassword);
        //  driver.findElement(By.xpath("//label[@for='agree-terms-and-policy']")).click();

        JavascriptExecutor js = (JavascriptExecutor) driver_factory.getDriver();
        WebElement checkbox = driver_factory.getDriver().findElement(By.id("agree-terms-and-policy"));
        js.executeScript("arguments[0].click();", checkbox);

        WebElement register = driver_factory.getDriver().findElement(By.xpath("//button[text()='Register']"));
        js.executeScript("arguments[0].scrollIntoView(true);", register);
        js.executeScript("arguments[0].click();", register);
    }
        public static void tearDown() {
            driver_factory.getDriver().quit();
        }

}

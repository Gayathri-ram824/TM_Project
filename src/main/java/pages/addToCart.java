
package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import utilities.driver_factory;
import utilities.utilityFetchProperty;

import java.io.IOException;
import java.time.Duration;

public class addToCart {

    static WebDriverWait wait;
    static JavascriptExecutor js;

    public static void addsetup() throws IOException {
        loginPage.loginSetup();
        loginPage.logincred("gayathri824ram@gmail.com", "Gayathri@123");

        wait = new WebDriverWait(
                driver_factory.getDriver(), Duration.ofSeconds(15));

        js = (JavascriptExecutor) driver_factory.getDriver();
    }

    public static void AddToCartClick() throws InterruptedException {

        // Locate the Add To Cart button
        WebElement product = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//a[@aria-label='Add To Cart']")));

        // Scroll down to the Add To Cart button
        js.executeScript(
                "arguments[0].scrollIntoView({block:'center'});", product);

        Thread.sleep(1000);

        // Wait until the button is clickable
        wait.until(ExpectedConditions.elementToBeClickable(product));

        // Click the Add To Cart button
        product.click();

        System.out.println("One product added to cart!");
    }

    public static void verifyCart() throws InterruptedException {

        // Scroll back to the top of the page
        js.executeScript("window.scrollTo(0, 0);");

        Thread.sleep(1000);

        // Wait for the notification to disappear
        wait.until(ExpectedConditions.invisibilityOfElementLocated(
                By.id("alert-container")));

        // Locate and click the Cart button
        WebElement cart = wait.until(
                ExpectedConditions.elementToBeClickable(
                        By.xpath("//a[contains(@href,'/cart')]")));

        cart.click();

        // Wait until the Cart page opens
        wait.until(ExpectedConditions.urlContains("/cart"));

        System.out.println("Cart page opened!");
    }
}



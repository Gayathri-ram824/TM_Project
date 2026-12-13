package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.ElementNotInteractableException;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import utilities.driver_factory;

import java.io.IOException;
import java.time.Duration;

public class checkOut {

    static WebDriverWait wait;
    static JavascriptExecutor js;

    public static void checkoutSetup() throws IOException, InterruptedException {
        // STEP 1: Add product to cart
        addToCart.addsetup();

        // Same as the standalone code: maximize so all fields are visible
        driver_factory.getDriver().manage().window().maximize();

        addToCart.AddToCartClick();
        addToCart.verifyCart();

        wait = new WebDriverWait(driver_factory.getDriver(), Duration.ofSeconds(20));
        js = (JavascriptExecutor) driver_factory.getDriver();
    }

    public static void entering() {

        // STEP 2: Click Proceed to Checkout
        By checkoutButton = By.xpath("//button[@name='checkout']");

        WebElement proceed = wait.until(
                ExpectedConditions.elementToBeClickable(checkoutButton));

        js.executeScript(
                "arguments[0].scrollIntoView({block:'center'});", proceed);

        js.executeScript("arguments[0].click();", proceed);

        System.out.println("Checkout button clicked!");

        wait.until(ExpectedConditions.urlContains("/checkout/"));

        System.out.println("Checkout page opened!");

        // STEP 3: Select Add New Address
        wait.until(ExpectedConditions.presenceOfElementLocated(
                By.id("address_id")));

        Boolean selected = (Boolean) js.executeScript(
                "var dropdown = document.getElementById('address_id');" +
                        "var option = Array.from(dropdown.options).find(" +
                        "o => o.textContent.trim().toLowerCase().includes('add new address'));" +
                        "if (!option) return false;" +
                        "dropdown.value = option.value;" +
                        "dropdown.dispatchEvent(new Event('input', {bubbles:true}));" +
                        "dropdown.dispatchEvent(new Event('change', {bubbles:true}));" +
                        "return true;"
        );

        if (!selected) {
            throw new RuntimeException("Add new address option not found!");
        }

        System.out.println("Add New Address selected!");

        // STEP 4: Fill new address form
        typeInto("address_name", "Test User");
        typeInto("address_email", "test@gmail.com");
        typeInto("address_phone", "9876543210");
        typeInto("address_state", "Kerala");
        typeInto("address_city", "Trivandrum");
        typeInto("address_address", "Technopark");
        typeInto("address_zip_code", "695581");

        // STEP 5: Select Cash on delivery (COD)
        WebElement codLabel = wait.until(
                ExpectedConditions.presenceOfElementLocated(
                        By.cssSelector("label[for='payment_cod']")));

        js.executeScript(
                "arguments[0].scrollIntoView({block:'center'});", codLabel);

        // Click the label, because the real radio input is hidden by CSS
        js.executeScript("arguments[0].click();", codLabel);

        // Verify the radio is actually selected
        WebElement codRadio = driver_factory.getDriver().findElement(By.id("payment_cod"));
        Boolean codChecked = (Boolean) js.executeScript(
                "return arguments[0].checked;", codRadio);

        if (!codChecked) {
            throw new RuntimeException("COD radio was not selected!");
        }

        System.out.println("Cash on delivery selected!");

        // STEP 6: Click final Checkout button
        js.executeScript("window.scrollTo(0, document.body.scrollHeight);");

        WebElement button = wait.until(
                ExpectedConditions.presenceOfElementLocated(
                        By.cssSelector("button.payment-checkout-btn")));

        js.executeScript(
                "arguments[0].scrollIntoView({block:'center'});", button);

        button = wait.until(
                ExpectedConditions.elementToBeClickable(
                        By.cssSelector("button.payment-checkout-btn")));

        js.executeScript("arguments[0].click();", button);

        System.out.println("Final Checkout button clicked!");
    }

    public static void tearDown() {
        if (driver_factory.getDriver() != null) {
            driver_factory.getDriver().quit();
        }
    }

    // Helper: finds the field fresh on every attempt and retries if the page
    // re-renders it (stale) or it is not yet interactable. No try/catch needed.
    private static void typeInto(String id, String value) {
        wait.ignoring(StaleElementReferenceException.class,
                        ElementNotInteractableException.class)
                .until(d -> {
                    WebElement field = d.findElement(By.id(id));
                    js.executeScript(
                            "arguments[0].scrollIntoView({block:'center'});", field);
                    if (!field.isDisplayed() || !field.isEnabled()) {
                        return false;
                    }
                    field.clear();
                    field.sendKeys(value);
                    return true;
                });
    }
}

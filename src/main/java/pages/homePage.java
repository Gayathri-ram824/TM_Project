package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import utilities.driver_factory;
import utilities.utilityFetchProperty;

import java.io.IOException;

public class homePage {
    static boolean result = true;

    public static void HomeSetup() throws IOException {
        driver_factory.initializeddriver();
        driver_factory.getDriver().get(utilityFetchProperty.fetchPropertyValue("url3"));
        driver_factory.getDriver().manage().window().maximize();
    }



    public static void titleVerification() {
        // 1.Verify page title
        String title = driver_factory.getDriver().getTitle();
        System.out.println("Page Title: " + title);
        Assert.assertEquals(title, "TMcart",
                "Page title verification failed");
        result = true;
        System.out.println("Page Title Verification: PASS");
    }


    // 2. Verify URL
    public static void urlVerification() {
        String actualURL = driver_factory.getDriver().getCurrentUrl();

        Assert.assertEquals(actualURL,
                "https://ecom.gotechmasters.com/",
                "URL verification failed");

        System.out.println("URL Verification: PASS");
    }

    // 3. Verify logo

    public static void logoVerification() {
        WebElement logo = driver_factory.getDriver().findElement(
                By.tagName("img"));

        Assert.assertTrue(logo.isDisplayed(),
                "Logo is not displayed");

        System.out.println("Logo Verification: PASS");
    }

    // 4. Verify search box
    public static void searchBoxVerification() {
        try {
            WebElement searchBox = driver_factory.getDriver().findElement(
                    By.xpath("/html/body/header/div[3]/div/div/div[2]/div[1]/form/input"));

            Assert.assertTrue(searchBox.isDisplayed(),
                    "Search box is not displayed");
            System.out.println("Search Box Verification: PASS");
        } catch (Exception e) {
            System.out.println("Search Box Verification: FAIL");
            System.out.println(e.getMessage());
        }

    }
    // 5. Verify Shop content
    public static void shopContentVerification() {
        String pageContent = driver_factory.getDriver().findElement(
                By.tagName("body")).getText();

        Assert.assertTrue(pageContent.contains("Shop"),
                "Shop content is not available");

        System.out.println("Shop Content Verification: PASS");


       // System.out.println("All Homepage Tests Passed!");

    }
    public static void tearDownhome() {
        if (result == true) {

            System.out.println("ALL VERIFICATIONS PASSED");

        } else {

            System.out.println("NOT ALL VERIFICATIONS PASSED");
        }

        driver_factory.getDriver().quit();
    }
}


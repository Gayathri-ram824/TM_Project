package stepDefinitions;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pages.homePage;

import java.io.IOException;

public class HomeSteps {
    @Given("user is on the home page")
    public void userIsOnTheHomePage() throws IOException {
        homePage.HomeSetup();
    }

    @When("user verifies the home page title,")
    public void userVerifiesTheHomePageTitle() {
        homePage.titleVerification();
    }

    @And("URL")
    public void url() {
        homePage.urlVerification();
    }

    @And("Logo")
    public void logo() {
        homePage.logoVerification();
    }

    @And("SearchBox")
    public void searchbox() {
        homePage.searchBoxVerification();
    }

    @And("shop content")
    public void shopContent() {
        homePage.shopContentVerification();
    }

    @Then("the home page title,URL,Logo,SearchBox, and shop content should be verified successfully")
    public void theHomePageTitleURLLogoSearchBoxAndShopContentShouldBeVerifiedSuccessfully() {
        homePage.tearDownhome();
    }
}

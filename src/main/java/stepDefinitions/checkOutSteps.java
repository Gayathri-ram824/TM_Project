package stepDefinitions;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pages.checkOut;
import pages.registrationPage;

import java.io.IOException;

public class checkOutSteps {
    @Given("user is on the checkout page")
    public void userIsOnTheCheckoutPage() throws IOException, InterruptedException {
        checkOut.checkoutSetup();
    }


    @When("user enters valid checkout credentials")
    public void userEntersValidCheckoutCredentials() {
        checkOut.entering();
    }

    @Then("the checkout process should be completed successfully")
    public void theCheckoutProcessShouldBeCompletedSuccessfully() {
        checkOut.tearDown();
    }



}

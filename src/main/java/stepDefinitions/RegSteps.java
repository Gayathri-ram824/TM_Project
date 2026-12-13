package stepDefinitions;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pages.registrationPage;

import java.io.IOException;

public class RegSteps {
    @Given("user is on the registration page.")
    public void userIsOnTheRegistrationPage() throws IOException {
        registrationPage.setup();
    }


    @When("user enter registration credentials {string} , {string} , {string} and {string}")
    public void userEnterRegistrationCredentialsAnd(String username, String email, String password, String confirmPassword) {
        registrationPage.registerCred(username, email, password, confirmPassword);
    }

    @Then("the user is registered successfully")
    public void theUserIsRegisteredSuccessfully() {
        registrationPage.tearDown();
    }



}

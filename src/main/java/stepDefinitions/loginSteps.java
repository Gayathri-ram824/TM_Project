package stepDefinitions;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pages.loginPage;

import java.io.IOException;

public class loginSteps {
    @Given("user is on login page")
    public void userIsOnLoginPage() throws IOException {
        loginPage.loginSetup();
    }

    @When("user enter {string} username and {string} password")
    public void userEnterUsernameAndPassword(String username, String password) {
        loginPage.logincred(username,password);
    }


    @Then("user should see {string}")
    public void userShouldSee(String result) {
        loginPage.verify(result);
    }
}

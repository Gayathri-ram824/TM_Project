package stepDefinitions;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pages.addToCart;

import java.io.IOException;

public class addToCartSteps {
    @Given("user is on the product-categories-clothingbeauty page")
    public void userIsOnTheProductCategoriesClothingbeautyPage() throws IOException {
        addToCart.addsetup();
    }

    @When("user click on the Add to Cart button for a puma shoes")
    public void userClickOnTheAddToCartButtonForAPumaShoes() throws InterruptedException {
        addToCart.AddToCartClick();
    }

    @Then("the product should be added to the cart successfully")
    public void theProductShouldBeAddedToTheCartSuccessfully() throws InterruptedException {
        addToCart.verifyCart();
    }


}

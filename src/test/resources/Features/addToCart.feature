Feature: Add to Cart functionality validation
  Scenario: Add to cart puma shoes
    Given user is on the product-categories-clothingbeauty page
    When user click on the Add to Cart button for a puma shoes
    Then the product should be added to the cart successfully
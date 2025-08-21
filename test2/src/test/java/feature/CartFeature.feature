Feature: Cart test

Scenario: Test Add to Cart
Given user is logged in
When user add item to cart
Then user is able to see item in cart

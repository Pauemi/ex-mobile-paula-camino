Feature: Login and catalog visibility on SwagLabs (Sauce Labs Demo App)
  As a shopper
  I want to log into the app
  So that I can see the products catalog

  @smoke
  Scenario: Successful login shows PRODUCTS with at least one item
    Given the app is opened
    When she logs in with valid demo credentials
    Then the title should be 'PRODUCTS'
    Then should be at least one item

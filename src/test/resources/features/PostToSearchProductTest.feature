Feature: Search Product API

  Scenario: Positive search with "tshirt"
    Given I search product with value "tshirt"
    Then I validate success response and products list exists and not empty
    And I validate each product matches search keywords

  Scenario: Missing search_product parameter
      Given I search product with value null
      Then I validate missing parameter returns proper error


  Scenario: Empty search_product value
    Given I search product with value ""
    Then I validate empty search value returns empty products

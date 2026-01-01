Feature: Validation of get product list Api


  Scenario: Validate success response of get product api
    Given I will get the response of product api
       And validate the success response
    Then validate products list exists and not empty
    Then validate product response types
       And validate no duplicate ids and mandatory fields


  Scenario: POST products API should return method not allowed
    Given I send a POST request to products api
    Then validate method not allowed response


      Scenario: Validate search product API returns error when parameter is missing
    When I send a POST request to search products without search parameter
    And the API should return bad request error for search product




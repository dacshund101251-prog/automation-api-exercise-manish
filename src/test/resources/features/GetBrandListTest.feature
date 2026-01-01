Feature: Brands List API

  Scenario: Validate brands list is returned successfully
    When I request the brands list
       Then the response status code should be 200
    And the brands list should exist and not be empty
         And each brand should have valid id and name
    And there should be no duplicate brand ids

  @smoke1
  Scenario: Validate PUT request does not modify brands list
      Given I store the current brands list
    When I send a PUT request to the brands list endpoint
    Then the API should return method not allowed for brands
      And the brands list should remain unchanged
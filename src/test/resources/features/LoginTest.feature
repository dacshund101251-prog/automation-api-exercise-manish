Feature: User Login API

  Scenario: Validate verify login API with valid credentials
      When I send a POST request to verify login with email "john_unique_123@example.com" and password "Password123"
    And the API should return user exists message


    Scenario: Validate verify login API returns error when email is missing
    When I send a POST request to verify login without email parameter and password "Password123"
    And the API should return missing email or password error


  Scenario: Validate DELETE method is not allowed for verify login API
      When I send a DELETE request to verify login with email "john_unique_123@example.com" and password "Password123"
    Then the API should return method not allowed error


  Scenario: Validate verify login API returns error when email and password mismatch
       When I send a POST request to verify login with email "john_unique_1@example.com" and password "Password23"
    Then the API should return user not found error
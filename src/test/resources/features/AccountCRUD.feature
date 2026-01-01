Feature: User Account Creation API
  @smoke
  Scenario Outline: Create a new user account
    When I send a POST request to create account with the following details
      | name          | <name>          |
      | email         | <email>         |
      | password      | <password>      |
      | title         | <title>         |
      | birth_date    | <birth_date>    |
      | birth_month   | <birth_month>   |
      | birth_year    | <birth_year>    |
      | firstname     | <firstname>     |
      | lastname      | <lastname>      |
      | address1      | <address1>      |
      | country       | <country>       |
      | state         | <state>         |
      | city          | <city>          |
      | mobile_number | <mobile_number> |
      | zipcode       | <zipcode>       |
    Then the account should be created successfully

    When I send a GET request to retrieve user details by email
    Then the response should contain name "<name>" and city "<city>"

    When I send a PUT request to update account with the following details
      | name          | John Doe Updated              |
      | title         | Mr                            |
      | birth_date    | 10                            |
      | birth_month   | May                           |
      | birth_year    | 1995                          |
      | firstname     | John                          |
      | lastname      | Doe                           |
      | company       | ABC Pvt Ltd                   |
      | address1      | 456 New Street                |
      | address2      | Apt 101                       |
      | country       | India                         |
      | zipcode       | 395007                        |
      | state         | Gujarat                       |
      | city          | Surat                         |
      | mobile_number | 9999999999                    |
    Then the account should be updated successfully

    When I send a DELETE request to delete the account
    Then the account should be deleted successfully
    Examples:
      | name     | email | password    | title | birth_date | birth_month | birth_year | firstname | lastname | address1        | country | state   | city      | mobile_number | zipcode |
      | John Doe | AUTO  | Password123 | Mr    | 10         | May         | 1995       | John      | Doe      | 123 Main Street | India   | Gujarat | Ahmedabad | 9876543210    | 396001  |

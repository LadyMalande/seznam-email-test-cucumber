Feature: Seznam.cz Email Login

  Scenario: Successful login with valid credentials
    Given I am on the Seznam.cz login page
    When I enter valid email and password
    And I click the login button
    Then I should see my inbox

  Scenario: Failed login with invalid credentials
    Given I am on the Seznam.cz login page
    When I enter invalid email or password
    And I click the login button
    Then I should see an error message
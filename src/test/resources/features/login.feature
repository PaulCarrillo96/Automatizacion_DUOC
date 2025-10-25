@Login
Feature: Login validation with incorrect password
  In order to prevent unauthorized access
  As a user
  I want the system to reject invalid login attempts

  Scenario Outline: User enters wrong credentials and stays on the same page
    Given I open the home page "<homeUrl>"
    When I open the login modal
    And I type username "<username>" and password "<password>"
    And I submit the login form
    Then I should remain on the same page

    Examples:
      | homeUrl                           | username | password   |
      | http://127.0.0.1:8000/abogados/Inicio | admin    | wrongpass |

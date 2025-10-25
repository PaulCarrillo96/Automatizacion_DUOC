@Step
Feature: Environment check
  Scenario: Validate everything is wired
    Given the environment is set up
    When I run the project
    Then I should see a success state

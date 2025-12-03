Feature: Form Submission

  @runFormTest
  Scenario: Fill and submit the form successfully
    Given the user is on the form page
    When the user fills out the form with valid data
    And the user submits the form
    Then a confirmation message should be displayed

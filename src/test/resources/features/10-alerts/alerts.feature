@lab @alerts
Feature: JavaScript alerts, confirms and prompts
  Native browser dialogs block the page until WebDriver switches to them and answers.

  # Dec 2026: moved from a page that only existed in this repository to the-internet's JavaScript
  # Alerts page (the-internet.herokuapp.com/javascript_alerts); the texts are that page's own.

  Background:
    Given the practice page "the-internet/javascript_alerts" is open

  Scenario: Accept an alert
    When the user accepts the alert
    Then the dialog said "I am a JS Alert"
    And the alert result is "You successfully clicked an alert"

  Scenario Outline: Answer a confirmation
    When the user <answer> the confirmation
    Then the dialog said "I am a JS Confirm"
    And the alert result is "<result>"

    Examples:
      | answer    | result              |
      | accepts   | You clicked: Ok     |
      | dismisses | You clicked: Cancel |

  Scenario: Type an answer into a prompt
    When the user answers the prompt with "Quarterly report"
    Then the dialog said "I am a JS prompt"
    And the alert result is "You entered: Quarterly report"

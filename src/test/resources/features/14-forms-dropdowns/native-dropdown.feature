@lab @forms
Feature: A native drop-down with Selenium's Select class
  The three ways Selenium's Select class can pick an option, and how to check what is selected.

  # Dec 2026: this was the "Verify CEO name" Directory search, first on OrangeHRM's demo and then
  # on a page that only existed in this repository. OrangeHRM's Job Title list is not a native
  # <select> (Select cannot drive it) and its demo data changes every day, so the lesson moved to
  # the-internet's Dropdown page (the-internet.herokuapp.com/dropdown), a plain native <select>.

  Background:
    Given the practice page "the-internet/dropdown" is open

  Scenario: The drop-down starts on a placeholder that cannot be chosen
    Then the drop-down shows "Please select an option"
    And the option "Please select an option" cannot be chosen

  Scenario Outline: Select an option by <strategy>
    When the user selects "<option>" from the drop-down using "<strategy>"
    Then the drop-down shows "Option 2"

    Examples:
      | strategy | option   |
      | text     | Option 2 |
      | value    | 2        |
      | index    | 2        |

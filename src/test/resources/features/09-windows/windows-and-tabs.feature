@lab @windows
Feature: Windows and tabs
  Every window or tab has a handle; WebDriver works in one handle at a time.

  # Dec 2026: moved from a page that only existed in this repository to the-internet's Multiple
  # Windows page (the-internet.herokuapp.com/windows), whose "Click Here" link opens a new tab.

  Background:
    Given the practice page "the-internet/windows" is open

  Scenario: Follow a link into a new tab and come back
    When the user follows the link into a new tab
    Then the new tab shows "New Window"
    And closing it returns to the page titled "The Internet"

  Scenario: Open a blank tab with Selenium 4
    Then opening a blank tab gives 2 open windows

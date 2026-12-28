@lab @browser-state
Feature: Cookies, local storage and screenshots
  What the browser keeps for a site between pages, and a picture of the page for the report.

  # Dec 2026: added for full control coverage. Any page works; these use Selenium's web form
  # (www.selenium.dev/selenium/web/web-form.html) and its local copy.

  Background:
    Given the practice page "selenium/web-form.html" is open

  Scenario: Add, read and delete a cookie
    When the user adds the cookie "theme" with the value "dark"
    Then the browser holds the cookie "theme" with the value "dark"
    When the user deletes the cookie "theme"
    Then the browser holds no cookie "theme"

  Scenario: Local storage survives a reload
    When the user stores "dark" under "theme" in local storage
    And the user reloads the page
    Then local storage still holds "dark" under "theme"

  Scenario: Attach screenshots to the report
    When the user attaches a screenshot of the page and of the text input
    Then 2 screenshots are attached to this scenario

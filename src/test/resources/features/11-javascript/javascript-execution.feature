@lab @javascript
Feature: JavaScript execution
  JavascriptExecutor for scrolling and reading values. Use it sparingly: a JavaScript click
  skips the checks a real user's click goes through.

  # Dec 2026: moved from a page that only existed in this repository to Selenium's own web form
  # (www.selenium.dev/selenium/web/web-form.html): its Submit button is scrolled into view and
  # clicked, and its read-only field and title are read with JavaScript.

  Background:
    Given the practice page "selenium/web-form.html" is open

  Scenario: Scroll an element into view, then click it like a user
    When the user scrolls the Submit button into view and clicks it
    Then the next page says "Received!"

  Scenario: Read values with JavaScript
    Then JavaScript reads the read-only field as "Readonly input"
    And JavaScript reads the page title as "Web form"

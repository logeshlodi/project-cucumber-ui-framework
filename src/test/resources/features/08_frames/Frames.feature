@lab @frames
Feature: Working inside iframes
  WebDriver only sees one document at a time, so it must switch into a frame and back out.

  # Dec 2026: moved from pages that only existed in this repository to live practice pages:
  # Selenium's own iframes.html (an iframe with an id and a name, holding a form) and
  # the-internet's Nested Frames page (frames inside a frame).

  Scenario Outline: Switch into a frame by <how>
    Given the practice page "selenium/iframes.html" is open
    When the user switches into the form frame by "<how>" and types "learner@example.com" into Email
    Then the Email field in the frame holds "learner@example.com"
    And after leaving the frame the main page says "This is the heading"

    Examples:
      | how     |
      | id      |
      | name    |
      | element |

  Scenario: Go into a nested frame, step out one level, then all the way out
    Given the practice page "the-internet/nested_frames" is open
    Then the middle frame inside the top frame says "MIDDLE"
    And one level up, the left frame says "LEFT"
    And back at the top of the page, the bottom frame says "BOTTOM"

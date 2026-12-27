@lab @actions
Feature: Mouse and keyboard actions
  Gestures that a plain click() cannot do, built with Selenium's Actions API.

  # Dec 2026: moved from a page that only existed in this repository to live practice pages:
  # the-internet's Hovers and Key Presses pages, and Selenium's own mouse_interaction.html (the
  # page the Selenium docs use for their Actions examples). The result texts are those pages' own.

  Scenario: Hover to reveal a hidden caption
    Given the practice page "the-internet/hovers" is open
    Then hovering over the first avatar reveals "name: user1"

  Scenario Outline: Perform a <gesture>
    Given the practice page "selenium/mouse_interaction.html" is open
    When the user performs a "<gesture>"
    Then the page reports "<result>"

    Examples:
      | gesture       | result          |
      | double-click  | double-clicked  |
      | right-click   | context-clicked |
      | drag and drop | dropped         |

  Scenario: Hold Shift while typing a key
    Given the practice page "the-internet/key_presses" is open
    When the user performs a "Shift+A shortcut"
    Then the page reports "You entered: A"

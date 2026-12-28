@lab @forms
Feature: More form fields
  The fields lesson 16 does not fill: a password, a text area, a datalist, a colour picker, a
  date, a range slider, a disabled and a read-only input, and a list that takes several choices.

  # Dec 2026: added for full control coverage, on Selenium's own test pages: the web form
  # (www.selenium.dev/selenium/web/web-form.html) and the multiple-select page
  # (www.selenium.dev/selenium/web/selectPage.html). Local copies of both are in practice-site/selenium.

  Scenario: Fill the fields that need more than sendKeys
    Given the practice page "selenium/web-form.html" is open
    When the user fills these web form fields:
      | field     | value         |
      | password  | practice-only |
      | text area | Less sugar    |
      | datalist  | Seattle       |
      | colour    | #ff0000       |
      | date      | 12/24/2026    |
    And the user moves the range slider 3 steps to the right
    Then the web form fields hold:
      | field     | value      |
      | text area | Less sugar |
      | datalist  | Seattle    |
      | colour    | #ff0000    |
      | date      | 12/24/2026 |
      | range     | 8          |

  Scenario: A disabled input and a read-only input cannot be changed
    Given the practice page "selenium/web-form.html" is open
    Then the disabled input is not enabled
    And the read-only input still holds "Readonly input" after the user types into it

  Scenario: Pick several options in a multiple select, then clear it
    Given the practice page "selenium/selectPage.html" is open
    Then the cheese list takes more than one choice and starts with "Emmental"
    When the user picks "Roquefort" and "Cheddar" from the cheese list
    Then the cheese list has "Emmental, Roquefort, Cheddar" chosen
    When the user clears the cheese list
    Then the cheese list has nothing chosen

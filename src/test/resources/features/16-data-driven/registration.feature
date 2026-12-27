@lab @data-driven @forms
Feature: Data-driven forms
  Two ways to feed data into a flow: a data table for one record, and a Scenario Outline
  for many records including invalid ones.

  # Dec 2026: moved from a registration page that only existed in this repository to two live
  # practice pages. The data table fills Selenium's own web form (text box, drop-down, check box,
  # radio button); its Submit sends the values in the address of the next page, so the test can
  # read back exactly what was sent. The Scenario Outline runs the-internet's Login Page
  # (the-internet.herokuapp.com/login) with valid and invalid logins; tomsmith and
  # SuperSecretPassword! are the demo login that page prints for everyone.

  Scenario: Fill a form from a data table
    Given the practice page "selenium/web-form.html" is open
    When the user fills the web form with:
      | text     | Linda Anderson   |
      | dropdown | Two              |
      | checkbox | Default checkbox |
      | radio    | Default radio    |
    Then the form is received with:
      | my-text   | Linda Anderson |
      | my-select | 2              |

  Scenario Outline: Log in as "<username>"
    Given the practice page "the-internet/login" is open
    When the user logs in as "<username>" with the password "<password>"
    Then the login page says "<message>"

    Examples: Valid login
      | username | password             | message                        |
      | tomsmith | SuperSecretPassword! | You logged into a secure area! |

    Examples: Invalid logins
      | username | password             | message                   |
      | tomsmith | not-the-password     | Your password is invalid! |
      | nobody   | SuperSecretPassword! | Your username is invalid! |
      |          |                      | Your username is invalid! |

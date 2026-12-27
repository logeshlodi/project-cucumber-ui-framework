@lab @locators
Feature: Locator strategies
  The same Text input field found six ways, a link found two ways, and a field found by where
  it sits. In real projects prefer a test attribute, an id or a name; reach for XPath only when
  you must navigate by text or structure.

  # Dec 2026: moved from a page that only existed in this repository to Selenium's own web form
  # (www.selenium.dev/selenium/web/web-form.html), the page the Selenium docs use. Its text input
  # has an id, a name, a class and a custom attribute (myprop), so every strategy still applies.

  Background:
    Given the practice page "selenium/web-form.html" is open

  Scenario Outline: Locate the Text input field by <type>
    When the user locates an element by "<type>" using "<value>"
    Then the located element has the "id" attribute "my-text-id"

    Examples:
      | type       | value                                                   |
      | id         | my-text-id                                              |
      | name       | my-text                                                 |
      | css        | input[myprop='myvalue']                                 |
      | xpath      | //label[contains(normalize-space(),'Text input')]/input |
      | class name | form-control                                            |
      | tag name   | input                                                   |

  Scenario Outline: Locate a link by its <type>
    When the user locates an element by "<type>" using "<value>"
    Then the located element has the "href" attribute "index.html"

    Examples:
      | type              | value           |
      | link text         | Return to index |
      | partial link text | Return to       |

  Scenario: Locate a field relative to another with a Selenium 4 relative locator
    When the user locates the input below the Text input field with a relative locator
    Then the located element has the "name" attribute "my-password"

@lab @assertions
Feature: Soft assertions
  One check per field, all reported together if several fail, using AssertJ SoftAssertions.

  # Dec 2026: moved from a profile card that only existed in this repository to the second table
  # on the-internet's Data Tables page (the-internet.herokuapp.com/tables), where every cell of a
  # person's row has its own class (first-name, email, dues, web-site): one row, many fields.

  Scenario: Every field in one person's row is correct
    Given the practice page "the-internet/tables" is open
    Then the row for "Doe" shows:
      | first name | Jason               |
      | email      | jdoe@hotmail.com    |
      | due        | $100.00             |
      | web site   | http://www.jdoe.com |

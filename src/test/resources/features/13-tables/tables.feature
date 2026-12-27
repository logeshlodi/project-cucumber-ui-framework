@lab @tables
Feature: HTML tables
  Read a whole table into rows keyed by column header, then compare it with a Gherkin data table.

  # Dec 2026: moved from a page that only existed in this repository to the first table on
  # the-internet's Data Tables page (the-internet.herokuapp.com/tables), which has no class or id
  # on its cells, so the headers are the only way to tell the columns apart.

  Background:
    Given the practice page "the-internet/tables" is open

  Scenario: The columns we care about match, row by row
    Then the first table contains exactly:
      | Last Name | First Name | Email                 | Due     |
      | Smith     | John       | jsmith@gmail.com      | $50.00  |
      | Bach      | Frank      | fbach@yahoo.com       | $51.00  |
      | Doe       | Jason      | jdoe@hotmail.com      | $100.00 |
      | Conway    | Tim        | tconway@earthlink.net | $50.00  |

  Scenario: Look up one cell and count rows
    Then the "Email" of "Conway" is "tconway@earthlink.net"
    And 2 people owe "$50.00"

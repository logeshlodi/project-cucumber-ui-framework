@ui
Feature: OrangeHRM Directory and Time on the live demo
  The two flows of the original 2022 framework ("Verify CEO name" and "Verify pending timesheet")
  on today's OrangeHRM 5 demo, restored in December 2026. The demo's people and timesheets change
  every day, so these scenarios check that each flow works; the scenarios on the local copy of
  the OrangeHRM 4 screens (14-forms-dropdowns/directory-search.feature and
  06-waits/pending-timesheet.feature) check the exact names and messages.

  Background:
    Given the OrangeHRM login page is open
    When the user signs in with the configured credentials
    Then the OrangeHRM dashboard is displayed

  Scenario: Search the Directory by job title
    When the user opens "Directory" from the OrangeHRM menu
    Then the OrangeHRM page header is "Directory"
    When the user picks the OrangeHRM job title "Chief Executive Officer"
    And the user searches the OrangeHRM directory
    Then the OrangeHRM directory says how many records were found

  Scenario: Employee Timesheets wants an employee picked from the suggestions
    When the user opens "Time" from the OrangeHRM menu
    Then the OrangeHRM page header is "Time"
    When the user views the timesheets of "John Smith" without picking a suggestion
    Then OrangeHRM rejects the employee name with "Invalid"

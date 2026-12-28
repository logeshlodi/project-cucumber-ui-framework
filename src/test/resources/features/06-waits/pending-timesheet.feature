@lab @waits @local-copy @timesheets
Feature: This feature is to get pending timesheet
  The original 2022 "Verify pending timesheet" scenario, with its original steps and tag
  (@timesheets), restored in December 2026. The answer comes after a short delay, like a real
  server call, so the steps rely on explicit waits rather than sleeps. It runs on a local copy of
  the OrangeHRM 4 screens it was written for (practice-site/orangehrm-classic), because the
  OrangeHRM 4 demo is gone and the OrangeHRM 5 demo's timesheets change every day. Run it alone
  with -Dcucumber.filter.tags=@timesheets.

  Background:
    Given the user is on the homepage
    When the user clicks on the time option from the menu

  Scenario: This test is to verify the pending timesheet
    And the user enters the name as "John Smith"
    And clicks on the View button
    Then the user should see the message as "No Timesheets Found"

  Scenario: An employee with a timesheet waiting for approval
    And the user enters the name as "Linda Anderson"
    And clicks on the View button
    Then the pending timesheet period is "2026-12-14 - 2026-12-20"

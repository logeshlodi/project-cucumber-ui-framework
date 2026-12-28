@lab @forms @local-copy @GetCEOName
Feature: This feature is to get the CEO name from the OrangeHRM application
  The original 2022 "Verify CEO name" scenario, with its original steps and tag (@GetCEOName),
  restored in December 2026. It logs in, opens Directory from the menu, picks a job title in a
  native drop-down and checks the name found. It runs on a local copy of the OrangeHRM 4 screens
  it was written for (practice-site/orangehrm-classic), because the OrangeHRM 4 demo is gone and
  the OrangeHRM 5 Job Title list is not a native <select>. Run it alone with
  -Dcucumber.filter.tags=@GetCEOName. The same search on today's OrangeHRM demo is in
  24-live-orangehrm/orangehrm-directory-and-time.feature.

  Background:
    Given the user is logged in successfully and is on Home Page
    When the user clicks on the directory option from the Menu bar

  Scenario Outline: This test is to verify the CEO name (job title picked by <how>)
    And the user selects the job title as "<job title>" from the drop down using "<how>"
    And click the Search button
    Then the user should see the CEO name as "John Smith"

    Examples:
      | how   | job title               |
      | text  | Chief Executive Officer |
      | value | ceo                     |
      | index | 1                       |

  Scenario: A job title with nobody in it shows an empty state
    And the user selects the job title as "Chief Financial Officer" from the drop down using "text"
    And click the Search button
    Then the directory shows the message "No Records Found"

@lab @waits
Feature: Waiting for content that loads later
  The page answers a few seconds after Start, like a real server call, so the steps depend on
  explicit waits rather than sleeps. Two cases need two different waits: an element that is in
  the page but hidden (wait until it is visible) and one that does not exist yet (wait until it
  is present, then visible).

  # Dec 2026: this was the "Verify pending timesheet" lesson, first on OrangeHRM's demo and then on
  # a page that only existed in this repository. OrangeHRM's demo data changes every day, so the
  # lesson moved to the-internet's Dynamic Loading pages (the-internet.herokuapp.com/dynamic_loading),
  # which keep the same point: something appears only after a delay.

  Scenario: An element that is in the page but hidden until the work is done
    Given the practice page "the-internet/dynamic_loading/1" is open
    Then the greeting is in the page but hidden
    When the user clicks Start
    Then after waiting the page says "Hello World!"
    And the loading indicator is gone

  Scenario: An element that is only added when the work is done
    Given the practice page "the-internet/dynamic_loading/2" is open
    Then the greeting is not in the page yet
    When the user clicks Start
    Then after waiting the page says "Hello World!"
    And the loading indicator is gone

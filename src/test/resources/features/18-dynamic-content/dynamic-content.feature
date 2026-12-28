@lab @waits
Feature: Content that comes and goes
  Controls that disappear or become usable later, a modal that opens by itself, and a page that
  grows as it is scrolled. Each needs an explicit wait for the right condition.

  # Dec 2026: added for full control coverage, on the-internet's Dynamic Controls, Entry Ad and
  # Infinite Scroll pages (the-internet.herokuapp.com). Local copies are in practice-site/the-internet.

  Scenario: Wait for a control to leave the page
    Given the practice page "the-internet/dynamic_controls" is open
    When the user removes the check box
    Then the page says "It's gone!" and the check box is no longer in the page

  Scenario: Wait for a disabled field to become usable
    Given the practice page "the-internet/dynamic_controls" is open
    When the user enables the text field
    Then the user can type "typed after the wait" into it

  Scenario: Close a modal that opens by itself
    Given the practice page "the-internet/entry_ad" is open
    Then a modal titled "This is a modal window" opens
    When the user closes the modal
    Then the modal is no longer shown

  Scenario: Scroll a page that loads more as it goes
    Given the practice page "the-internet/infinite_scroll" is open
    When the user scrolls to the end of the page
    Then more paragraphs have been loaded

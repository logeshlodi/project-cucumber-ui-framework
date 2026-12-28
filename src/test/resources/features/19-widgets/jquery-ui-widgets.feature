@lab @widgets
Feature: Widgets that are not native controls
  A calendar, an autocomplete list, a select menu built from a list, a menu with submenus, a
  tooltip and a modal dialog. Selenium's Select class and plain sendKeys are not enough for them.

  # Dec 2026: added for full control coverage, on jQuery UI's own demo pages
  # (jqueryui.com/resources/demos/...). The local copies in practice-site/jqueryui are plain
  # JavaScript with the same ids, classes and texts.

  Scenario: Pick a day in a date picker
    Given the practice page "jqueryui/datepicker/default.html" is open
    When the user picks day 15 in the date picker
    Then the date field holds a date on the 15th

  Scenario: Pick from an autocomplete list
    Given the practice page "jqueryui/autocomplete/default.html" is open
    When the user types "ja" and picks "Java" from the suggestions
    Then the tags field holds "Java"

  Scenario: Pick from a select menu that is not a select
    Given the practice page "jqueryui/selectmenu/default.html" is open
    When the user picks "Fast" from the speed menu
    Then the speed menu shows "Fast"

  Scenario: Hover to open a submenu
    Given the practice page "jqueryui/menu/default.html" is open
    When the user hovers over the menu item "Music"
    Then the menu item "Rock" is shown

  Scenario: Read a tooltip
    Given the practice page "jqueryui/tooltip/default.html" is open
    When the user hovers over the age field
    Then the tooltip says "We ask for your age only for statistical purposes."

  Scenario: Answer a modal dialog
    Given the practice page "jqueryui/dialog/modal-confirmation.html" is open
    Then a modal dialog titled "Empty the recycle bin?" covers the page
    When the user presses "Cancel" in the dialog
    Then the dialog is closed

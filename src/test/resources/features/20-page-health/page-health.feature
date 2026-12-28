@lab @page-health
Feature: Broken images, broken links, location and the login popup
  Checks a page needs beyond its controls: pictures that did not load, links that answer an
  error, a page that asks where the user is, and a page behind the browser's own login popup.

  # Dec 2026: added for full control coverage, on the-internet's Broken Images, Status Codes,
  # Geolocation and Basic Auth pages (the-internet.herokuapp.com). admin/admin is the login the
  # Basic Auth page documents for everyone. Local copies are in practice-site/the-internet; the
  # local server asks for the same login on basic_auth.

  Scenario: Find the pictures that did not load
    Given the practice page "the-internet/broken_images" is open
    Then 2 of the 3 pictures are broken

  # The status is read by this JVM, not by the browser. On a Selenium Grid in Docker the local
  # copy is only reachable from the container, so the Grid job leaves this scenario out.
  @local-browser
  Scenario Outline: A link to "<page>" answers <status>
    Then the link to the practice page "<page>" answers <status>

    Examples:
      | page                         | status |
      | the-internet/status_codes/200 | 200    |
      | the-internet/status_codes/404 | 404    |

  Scenario: Tell the page where the user is
    Given the practice page "the-internet/geolocation" is open
    And the browser reports the location 51.5, -0.12
    When the user asks the page where they are
    Then the page shows latitude "51.5" and longitude "-0.12"

  Scenario: Get past the browser's login popup
    When the user opens the practice page "the-internet/basic_auth" as "admin" with the password "admin"
    Then the page body says "Congratulations! You must have the proper credentials."

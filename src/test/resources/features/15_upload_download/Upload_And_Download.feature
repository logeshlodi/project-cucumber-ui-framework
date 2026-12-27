@lab @files
Feature: File upload and download

  # Dec 2026: moved from a page that only existed in this repository to Selenium's own pages:
  # the File input of its web form (the file is chosen, not sent, so nothing goes to a public
  # site) and its Downloads page (www.selenium.dev/selenium/web/downloads/download.html).

  Scenario: Upload a file by typing its path into the file input
    Given the practice page "selenium/web-form.html" is open
    When the user chooses the test data file "upload-sample.csv"
    Then the file input holds "upload-sample.csv"

  # Downloads land on the machine running the browser. On a Selenium Grid node that is not
  # this machine, so the Grid CI job leaves this scenario out with the @local-browser tag.
  @local-browser
  Scenario: Download a file and check its contents
    Given the practice page "selenium/downloads/download.html" is open
    When the user downloads "file_1.txt" with the "File 1" link
    Then the downloaded file contains "Hello, World!"

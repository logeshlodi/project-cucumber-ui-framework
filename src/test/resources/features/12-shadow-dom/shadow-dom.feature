@lab @shadow-dom
Feature: Shadow DOM
  Web components hide their markup in a shadow root. Selenium 4 reaches open shadow roots
  with getShadowRoot(); only CSS selectors work inside them.

  # Dec 2026: moved from a page that only existed in this repository to Selenium's own
  # shadowRootPage.html, where a custom-checkbox-element keeps its check box in an open shadow root.

  Background:
    Given the practice page "selenium/shadowRootPage.html" is open

  Scenario: Read and click inside a shadow root
    Then the shadow root of the custom element holds 1 check box
    And the check box inside the shadow root is not ticked
    And clicking the check box inside the shadow root ticks it

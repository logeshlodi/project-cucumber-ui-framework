@framework @gherkin
Feature: Checkout rules
  Gherkin and Cucumber features that keep big suites readable: Rule groups, your own parameter
  types, data tables turned into objects, doc strings turned into objects, and hooks that run once.
  No browser opens: the steps check a small checkout model, so the lesson is about Cucumber itself.

  Background:
    Given an empty cart

  Rule: The order total is the sum of the lines, in rupees

    Scenario: Lines from a data table become OrderLine objects
      When the customer adds these lines:
        | item     | quantity | unit price |
        | Keyboard | 1        | ₹1,499.00  |
        | Mouse    | 2        | ₹599.00    |
      Then the order total is ₹2,697.00

    Scenario: A custom parameter type reads the money in the step text
      When the customer adds 3 of "Cable" at ₹249.50 each
      Then the order total is ₹748.50

  Rule: Card brands decide the surcharge

    Scenario Outline: <brand> cards pay <surcharge> percent
      When the customer adds 1 of "Monitor" at ₹10,000.00 each
      And pays by <brand> card
      Then the amount charged is <charged>

      Examples:
        | brand            | surcharge | charged    |
        | Visa             | 0         | ₹10,000.00 |
        | RuPay            | 0         | ₹10,000.00 |
        | American Express | 2         | ₹10,200.00 |

    Scenario: An unknown card brand is refused
      When the customer adds 1 of "Monitor" at ₹10,000.00 each
      Then paying with a "Diners" card is refused with "Unsupported card brand: Diners"

  Rule: A payment request can come in as a doc string

    Scenario: A doc string becomes a PaymentRequest object
      When the payment request arrives:
        """payment
        brand: American Express
        amount: ₹5,000.00
        reference: ORD-1001
        """
      Then the request is for ₹5,000.00 on American Express with reference "ORD-1001"

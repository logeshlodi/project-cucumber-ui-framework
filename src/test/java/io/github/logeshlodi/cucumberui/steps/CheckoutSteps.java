package io.github.logeshlodi.cucumberui.steps;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.List;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.assertj.core.api.Assertions;

import io.cucumber.java.AfterAll;
import io.cucumber.java.BeforeAll;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.github.logeshlodi.cucumberui.steps.CheckoutTypes.CardBrand;
import io.github.logeshlodi.cucumberui.steps.CheckoutTypes.OrderLine;
import io.github.logeshlodi.cucumberui.steps.CheckoutTypes.PaymentRequest;

/**
 * Lesson 17 steps. PicoContainer makes a new instance of this class for every scenario, so the
 * fields below never leak from one scenario into the next.
 */
public class CheckoutSteps {

    private static final Logger LOG = LogManager.getLogger(CheckoutSteps.class);
    private static long startedAt;

    private final List<OrderLine> lines = new ArrayList<>();
    private CardBrand brand;
    private PaymentRequest request;

    /**
     * {@code @BeforeAll} and {@code @AfterAll} run once for the whole run, before the first scenario and
     * after the last. They must be static, and they cannot be limited by tag. Use them for one-time
     * set-up such as starting a stub server or loading reference data.
     */
    @BeforeAll
    public static void startTheClock() {
        startedAt = System.nanoTime();
    }

    @AfterAll
    public static void reportTheRunTime() {
        LOG.info("Cucumber run took {} ms", (System.nanoTime() - startedAt) / 1_000_000);
    }

    @Given("an empty cart")
    public void anEmptyCart() {
        lines.clear();
    }

    @When("the customer adds these lines:")
    public void theCustomerAddsTheseLines(List<OrderLine> table) {
        lines.addAll(table);
    }

    @When("the customer adds {int} of {string} at {money} each")
    public void theCustomerAdds(int quantity, String item, BigDecimal unitPrice) {
        lines.add(new OrderLine(item, quantity, unitPrice));
    }

    @When("pays by {brand} card")
    public void paysWithACard(CardBrand cardBrand) {
        brand = cardBrand;
    }

    @Then("the order total is {money}")
    public void theOrderTotalIs(BigDecimal expected) {
        Assertions.assertThat(total()).isEqualByComparingTo(expected);
    }

    @Then("the amount charged is {money}")
    public void theAmountChargedIs(BigDecimal expected) {
        BigDecimal surcharge = total().multiply(BigDecimal.valueOf(brand.surchargePercent()))
                .divide(BigDecimal.valueOf(100), 2, RoundingMode.HALF_UP);
        Assertions.assertThat(total().add(surcharge)).isEqualByComparingTo(expected);
    }

    /** {@code {string}} on purpose: an unknown brand does not match {@code {brand}}, so it arrives as text. */
    @Then("paying with a {string} card is refused with {string}")
    public void payingIsRefused(String label, String message) {
        Assertions.assertThatThrownBy(() -> CardBrand.fromLabel(label))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage(message);
    }

    @When("the payment request arrives:")
    public void thePaymentRequestArrives(PaymentRequest paymentRequest) {
        request = paymentRequest;
    }

    @Then("the request is for {money} on {brand} with reference {string}")
    public void theRequestIsFor(BigDecimal amount, CardBrand cardBrand, String reference) {
        Assertions.assertThat(request.amount()).isEqualByComparingTo(amount);
        Assertions.assertThat(request.brand()).isEqualTo(cardBrand);
        Assertions.assertThat(request.reference()).isEqualTo(reference);
    }

    private BigDecimal total() {
        return lines.stream().map(OrderLine::total).reduce(BigDecimal.ZERO, BigDecimal::add);
    }
}

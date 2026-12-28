package io.github.logeshlodi.cucumberui.steps;

import java.math.BigDecimal;
import java.util.LinkedHashMap;
import java.util.Map;

import io.cucumber.java.DataTableType;
import io.cucumber.java.DocStringType;
import io.cucumber.java.ParameterType;

/**
 * Lesson 17: teach Cucumber your own types once, so step definitions receive objects instead of strings.
 *
 * <ul>
 *   <li>{@code @ParameterType} adds a placeholder such as {@code {money}} or {@code {brand}} to Cucumber
 *       expressions. The method name is the placeholder's name; the regular expression says what it matches.</li>
 *   <li>{@code @DataTableType} turns each row of a table (as a map from header to cell) into an object.</li>
 *   <li>{@code @DocStringType} turns a doc string with a content type, here {@code """payment}, into an object.</li>
 * </ul>
 * Glue classes are found through {@code cucumber.glue}, so these methods work in every feature.
 */
public class CheckoutTypes {

    /** {@code ₹1,499.00}: the rupee sign, digits with optional thousands commas, two decimals. */
    @ParameterType("₹[0-9][0-9,]*\\.[0-9]{2}")
    public BigDecimal money(String text) {
        return parseMoney(text);
    }

    /** A card brand from the known list; anything else does not match the step at all. */
    @ParameterType("Visa|Mastercard|RuPay|American Express")
    public CardBrand brand(String text) {
        return CardBrand.fromLabel(text);
    }

    @DataTableType
    public OrderLine orderLine(Map<String, String> row) {
        return new OrderLine(row.get("item"), Integer.parseInt(row.get("quantity")), parseMoney(row.get("unit price")));
    }

    @DocStringType(contentType = "payment")
    public PaymentRequest paymentRequest(String docString) {
        Map<String, String> fields = new LinkedHashMap<>();
        for (String line : docString.split("\\R")) {
            int colon = line.indexOf(':');
            if (colon > 0) {
                fields.put(line.substring(0, colon).trim(), line.substring(colon + 1).trim());
            }
        }
        return new PaymentRequest(CardBrand.fromLabel(fields.get("brand")), parseMoney(fields.get("amount")),
                fields.get("reference"));
    }

    static BigDecimal parseMoney(String text) {
        return new BigDecimal(text.replace("₹", "").replace(",", "").trim());
    }

    /** A line of the order. */
    public record OrderLine(String item, int quantity, BigDecimal unitPrice) {
        BigDecimal total() {
            return unitPrice.multiply(BigDecimal.valueOf(quantity));
        }
    }

    /** A payment request as it might arrive from another system. */
    public record PaymentRequest(CardBrand brand, BigDecimal amount, String reference) {
    }

    /** Card brands with a made-up surcharge in percent, for the lesson only. */
    public enum CardBrand {
        VISA("Visa", 0), MASTERCARD("Mastercard", 0), RUPAY("RuPay", 0), AMERICAN_EXPRESS("American Express", 2);

        private final String label;
        private final int surchargePercent;

        CardBrand(String label, int surchargePercent) {
            this.label = label;
            this.surchargePercent = surchargePercent;
        }

        public int surchargePercent() {
            return surchargePercent;
        }

        public String label() {
            return label;
        }

        static CardBrand fromLabel(String label) {
            for (CardBrand brand : values()) {
                if (brand.label.equals(label)) {
                    return brand;
                }
            }
            throw new IllegalArgumentException("Unsupported card brand: " + label);
        }
    }
}

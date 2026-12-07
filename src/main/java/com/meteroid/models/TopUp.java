// This file is @generated
package com.meteroid.models;

import com.fasterxml.jackson.annotation.JsonAnyGetter;
import com.fasterxml.jackson.annotation.JsonAnySetter;
import com.fasterxml.jackson.annotation.JsonAutoDetect;
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.JsonNode;
import com.meteroid.internal.Utils;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;

/**
 * Where a top-up stands; <code>wallet.funded</code> reports its credit granted.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class TopUp {
    @JsonProperty("amount")
    private Long amount;

    @JsonProperty("charged_amount")
    private Long chargedAmount;

    @JsonProperty("checkout_url")
    private String checkoutUrl;

    @JsonProperty("credit_unit")
    private CreditUnitRef creditUnit;

    @JsonProperty("currency")
    private String currency;

    @JsonProperty("invoice")
    private InvoiceRef invoice;

    @JsonProperty("payment_transaction")
    private String paymentTransaction;

    @JsonProperty("status")
    private TopUpStatus status;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private TopUp() {}

    private TopUp(Builder builder) {
        this.amount = builder.amount;
        this.chargedAmount = builder.chargedAmount;
        this.checkoutUrl = builder.checkoutUrl;
        this.creditUnit = builder.creditUnit;
        this.currency = builder.currency;
        this.invoice = builder.invoice;
        this.paymentTransaction = builder.paymentTransaction;
        this.status = builder.status;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code TopUp}.
     *
     * @return a new builder
     */
    public static Builder builder() {
        return new Builder();
    }

    /**
     * A builder starting from this value.
     *
     * @return a new builder
     */
    public Builder toBuilder() {
        Builder builder = new Builder();
        builder.amount = amount;
        builder.chargedAmount = chargedAmount;
        builder.checkoutUrl = checkoutUrl;
        builder.creditUnit = creditUnit;
        builder.currency = currency;
        builder.invoice = invoice;
        builder.paymentTransaction = paymentTransaction;
        builder.status = status;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * Credit bought, in minor units of <code>currency</code>, or of <code>credit_unit</code> when
     * set.
     *
     * @return the value, never null
     */
    public Long amount() {
        return Utils.required(amount, "amount");
    }

    /**
     * Charged, tax included, in minor units of <code>currency</code>; absent until a charge is
     * made.
     *
     * @return the value, empty when unset
     */
    public Optional<Long> chargedAmount() {
        return Optional.ofNullable(chargedAmount);
    }

    /**
     * Where the customer pays, while it waits for them.
     *
     * @return the value, empty when unset
     */
    public Optional<String> checkoutUrl() {
        return Optional.ofNullable(checkoutUrl);
    }

    /**
     * The credit unit bought; absent for currency credit.
     *
     * @return the value, empty when unset
     */
    public Optional<CreditUnitRef> creditUnit() {
        return Optional.ofNullable(creditUnit);
    }

    /**
     * The money it is paid in.
     *
     * @return the value, never null
     */
    public String currency() {
        return Utils.required(currency, "currency");
    }

    /**
     * The invoice documenting the purchase.
     *
     * @return the value, empty when unset
     */
    public Optional<InvoiceRef> invoice() {
        return Optional.ofNullable(invoice);
    }

    /**
     * The payment charged; absent until a charge is made.
     *
     * @return the value, empty when unset
     */
    public Optional<String> paymentTransaction() {
        return Optional.ofNullable(paymentTransaction);
    }

    /**
     * Where it stands.
     *
     * @return the value, never null
     */
    public TopUpStatus status() {
        return Utils.required(status, "status");
    }

    /**
     * Properties this version of the SDK does not know, kept as received and sent back.
     *
     * @return the properties by name, unmodifiable
     */
    public Map<String, JsonNode> additionalProperties() {
        return Collections.unmodifiableMap(additionalProperties);
    }

    @JsonAnyGetter
    private Map<String, JsonNode> anyProperties() {
        return additionalProperties;
    }

    @JsonAnySetter
    private void putAnyProperty(String name, JsonNode value) {
        additionalProperties.put(name, value);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        TopUp that = (TopUp) o;
        return Objects.equals(amount, that.amount)
                && Objects.equals(chargedAmount, that.chargedAmount)
                && Objects.equals(checkoutUrl, that.checkoutUrl)
                && Objects.equals(creditUnit, that.creditUnit)
                && Objects.equals(currency, that.currency)
                && Objects.equals(invoice, that.invoice)
                && Objects.equals(paymentTransaction, that.paymentTransaction)
                && Objects.equals(status, that.status)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                amount,
                chargedAmount,
                checkoutUrl,
                creditUnit,
                currency,
                invoice,
                paymentTransaction,
                status,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "TopUp{"
                + "amount="
                + amount
                + ", chargedAmount="
                + chargedAmount
                + ", checkoutUrl="
                + checkoutUrl
                + ", creditUnit="
                + creditUnit
                + ", currency="
                + currency
                + ", invoice="
                + invoice
                + ", paymentTransaction="
                + paymentTransaction
                + ", status="
                + status
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link TopUp}. */
    public static final class Builder {
        private Long amount;
        private Long chargedAmount;
        private String checkoutUrl;
        private CreditUnitRef creditUnit;
        private String currency;
        private InvoiceRef invoice;
        private String paymentTransaction;
        private TopUpStatus status;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * Credit bought, in minor units of <code>currency</code>, or of <code>credit_unit</code>
         * when set.
         *
         * @param amount the value
         * @return this builder
         */
        public Builder amount(Long amount) {
            this.amount = amount;
            return this;
        }

        /**
         * Charged, tax included, in minor units of <code>currency</code>; absent until a charge is
         * made.
         *
         * @param chargedAmount the value
         * @return this builder
         */
        public Builder chargedAmount(Long chargedAmount) {
            this.chargedAmount = chargedAmount;
            return this;
        }

        /**
         * Where the customer pays, while it waits for them.
         *
         * @param checkoutUrl the value
         * @return this builder
         */
        public Builder checkoutUrl(String checkoutUrl) {
            this.checkoutUrl = checkoutUrl;
            return this;
        }

        /**
         * The credit unit bought; absent for currency credit.
         *
         * @param creditUnit the value
         * @return this builder
         */
        public Builder creditUnit(CreditUnitRef creditUnit) {
            this.creditUnit = creditUnit;
            return this;
        }

        /**
         * The money it is paid in.
         *
         * @param currency the value
         * @return this builder
         */
        public Builder currency(String currency) {
            this.currency = currency;
            return this;
        }

        /**
         * The invoice documenting the purchase.
         *
         * @param invoice the value
         * @return this builder
         */
        public Builder invoice(InvoiceRef invoice) {
            this.invoice = invoice;
            return this;
        }

        /**
         * The payment charged; absent until a charge is made.
         *
         * @param paymentTransaction the value
         * @return this builder
         */
        public Builder paymentTransaction(String paymentTransaction) {
            this.paymentTransaction = paymentTransaction;
            return this;
        }

        /**
         * Where it stands.
         *
         * @param status the value
         * @return this builder
         */
        public Builder status(TopUpStatus status) {
            this.status = status;
            return this;
        }

        /**
         * Where it stands.
         *
         * @param status the value, known to this version of the SDK or not
         * @return this builder
         */
        public Builder status(String status) {
            return status(TopUpStatus.of(status));
        }

        /**
         * A property the SDK does not know, sent along.
         *
         * @param name the property name
         * @param value the JSON value
         * @return this builder
         */
        public Builder putAdditionalProperty(String name, JsonNode value) {
            additionalProperties.put(name, value);
            return this;
        }

        /**
         * Properties the SDK does not know, sent along.
         *
         * @param additionalProperties the properties by name
         * @return this builder
         */
        public Builder putAllAdditionalProperties(Map<String, JsonNode> additionalProperties) {
            this.additionalProperties.putAll(additionalProperties);
            return this;
        }

        /**
         * Leaves out a property the SDK does not know.
         *
         * @param name the property name
         * @return this builder
         */
        public Builder removeAdditionalProperty(String name) {
            additionalProperties.remove(name);
            return this;
        }

        /**
         * The {@code TopUp}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public TopUp build() {
            Utils.checkRequired(amount, "amount");
            Utils.checkRequired(currency, "currency");
            Utils.checkRequired(status, "status");
            return new TopUp(this);
        }
    }

    /**
     * Parse {@code json} as {@code TopUp}.
     *
     * @param json the JSON text
     * @return the value
     * @throws com.meteroid.exceptions.InvalidDataException if it is not valid JSON of this shape
     */
    public static TopUp fromJson(String json) {
        return Utils.parse(json, TopUp.class);
    }

    /**
     * This value as JSON.
     *
     * @return the JSON text
     */
    public String toJson() {
        return Utils.json(this);
    }
}

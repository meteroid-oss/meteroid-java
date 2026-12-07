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
 * One kind of credit the invoice is expected to draw.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class UpcomingCredit {
    @JsonProperty("amount")
    private Long amount;

    @JsonProperty("before_tax")
    private Boolean beforeTax;

    @JsonProperty("credit_unit")
    private CreditUnitRef creditUnit;

    @JsonProperty("credit_unit_precision")
    private Integer creditUnitPrecision;

    @JsonProperty("currency")
    private String currency;

    @JsonProperty("kind")
    private GrantKind kind;

    @JsonProperty("label")
    private String label;

    @JsonProperty("subscription")
    private SubscriptionRef subscription;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private UpcomingCredit() {}

    private UpcomingCredit(Builder builder) {
        this.amount = builder.amount;
        this.beforeTax = builder.beforeTax;
        this.creditUnit = builder.creditUnit;
        this.creditUnitPrecision = builder.creditUnitPrecision;
        this.currency = builder.currency;
        this.kind = builder.kind;
        this.label = builder.label;
        this.subscription = builder.subscription;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code UpcomingCredit}.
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
        builder.beforeTax = beforeTax;
        builder.creditUnit = creditUnit;
        builder.creditUnitPrecision = creditUnitPrecision;
        builder.currency = currency;
        builder.kind = kind;
        builder.label = label;
        builder.subscription = subscription;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * In minor units of <code>currency</code>, or of <code>credit_unit</code>.
     *
     * @return the value, never null
     */
    public Long amount() {
        return Utils.required(amount, "amount");
    }

    /**
     * Taken off the charges before tax (promotional credit); otherwise paid on the taxed total.
     *
     * @return the value, never null
     */
    public Boolean beforeTax() {
        return Utils.required(beforeTax, "before_tax");
    }

    /**
     * The credit unit <code>amount</code> is in; absent for a currency.
     *
     * @return the value, empty when unset
     */
    public Optional<CreditUnitRef> creditUnit() {
        return Optional.ofNullable(creditUnit);
    }

    /**
     * Decimal places of <code>credit_unit</code>: amounts are integers of 10^-precision credit.
     *
     * @return the value, empty when unset
     */
    public Optional<Integer> creditUnitPrecision() {
        return Optional.ofNullable(creditUnitPrecision);
    }

    /**
     * The currency of <code>amount</code> (ISO 4217); absent for credit in a credit unit.
     *
     * @return the value, empty when unset
     */
    public Optional<String> currency() {
        return Optional.ofNullable(currency);
    }

    /**
     * The kind of credit.
     *
     * @return the value, never null
     */
    public GrantKind kind() {
        return Utils.required(kind, "kind");
    }

    /**
     * "Included with Scale", "Purchased credit", "Free credit" or "Account balance".
     *
     * @return the value, never null
     */
    public String label() {
        return Utils.required(label, "label");
    }

    /**
     * The subscription the credit belongs to; absent when it pays any of the customer's.
     *
     * @return the value, empty when unset
     */
    public Optional<SubscriptionRef> subscription() {
        return Optional.ofNullable(subscription);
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
        UpcomingCredit that = (UpcomingCredit) o;
        return Objects.equals(amount, that.amount)
                && Objects.equals(beforeTax, that.beforeTax)
                && Objects.equals(creditUnit, that.creditUnit)
                && Objects.equals(creditUnitPrecision, that.creditUnitPrecision)
                && Objects.equals(currency, that.currency)
                && Objects.equals(kind, that.kind)
                && Objects.equals(label, that.label)
                && Objects.equals(subscription, that.subscription)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                amount,
                beforeTax,
                creditUnit,
                creditUnitPrecision,
                currency,
                kind,
                label,
                subscription,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "UpcomingCredit{"
                + "amount="
                + amount
                + ", beforeTax="
                + beforeTax
                + ", creditUnit="
                + creditUnit
                + ", creditUnitPrecision="
                + creditUnitPrecision
                + ", currency="
                + currency
                + ", kind="
                + kind
                + ", label="
                + label
                + ", subscription="
                + subscription
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link UpcomingCredit}. */
    public static final class Builder {
        private Long amount;
        private Boolean beforeTax;
        private CreditUnitRef creditUnit;
        private Integer creditUnitPrecision;
        private String currency;
        private GrantKind kind;
        private String label;
        private SubscriptionRef subscription;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * In minor units of <code>currency</code>, or of <code>credit_unit</code>.
         *
         * @param amount the value
         * @return this builder
         */
        public Builder amount(Long amount) {
            this.amount = amount;
            return this;
        }

        /**
         * Taken off the charges before tax (promotional credit); otherwise paid on the taxed total.
         *
         * @param beforeTax the value
         * @return this builder
         */
        public Builder beforeTax(Boolean beforeTax) {
            this.beforeTax = beforeTax;
            return this;
        }

        /**
         * The credit unit <code>amount</code> is in; absent for a currency.
         *
         * @param creditUnit the value
         * @return this builder
         */
        public Builder creditUnit(CreditUnitRef creditUnit) {
            this.creditUnit = creditUnit;
            return this;
        }

        /**
         * Decimal places of <code>credit_unit</code>: amounts are integers of 10^-precision credit.
         *
         * @param creditUnitPrecision the value
         * @return this builder
         */
        public Builder creditUnitPrecision(Integer creditUnitPrecision) {
            this.creditUnitPrecision = creditUnitPrecision;
            return this;
        }

        /**
         * The currency of <code>amount</code> (ISO 4217); absent for credit in a credit unit.
         *
         * @param currency the value
         * @return this builder
         */
        public Builder currency(String currency) {
            this.currency = currency;
            return this;
        }

        /**
         * The kind of credit.
         *
         * @param kind the value
         * @return this builder
         */
        public Builder kind(GrantKind kind) {
            this.kind = kind;
            return this;
        }

        /**
         * The kind of credit.
         *
         * @param kind the value, known to this version of the SDK or not
         * @return this builder
         */
        public Builder kind(String kind) {
            return kind(GrantKind.of(kind));
        }

        /**
         * "Included with Scale", "Purchased credit", "Free credit" or "Account balance".
         *
         * @param label the value
         * @return this builder
         */
        public Builder label(String label) {
            this.label = label;
            return this;
        }

        /**
         * The subscription the credit belongs to; absent when it pays any of the customer's.
         *
         * @param subscription the value
         * @return this builder
         */
        public Builder subscription(SubscriptionRef subscription) {
            this.subscription = subscription;
            return this;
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
         * The {@code UpcomingCredit}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public UpcomingCredit build() {
            Utils.checkRequired(amount, "amount");
            Utils.checkRequired(beforeTax, "before_tax");
            Utils.checkRequired(kind, "kind");
            Utils.checkRequired(label, "label");
            return new UpcomingCredit(this);
        }
    }

    /**
     * Parse {@code json} as {@code UpcomingCredit}.
     *
     * @param json the JSON text
     * @return the value
     * @throws com.meteroid.exceptions.InvalidDataException if it is not valid JSON of this shape
     */
    public static UpcomingCredit fromJson(String json) {
        return Utils.parse(json, UpcomingCredit.class);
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

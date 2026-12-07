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
import com.meteroid.internal.JsonField;
import com.meteroid.internal.Utils;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;

/**
 * The terms of an automatic top-up, replaced whole. <code>fixed</code> takes <code>amount</code>,
 * <code>to_target</code> a <code>target</code> above <code>threshold</code>.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class AutoTopUpInput {
    @JsonProperty("amount")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Long> amount = JsonField.missing();

    @JsonProperty("at_current_price")
    private Boolean atCurrentPrice;

    @JsonProperty("customer_consent_attested")
    private Boolean customerConsentAttested;

    @JsonProperty("daily_cap")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Long> dailyCap = JsonField.missing();

    @JsonProperty("maximum")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Long> maximum = JsonField.missing();

    @JsonProperty("method")
    private AutoTopUpMethod method;

    @JsonProperty("minimum")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Long> minimum = JsonField.missing();

    @JsonProperty("monthly_cap")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Long> monthlyCap = JsonField.missing();

    @JsonProperty("payment_method")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> paymentMethod = JsonField.missing();

    @JsonProperty("target")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Long> target = JsonField.missing();

    @JsonProperty("threshold")
    private Long threshold;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private AutoTopUpInput() {}

    private AutoTopUpInput(Builder builder) {
        this.amount = builder.amount;
        this.atCurrentPrice = builder.atCurrentPrice;
        this.customerConsentAttested = builder.customerConsentAttested;
        this.dailyCap = builder.dailyCap;
        this.maximum = builder.maximum;
        this.method = builder.method;
        this.minimum = builder.minimum;
        this.monthlyCap = builder.monthlyCap;
        this.paymentMethod = builder.paymentMethod;
        this.target = builder.target;
        this.threshold = builder.threshold;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code AutoTopUpInput}.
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
        builder.atCurrentPrice = atCurrentPrice;
        builder.customerConsentAttested = customerConsentAttested;
        builder.dailyCap = dailyCap;
        builder.maximum = maximum;
        builder.method = method;
        builder.minimum = minimum;
        builder.monthlyCap = monthlyCap;
        builder.paymentMethod = paymentMethod;
        builder.target = target;
        builder.threshold = threshold;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * With <code>fixed</code>: the credit each top-up buys, in minor units of the wallet.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Long> amount() {
        return amount.asOptional();
    }

    /**
     * Credit unit wallets: authorize today's price per credit, lifting a stop a price increase
     * caused.
     *
     * @return the value, empty when unset
     */
    public Optional<Boolean> atCurrentPrice() {
        return Optional.ofNullable(atCurrentPrice);
    }

    /**
     * Attests the customer agreed to automatic charges on these terms. Required to turn automatic
     * top-up on, or to change what it charges, without the customer confirming in the portal.
     *
     * @return the value, empty when unset
     */
    public Optional<Boolean> customerConsentAttested() {
        return Optional.ofNullable(customerConsentAttested);
    }

    /**
     * Most charged in a rolling day, tax included.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Long> dailyCap() {
        return dailyCap.asOptional();
    }

    /**
     * Largest single charge.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Long> maximum() {
        return maximum.asOptional();
    }

    /**
     * How much each top-up buys.
     *
     * @return the value, never null
     */
    public AutoTopUpMethod method() {
        return Utils.required(method, "method");
    }

    /**
     * Smallest single charge.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Long> minimum() {
        return minimum.asOptional();
    }

    /**
     * Most charged in a calendar month (UTC), tax included.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Long> monthlyCap() {
        return monthlyCap.asOptional();
    }

    /**
     * A payment method id; the customer's default at each top-up when left out.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> paymentMethod() {
        return paymentMethod.asOptional();
    }

    /**
     * With <code>to_target</code>: the balance each top-up buys back up to, above <code>threshold
     * </code>.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Long> target() {
        return target.asOptional();
    }

    /**
     * The balance a top-up is bought at, in minor units of the wallet.
     *
     * @return the value, never null
     */
    public Long threshold() {
        return Utils.required(threshold, "threshold");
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
        AutoTopUpInput that = (AutoTopUpInput) o;
        return Objects.equals(amount, that.amount)
                && Objects.equals(atCurrentPrice, that.atCurrentPrice)
                && Objects.equals(customerConsentAttested, that.customerConsentAttested)
                && Objects.equals(dailyCap, that.dailyCap)
                && Objects.equals(maximum, that.maximum)
                && Objects.equals(method, that.method)
                && Objects.equals(minimum, that.minimum)
                && Objects.equals(monthlyCap, that.monthlyCap)
                && Objects.equals(paymentMethod, that.paymentMethod)
                && Objects.equals(target, that.target)
                && Objects.equals(threshold, that.threshold)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                amount,
                atCurrentPrice,
                customerConsentAttested,
                dailyCap,
                maximum,
                method,
                minimum,
                monthlyCap,
                paymentMethod,
                target,
                threshold,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "AutoTopUpInput{"
                + "amount="
                + amount
                + ", atCurrentPrice="
                + atCurrentPrice
                + ", customerConsentAttested="
                + customerConsentAttested
                + ", dailyCap="
                + dailyCap
                + ", maximum="
                + maximum
                + ", method="
                + method
                + ", minimum="
                + minimum
                + ", monthlyCap="
                + monthlyCap
                + ", paymentMethod="
                + paymentMethod
                + ", target="
                + target
                + ", threshold="
                + threshold
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link AutoTopUpInput}. */
    public static final class Builder {
        private JsonField<Long> amount = JsonField.missing();
        private Boolean atCurrentPrice;
        private Boolean customerConsentAttested;
        private JsonField<Long> dailyCap = JsonField.missing();
        private JsonField<Long> maximum = JsonField.missing();
        private AutoTopUpMethod method;
        private JsonField<Long> minimum = JsonField.missing();
        private JsonField<Long> monthlyCap = JsonField.missing();
        private JsonField<String> paymentMethod = JsonField.missing();
        private JsonField<Long> target = JsonField.missing();
        private Long threshold;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * With <code>fixed</code>: the credit each top-up buys, in minor units of the wallet.
         *
         * @param amount the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder amount(Long amount) {
            this.amount = JsonField.ofNullable(amount);
            return this;
        }

        /**
         * Credit unit wallets: authorize today's price per credit, lifting a stop a price increase
         * caused.
         *
         * @param atCurrentPrice the value
         * @return this builder
         */
        public Builder atCurrentPrice(Boolean atCurrentPrice) {
            this.atCurrentPrice = atCurrentPrice;
            return this;
        }

        /**
         * Attests the customer agreed to automatic charges on these terms. Required to turn
         * automatic top-up on, or to change what it charges, without the customer confirming in the
         * portal.
         *
         * @param customerConsentAttested the value
         * @return this builder
         */
        public Builder customerConsentAttested(Boolean customerConsentAttested) {
            this.customerConsentAttested = customerConsentAttested;
            return this;
        }

        /**
         * Most charged in a rolling day, tax included.
         *
         * @param dailyCap the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder dailyCap(Long dailyCap) {
            this.dailyCap = JsonField.ofNullable(dailyCap);
            return this;
        }

        /**
         * Largest single charge.
         *
         * @param maximum the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder maximum(Long maximum) {
            this.maximum = JsonField.ofNullable(maximum);
            return this;
        }

        /**
         * How much each top-up buys.
         *
         * @param method the value
         * @return this builder
         */
        public Builder method(AutoTopUpMethod method) {
            this.method = method;
            return this;
        }

        /**
         * How much each top-up buys.
         *
         * @param method the value, known to this version of the SDK or not
         * @return this builder
         */
        public Builder method(String method) {
            return method(AutoTopUpMethod.of(method));
        }

        /**
         * Smallest single charge.
         *
         * @param minimum the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder minimum(Long minimum) {
            this.minimum = JsonField.ofNullable(minimum);
            return this;
        }

        /**
         * Most charged in a calendar month (UTC), tax included.
         *
         * @param monthlyCap the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder monthlyCap(Long monthlyCap) {
            this.monthlyCap = JsonField.ofNullable(monthlyCap);
            return this;
        }

        /**
         * A payment method id; the customer's default at each top-up when left out.
         *
         * @param paymentMethod the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder paymentMethod(String paymentMethod) {
            this.paymentMethod = JsonField.ofNullable(paymentMethod);
            return this;
        }

        /**
         * With <code>to_target</code>: the balance each top-up buys back up to, above <code>
         * threshold</code>.
         *
         * @param target the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder target(Long target) {
            this.target = JsonField.ofNullable(target);
            return this;
        }

        /**
         * The balance a top-up is bought at, in minor units of the wallet.
         *
         * @param threshold the value
         * @return this builder
         */
        public Builder threshold(Long threshold) {
            this.threshold = threshold;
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
         * The {@code AutoTopUpInput}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public AutoTopUpInput build() {
            Utils.checkRequired(method, "method");
            Utils.checkRequired(threshold, "threshold");
            return new AutoTopUpInput(this);
        }
    }

    /**
     * Parse {@code json} as {@code AutoTopUpInput}.
     *
     * @param json the JSON text
     * @return the value
     * @throws com.meteroid.exceptions.InvalidDataException if it is not valid JSON of this shape
     */
    public static AutoTopUpInput fromJson(String json) {
        return Utils.parse(json, AutoTopUpInput.class);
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

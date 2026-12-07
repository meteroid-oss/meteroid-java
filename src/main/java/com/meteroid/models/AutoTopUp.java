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

import java.time.OffsetDateTime;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;

/**
 * Automatic top-up of the credit that pays any charge: it charges the customer's payment method
 * when the balance falls to <code>threshold</code>. Threshold, amount and target are credit in
 * minor units of the wallet; for a credit unit wallet, the minimum, maximum and caps are money in
 * minor units of the customer's currency.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class AutoTopUp {
    @JsonProperty("amount")
    private Long amount;

    @JsonProperty("customer_consent_attested_at")
    private OffsetDateTime customerConsentAttestedAt;

    @JsonProperty("daily_cap")
    private Long dailyCap;

    @JsonProperty("last_error")
    private String lastError;

    @JsonProperty("last_succeeded_at")
    private OffsetDateTime lastSucceededAt;

    @JsonProperty("maximum")
    private Long maximum;

    @JsonProperty("method")
    private AutoTopUpMethod method;

    @JsonProperty("minimum")
    private Long minimum;

    @JsonProperty("monthly_cap")
    private Long monthlyCap;

    @JsonProperty("payment_method")
    private String paymentMethod;

    @JsonProperty("status")
    private AutoTopUpStatus status;

    @JsonProperty("suspended_at")
    private OffsetDateTime suspendedAt;

    @JsonProperty("target")
    private Long target;

    @JsonProperty("threshold")
    private Long threshold;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private AutoTopUp() {}

    private AutoTopUp(Builder builder) {
        this.amount = builder.amount;
        this.customerConsentAttestedAt = builder.customerConsentAttestedAt;
        this.dailyCap = builder.dailyCap;
        this.lastError = builder.lastError;
        this.lastSucceededAt = builder.lastSucceededAt;
        this.maximum = builder.maximum;
        this.method = builder.method;
        this.minimum = builder.minimum;
        this.monthlyCap = builder.monthlyCap;
        this.paymentMethod = builder.paymentMethod;
        this.status = builder.status;
        this.suspendedAt = builder.suspendedAt;
        this.target = builder.target;
        this.threshold = builder.threshold;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code AutoTopUp}.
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
        builder.customerConsentAttestedAt = customerConsentAttestedAt;
        builder.dailyCap = dailyCap;
        builder.lastError = lastError;
        builder.lastSucceededAt = lastSucceededAt;
        builder.maximum = maximum;
        builder.method = method;
        builder.minimum = minimum;
        builder.monthlyCap = monthlyCap;
        builder.paymentMethod = paymentMethod;
        builder.status = status;
        builder.suspendedAt = suspendedAt;
        builder.target = target;
        builder.threshold = threshold;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * With <code>fixed</code>: the credit each top-up buys.
     *
     * @return the value, empty when unset
     */
    public Optional<Long> amount() {
        return Optional.ofNullable(amount);
    }

    /**
     * When an operator attested the customer agreed to these terms; absent when the customer
     * confirmed them in the portal.
     *
     * @return the value, empty when unset
     */
    public Optional<OffsetDateTime> customerConsentAttestedAt() {
        return Optional.ofNullable(customerConsentAttestedAt);
    }

    /**
     * Most charged in a rolling day, tax included.
     *
     * @return the value, empty when unset
     */
    public Optional<Long> dailyCap() {
        return Optional.ofNullable(dailyCap);
    }

    /**
     * Why the last charge failed.
     *
     * @return the value, empty when unset
     */
    public Optional<String> lastError() {
        return Optional.ofNullable(lastError);
    }

    /**
     * When the last top-up was paid.
     *
     * @return the value, empty when unset
     */
    public Optional<OffsetDateTime> lastSucceededAt() {
        return Optional.ofNullable(lastSucceededAt);
    }

    /**
     * Largest single charge.
     *
     * @return the value, empty when unset
     */
    public Optional<Long> maximum() {
        return Optional.ofNullable(maximum);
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
     * @return the value, empty when unset
     */
    public Optional<Long> minimum() {
        return Optional.ofNullable(minimum);
    }

    /**
     * Most charged in a calendar month (UTC), tax included.
     *
     * @return the value, empty when unset
     */
    public Optional<Long> monthlyCap() {
        return Optional.ofNullable(monthlyCap);
    }

    /**
     * The payment method charged; the customer's default when absent.
     *
     * @return the value, empty when unset
     */
    public Optional<String> paymentMethod() {
        return Optional.ofNullable(paymentMethod);
    }

    /**
     * Whether it charges.
     *
     * @return the value, never null
     */
    public AutoTopUpStatus status() {
        return Utils.required(status, "status");
    }

    /**
     * When it was suspended; absent unless <code>status</code> is <code>suspended</code>.
     *
     * @return the value, empty when unset
     */
    public Optional<OffsetDateTime> suspendedAt() {
        return Optional.ofNullable(suspendedAt);
    }

    /**
     * With <code>to_target</code>: the balance each top-up buys back up to.
     *
     * @return the value, empty when unset
     */
    public Optional<Long> target() {
        return Optional.ofNullable(target);
    }

    /**
     * The balance a top-up is bought at, once it falls to it.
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
        AutoTopUp that = (AutoTopUp) o;
        return Objects.equals(amount, that.amount)
                && Objects.equals(customerConsentAttestedAt, that.customerConsentAttestedAt)
                && Objects.equals(dailyCap, that.dailyCap)
                && Objects.equals(lastError, that.lastError)
                && Objects.equals(lastSucceededAt, that.lastSucceededAt)
                && Objects.equals(maximum, that.maximum)
                && Objects.equals(method, that.method)
                && Objects.equals(minimum, that.minimum)
                && Objects.equals(monthlyCap, that.monthlyCap)
                && Objects.equals(paymentMethod, that.paymentMethod)
                && Objects.equals(status, that.status)
                && Objects.equals(suspendedAt, that.suspendedAt)
                && Objects.equals(target, that.target)
                && Objects.equals(threshold, that.threshold)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                amount,
                customerConsentAttestedAt,
                dailyCap,
                lastError,
                lastSucceededAt,
                maximum,
                method,
                minimum,
                monthlyCap,
                paymentMethod,
                status,
                suspendedAt,
                target,
                threshold,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "AutoTopUp{"
                + "amount="
                + amount
                + ", customerConsentAttestedAt="
                + customerConsentAttestedAt
                + ", dailyCap="
                + dailyCap
                + ", lastError="
                + lastError
                + ", lastSucceededAt="
                + lastSucceededAt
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
                + ", status="
                + status
                + ", suspendedAt="
                + suspendedAt
                + ", target="
                + target
                + ", threshold="
                + threshold
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link AutoTopUp}. */
    public static final class Builder {
        private Long amount;
        private OffsetDateTime customerConsentAttestedAt;
        private Long dailyCap;
        private String lastError;
        private OffsetDateTime lastSucceededAt;
        private Long maximum;
        private AutoTopUpMethod method;
        private Long minimum;
        private Long monthlyCap;
        private String paymentMethod;
        private AutoTopUpStatus status;
        private OffsetDateTime suspendedAt;
        private Long target;
        private Long threshold;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * With <code>fixed</code>: the credit each top-up buys.
         *
         * @param amount the value
         * @return this builder
         */
        public Builder amount(Long amount) {
            this.amount = amount;
            return this;
        }

        /**
         * When an operator attested the customer agreed to these terms; absent when the customer
         * confirmed them in the portal.
         *
         * @param customerConsentAttestedAt the value
         * @return this builder
         */
        public Builder customerConsentAttestedAt(OffsetDateTime customerConsentAttestedAt) {
            this.customerConsentAttestedAt = customerConsentAttestedAt;
            return this;
        }

        /**
         * Most charged in a rolling day, tax included.
         *
         * @param dailyCap the value
         * @return this builder
         */
        public Builder dailyCap(Long dailyCap) {
            this.dailyCap = dailyCap;
            return this;
        }

        /**
         * Why the last charge failed.
         *
         * @param lastError the value
         * @return this builder
         */
        public Builder lastError(String lastError) {
            this.lastError = lastError;
            return this;
        }

        /**
         * When the last top-up was paid.
         *
         * @param lastSucceededAt the value
         * @return this builder
         */
        public Builder lastSucceededAt(OffsetDateTime lastSucceededAt) {
            this.lastSucceededAt = lastSucceededAt;
            return this;
        }

        /**
         * Largest single charge.
         *
         * @param maximum the value
         * @return this builder
         */
        public Builder maximum(Long maximum) {
            this.maximum = maximum;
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
         * @param minimum the value
         * @return this builder
         */
        public Builder minimum(Long minimum) {
            this.minimum = minimum;
            return this;
        }

        /**
         * Most charged in a calendar month (UTC), tax included.
         *
         * @param monthlyCap the value
         * @return this builder
         */
        public Builder monthlyCap(Long monthlyCap) {
            this.monthlyCap = monthlyCap;
            return this;
        }

        /**
         * The payment method charged; the customer's default when absent.
         *
         * @param paymentMethod the value
         * @return this builder
         */
        public Builder paymentMethod(String paymentMethod) {
            this.paymentMethod = paymentMethod;
            return this;
        }

        /**
         * Whether it charges.
         *
         * @param status the value
         * @return this builder
         */
        public Builder status(AutoTopUpStatus status) {
            this.status = status;
            return this;
        }

        /**
         * Whether it charges.
         *
         * @param status the value, known to this version of the SDK or not
         * @return this builder
         */
        public Builder status(String status) {
            return status(AutoTopUpStatus.of(status));
        }

        /**
         * When it was suspended; absent unless <code>status</code> is <code>suspended</code>.
         *
         * @param suspendedAt the value
         * @return this builder
         */
        public Builder suspendedAt(OffsetDateTime suspendedAt) {
            this.suspendedAt = suspendedAt;
            return this;
        }

        /**
         * With <code>to_target</code>: the balance each top-up buys back up to.
         *
         * @param target the value
         * @return this builder
         */
        public Builder target(Long target) {
            this.target = target;
            return this;
        }

        /**
         * The balance a top-up is bought at, once it falls to it.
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
         * The {@code AutoTopUp}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public AutoTopUp build() {
            Utils.checkRequired(method, "method");
            Utils.checkRequired(status, "status");
            Utils.checkRequired(threshold, "threshold");
            return new AutoTopUp(this);
        }
    }

    /**
     * Parse {@code json} as {@code AutoTopUp}.
     *
     * @param json the JSON text
     * @return the value
     * @throws com.meteroid.exceptions.InvalidDataException if it is not valid JSON of this shape
     */
    public static AutoTopUp fromJson(String json) {
        return Utils.parse(json, AutoTopUp.class);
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

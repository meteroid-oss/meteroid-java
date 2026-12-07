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
 * Whether a customer may keep consuming what their prepaid credit pays for.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class WalletCheck {
    @JsonProperty("allowed")
    private Boolean allowed;

    @JsonProperty("as_of")
    private OffsetDateTime asOf;

    @JsonProperty("balance")
    private Long balance;

    @JsonProperty("credit_unit")
    private CreditUnitRef creditUnit;

    @JsonProperty("credit_unit_precision")
    private Integer creditUnitPrecision;

    @JsonProperty("currency")
    private String currency;

    @JsonProperty("denies_at_zero")
    private Boolean deniesAtZero;

    @JsonProperty("exhausted")
    private Boolean exhausted;

    @JsonProperty("lag_ms")
    private Long lagMs;

    @JsonProperty("shared_balance")
    private Long sharedBalance;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private WalletCheck() {}

    private WalletCheck(Builder builder) {
        this.allowed = builder.allowed;
        this.asOf = builder.asOf;
        this.balance = builder.balance;
        this.creditUnit = builder.creditUnit;
        this.creditUnitPrecision = builder.creditUnitPrecision;
        this.currency = builder.currency;
        this.deniesAtZero = builder.deniesAtZero;
        this.exhausted = builder.exhausted;
        this.lagMs = builder.lagMs;
        this.sharedBalance = builder.sharedBalance;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code WalletCheck}.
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
        builder.allowed = allowed;
        builder.asOf = asOf;
        builder.balance = balance;
        builder.creditUnit = creditUnit;
        builder.creditUnitPrecision = creditUnitPrecision;
        builder.currency = currency;
        builder.deniesAtZero = deniesAtZero;
        builder.exhausted = exhausted;
        builder.lagMs = lagMs;
        builder.sharedBalance = sharedBalance;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * False only once the credit is used up and usage stops at zero, as <code>allowed</code>
     * answers an entitlement check. A customer without a wallet does not prepay and is always
     * allowed.
     *
     * @return the value, never null
     */
    public Boolean allowed() {
        return Utils.required(allowed, "allowed");
    }

    /**
     * When <code>balance</code> was computed.
     *
     * @return the value, never null
     */
    public OffsetDateTime asOf() {
        return Utils.required(asOf, "as_of");
    }

    /**
     * Credit on account net of the usage not invoiced yet that it will pay, in minor units of
     * <code>currency</code> or <code>credit_unit</code>; with <code>product</code> or <code>
     * subscription</code>, only the credit that can pay it.
     *
     * @return the value, never null
     */
    public Long balance() {
        return Utils.required(balance, "balance");
    }

    /**
     * The credit unit checked; absent for a currency.
     *
     * @return the value, empty when unset
     */
    public Optional<CreditUnitRef> creditUnit() {
        return Optional.ofNullable(creditUnit);
    }

    /**
     * Decimal places of <code>credit_unit</code>: <code>balance</code> is in integers of
     * 10^-precision credit.
     *
     * @return the value, empty when unset
     */
    public Optional<Integer> creditUnitPrecision() {
        return Optional.ofNullable(creditUnitPrecision);
    }

    /**
     * Absent when a credit unit was checked.
     *
     * @return the value, empty when unset
     */
    public Optional<String> currency() {
        return Optional.ofNullable(currency);
    }

    /**
     * Usage is refused as soon as the credit is used up.
     *
     * @return the value, never null
     */
    public Boolean deniesAtZero() {
        return Utils.required(deniesAtZero, "denies_at_zero");
    }

    /**
     * The credit is used up, whether or not usage stops: warn without refusing.
     *
     * @return the value, never null
     */
    public Boolean exhausted() {
        return Utils.required(exhausted, "exhausted");
    }

    /**
     * Age of <code>balance</code>, in milliseconds.
     *
     * @return the value, never null
     */
    public Long lagMs() {
        return Utils.required(lagMs, "lag_ms");
    }

    /**
     * With <code>subscription</code> only: the part of <code>balance</code> that belongs to no
     * subscription, which the customer's other subscriptions can spend too.
     *
     * @return the value, empty when unset
     */
    public Optional<Long> sharedBalance() {
        return Optional.ofNullable(sharedBalance);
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
        WalletCheck that = (WalletCheck) o;
        return Objects.equals(allowed, that.allowed)
                && Objects.equals(asOf, that.asOf)
                && Objects.equals(balance, that.balance)
                && Objects.equals(creditUnit, that.creditUnit)
                && Objects.equals(creditUnitPrecision, that.creditUnitPrecision)
                && Objects.equals(currency, that.currency)
                && Objects.equals(deniesAtZero, that.deniesAtZero)
                && Objects.equals(exhausted, that.exhausted)
                && Objects.equals(lagMs, that.lagMs)
                && Objects.equals(sharedBalance, that.sharedBalance)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                allowed,
                asOf,
                balance,
                creditUnit,
                creditUnitPrecision,
                currency,
                deniesAtZero,
                exhausted,
                lagMs,
                sharedBalance,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "WalletCheck{"
                + "allowed="
                + allowed
                + ", asOf="
                + asOf
                + ", balance="
                + balance
                + ", creditUnit="
                + creditUnit
                + ", creditUnitPrecision="
                + creditUnitPrecision
                + ", currency="
                + currency
                + ", deniesAtZero="
                + deniesAtZero
                + ", exhausted="
                + exhausted
                + ", lagMs="
                + lagMs
                + ", sharedBalance="
                + sharedBalance
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link WalletCheck}. */
    public static final class Builder {
        private Boolean allowed;
        private OffsetDateTime asOf;
        private Long balance;
        private CreditUnitRef creditUnit;
        private Integer creditUnitPrecision;
        private String currency;
        private Boolean deniesAtZero;
        private Boolean exhausted;
        private Long lagMs;
        private Long sharedBalance;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * False only once the credit is used up and usage stops at zero, as <code>allowed</code>
         * answers an entitlement check. A customer without a wallet does not prepay and is always
         * allowed.
         *
         * @param allowed the value
         * @return this builder
         */
        public Builder allowed(Boolean allowed) {
            this.allowed = allowed;
            return this;
        }

        /**
         * When <code>balance</code> was computed.
         *
         * @param asOf the value
         * @return this builder
         */
        public Builder asOf(OffsetDateTime asOf) {
            this.asOf = asOf;
            return this;
        }

        /**
         * Credit on account net of the usage not invoiced yet that it will pay, in minor units of
         * <code>currency</code> or <code>credit_unit</code>; with <code>product</code> or <code>
         * subscription</code>, only the credit that can pay it.
         *
         * @param balance the value
         * @return this builder
         */
        public Builder balance(Long balance) {
            this.balance = balance;
            return this;
        }

        /**
         * The credit unit checked; absent for a currency.
         *
         * @param creditUnit the value
         * @return this builder
         */
        public Builder creditUnit(CreditUnitRef creditUnit) {
            this.creditUnit = creditUnit;
            return this;
        }

        /**
         * Decimal places of <code>credit_unit</code>: <code>balance</code> is in integers of
         * 10^-precision credit.
         *
         * @param creditUnitPrecision the value
         * @return this builder
         */
        public Builder creditUnitPrecision(Integer creditUnitPrecision) {
            this.creditUnitPrecision = creditUnitPrecision;
            return this;
        }

        /**
         * Absent when a credit unit was checked.
         *
         * @param currency the value
         * @return this builder
         */
        public Builder currency(String currency) {
            this.currency = currency;
            return this;
        }

        /**
         * Usage is refused as soon as the credit is used up.
         *
         * @param deniesAtZero the value
         * @return this builder
         */
        public Builder deniesAtZero(Boolean deniesAtZero) {
            this.deniesAtZero = deniesAtZero;
            return this;
        }

        /**
         * The credit is used up, whether or not usage stops: warn without refusing.
         *
         * @param exhausted the value
         * @return this builder
         */
        public Builder exhausted(Boolean exhausted) {
            this.exhausted = exhausted;
            return this;
        }

        /**
         * Age of <code>balance</code>, in milliseconds.
         *
         * @param lagMs the value
         * @return this builder
         */
        public Builder lagMs(Long lagMs) {
            this.lagMs = lagMs;
            return this;
        }

        /**
         * With <code>subscription</code> only: the part of <code>balance</code> that belongs to no
         * subscription, which the customer's other subscriptions can spend too.
         *
         * @param sharedBalance the value
         * @return this builder
         */
        public Builder sharedBalance(Long sharedBalance) {
            this.sharedBalance = sharedBalance;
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
         * The {@code WalletCheck}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public WalletCheck build() {
            Utils.checkRequired(allowed, "allowed");
            Utils.checkRequired(asOf, "as_of");
            Utils.checkRequired(balance, "balance");
            Utils.checkRequired(deniesAtZero, "denies_at_zero");
            Utils.checkRequired(exhausted, "exhausted");
            Utils.checkRequired(lagMs, "lag_ms");
            return new WalletCheck(this);
        }
    }

    /**
     * Parse {@code json} as {@code WalletCheck}.
     *
     * @param json the JSON text
     * @return the value
     * @throws com.meteroid.exceptions.InvalidDataException if it is not valid JSON of this shape
     */
    public static WalletCheck fromJson(String json) {
        return Utils.parse(json, WalletCheck.class);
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

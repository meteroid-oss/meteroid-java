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
 * A wallet's balance (credit on account net of usage not invoiced yet) fell below one of its
 * low-balance thresholds. Amounts in minor units of the wallet.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class WalletBalanceLowEventData {
    @JsonProperty("balance")
    private Long balance;

    @JsonProperty("customer")
    private CustomerRef customer;

    @JsonProperty("shared_balance")
    private Long sharedBalance;

    @JsonProperty("threshold")
    private Long threshold;

    @JsonProperty("wallet")
    private Wallet wallet;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private WalletBalanceLowEventData() {}

    private WalletBalanceLowEventData(Builder builder) {
        this.balance = builder.balance;
        this.customer = builder.customer;
        this.sharedBalance = builder.sharedBalance;
        this.threshold = builder.threshold;
        this.wallet = builder.wallet;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code WalletBalanceLowEventData}.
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
        builder.balance = balance;
        builder.customer = customer;
        builder.sharedBalance = sharedBalance;
        builder.threshold = threshold;
        builder.wallet = wallet;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The balance that crossed the threshold.
     *
     * @return the value, never null
     */
    public Long balance() {
        return Utils.required(balance, "balance");
    }

    /**
     * The {@code customer} property.
     *
     * @return the value, never null
     */
    public CustomerRef customer() {
        return Utils.required(customer, "customer");
    }

    /**
     * The balance any subscription can use, when only part of <code>balance</code> is.
     *
     * @return the value, empty when unset
     */
    public Optional<Long> sharedBalance() {
        return Optional.ofNullable(sharedBalance);
    }

    /**
     * The {@code threshold} property.
     *
     * @return the value, never null
     */
    public Long threshold() {
        return Utils.required(threshold, "threshold");
    }

    /**
     * The wallet, as <code>GET /customers/{id}/wallets/{wallet}</code> reads it.
     *
     * @return the value, never null
     */
    public Wallet wallet() {
        return Utils.required(wallet, "wallet");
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
        WalletBalanceLowEventData that = (WalletBalanceLowEventData) o;
        return Objects.equals(balance, that.balance)
                && Objects.equals(customer, that.customer)
                && Objects.equals(sharedBalance, that.sharedBalance)
                && Objects.equals(threshold, that.threshold)
                && Objects.equals(wallet, that.wallet)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                balance, customer, sharedBalance, threshold, wallet, additionalProperties);
    }

    @Override
    public String toString() {
        return "WalletBalanceLowEventData{"
                + "balance="
                + balance
                + ", customer="
                + customer
                + ", sharedBalance="
                + sharedBalance
                + ", threshold="
                + threshold
                + ", wallet="
                + wallet
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link WalletBalanceLowEventData}. */
    public static final class Builder {
        private Long balance;
        private CustomerRef customer;
        private Long sharedBalance;
        private Long threshold;
        private Wallet wallet;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The balance that crossed the threshold.
         *
         * @param balance the value
         * @return this builder
         */
        public Builder balance(Long balance) {
            this.balance = balance;
            return this;
        }

        /**
         * The {@code customer} property.
         *
         * @param customer the value
         * @return this builder
         */
        public Builder customer(CustomerRef customer) {
            this.customer = customer;
            return this;
        }

        /**
         * The balance any subscription can use, when only part of <code>balance</code> is.
         *
         * @param sharedBalance the value
         * @return this builder
         */
        public Builder sharedBalance(Long sharedBalance) {
            this.sharedBalance = sharedBalance;
            return this;
        }

        /**
         * The {@code threshold} property.
         *
         * @param threshold the value
         * @return this builder
         */
        public Builder threshold(Long threshold) {
            this.threshold = threshold;
            return this;
        }

        /**
         * The wallet, as <code>GET /customers/{id}/wallets/{wallet}</code> reads it.
         *
         * @param wallet the value
         * @return this builder
         */
        public Builder wallet(Wallet wallet) {
            this.wallet = wallet;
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
         * The {@code WalletBalanceLowEventData}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public WalletBalanceLowEventData build() {
            Utils.checkRequired(balance, "balance");
            Utils.checkRequired(customer, "customer");
            Utils.checkRequired(threshold, "threshold");
            Utils.checkRequired(wallet, "wallet");
            return new WalletBalanceLowEventData(this);
        }
    }

    /**
     * Parse {@code json} as {@code WalletBalanceLowEventData}.
     *
     * @param json the JSON text
     * @return the value
     * @throws com.meteroid.exceptions.InvalidDataException if it is not valid JSON of this shape
     */
    public static WalletBalanceLowEventData fromJson(String json) {
        return Utils.parse(json, WalletBalanceLowEventData.class);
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

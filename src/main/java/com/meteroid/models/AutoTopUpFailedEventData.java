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
 * An automatic top-up's charge failed (<code>wallet.auto_top_up_failed</code>), or failed often
 * enough to suspend it (<code>wallet.auto_top_up_suspended</code>).
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class AutoTopUpFailedEventData {
    @JsonProperty("amount")
    private Long amount;

    @JsonProperty("consecutive_failures")
    private Integer consecutiveFailures;

    @JsonProperty("currency")
    private String currency;

    @JsonProperty("customer")
    private CustomerRef customer;

    @JsonProperty("error")
    private String error;

    @JsonProperty("suspended_at")
    private OffsetDateTime suspendedAt;

    @JsonProperty("wallet")
    private Wallet wallet;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private AutoTopUpFailedEventData() {}

    private AutoTopUpFailedEventData(Builder builder) {
        this.amount = builder.amount;
        this.consecutiveFailures = builder.consecutiveFailures;
        this.currency = builder.currency;
        this.customer = builder.customer;
        this.error = builder.error;
        this.suspendedAt = builder.suspendedAt;
        this.wallet = builder.wallet;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code AutoTopUpFailedEventData}.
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
        builder.consecutiveFailures = consecutiveFailures;
        builder.currency = currency;
        builder.customer = customer;
        builder.error = error;
        builder.suspendedAt = suspendedAt;
        builder.wallet = wallet;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The credit the charge would have bought, in minor units of the wallet.
     *
     * @return the value, never null
     */
    public Long amount() {
        return Utils.required(amount, "amount");
    }

    /**
     * The {@code consecutive_failures} property.
     *
     * @return the value, never null
     */
    public Integer consecutiveFailures() {
        return Utils.required(consecutiveFailures, "consecutive_failures");
    }

    /**
     * The wallet's currency, or its credit unit's code.
     *
     * @return the value, never null
     */
    public String currency() {
        return Utils.required(currency, "currency");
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
     * The {@code error} property.
     *
     * @return the value, never null
     */
    public String error() {
        return Utils.required(error, "error");
    }

    /**
     * The {@code suspended_at} property.
     *
     * @return the value, empty when unset
     */
    public Optional<OffsetDateTime> suspendedAt() {
        return Optional.ofNullable(suspendedAt);
    }

    /**
     * The wallet, with its automatic top-up, as <code>GET /customers/{id}/wallets/{wallet}</code>
     * reads it.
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
        AutoTopUpFailedEventData that = (AutoTopUpFailedEventData) o;
        return Objects.equals(amount, that.amount)
                && Objects.equals(consecutiveFailures, that.consecutiveFailures)
                && Objects.equals(currency, that.currency)
                && Objects.equals(customer, that.customer)
                && Objects.equals(error, that.error)
                && Objects.equals(suspendedAt, that.suspendedAt)
                && Objects.equals(wallet, that.wallet)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                amount,
                consecutiveFailures,
                currency,
                customer,
                error,
                suspendedAt,
                wallet,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "AutoTopUpFailedEventData{"
                + "amount="
                + amount
                + ", consecutiveFailures="
                + consecutiveFailures
                + ", currency="
                + currency
                + ", customer="
                + customer
                + ", error="
                + error
                + ", suspendedAt="
                + suspendedAt
                + ", wallet="
                + wallet
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link AutoTopUpFailedEventData}. */
    public static final class Builder {
        private Long amount;
        private Integer consecutiveFailures;
        private String currency;
        private CustomerRef customer;
        private String error;
        private OffsetDateTime suspendedAt;
        private Wallet wallet;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The credit the charge would have bought, in minor units of the wallet.
         *
         * @param amount the value
         * @return this builder
         */
        public Builder amount(Long amount) {
            this.amount = amount;
            return this;
        }

        /**
         * The {@code consecutive_failures} property.
         *
         * @param consecutiveFailures the value
         * @return this builder
         */
        public Builder consecutiveFailures(Integer consecutiveFailures) {
            this.consecutiveFailures = consecutiveFailures;
            return this;
        }

        /**
         * The wallet's currency, or its credit unit's code.
         *
         * @param currency the value
         * @return this builder
         */
        public Builder currency(String currency) {
            this.currency = currency;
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
         * The {@code error} property.
         *
         * @param error the value
         * @return this builder
         */
        public Builder error(String error) {
            this.error = error;
            return this;
        }

        /**
         * The {@code suspended_at} property.
         *
         * @param suspendedAt the value
         * @return this builder
         */
        public Builder suspendedAt(OffsetDateTime suspendedAt) {
            this.suspendedAt = suspendedAt;
            return this;
        }

        /**
         * The wallet, with its automatic top-up, as <code>GET /customers/{id}/wallets/{wallet}
         * </code> reads it.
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
         * The {@code AutoTopUpFailedEventData}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public AutoTopUpFailedEventData build() {
            Utils.checkRequired(amount, "amount");
            Utils.checkRequired(consecutiveFailures, "consecutive_failures");
            Utils.checkRequired(currency, "currency");
            Utils.checkRequired(customer, "customer");
            Utils.checkRequired(error, "error");
            Utils.checkRequired(wallet, "wallet");
            return new AutoTopUpFailedEventData(this);
        }
    }

    /**
     * Parse {@code json} as {@code AutoTopUpFailedEventData}.
     *
     * @param json the JSON text
     * @return the value
     * @throws com.meteroid.exceptions.InvalidDataException if it is not valid JSON of this shape
     */
    public static AutoTopUpFailedEventData fromJson(String json) {
        return Utils.parse(json, AutoTopUpFailedEventData.class);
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

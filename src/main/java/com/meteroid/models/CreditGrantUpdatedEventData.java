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
 * A grant not in effect yet was dated again, as the trial its offer counts from moved; no credit
 * moved.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class CreditGrantUpdatedEventData {
    @JsonProperty("credit_grant")
    private CustomerCreditGrant creditGrant;

    @JsonProperty("customer")
    private CustomerRef customer;

    @JsonProperty("effective_at")
    private OffsetDateTime effectiveAt;

    @JsonProperty("expires_at")
    private OffsetDateTime expiresAt;

    @JsonProperty("wallet")
    private Wallet wallet;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private CreditGrantUpdatedEventData() {}

    private CreditGrantUpdatedEventData(Builder builder) {
        this.creditGrant = builder.creditGrant;
        this.customer = builder.customer;
        this.effectiveAt = builder.effectiveAt;
        this.expiresAt = builder.expiresAt;
        this.wallet = builder.wallet;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code CreditGrantUpdatedEventData}.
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
        builder.creditGrant = creditGrant;
        builder.customer = customer;
        builder.effectiveAt = effectiveAt;
        builder.expiresAt = expiresAt;
        builder.wallet = wallet;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The grant, as <code>GET /customers/{id_or_external_id}/credit-grants/{id}</code> reads it.
     *
     * @return the value, never null
     */
    public CustomerCreditGrant creditGrant() {
        return Utils.required(creditGrant, "credit_grant");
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
     * When its credit becomes usable, as dated again.
     *
     * @return the value, never null
     */
    public OffsetDateTime effectiveAt() {
        return Utils.required(effectiveAt, "effective_at");
    }

    /**
     * When its credit expires, as dated again; absent when it never does.
     *
     * @return the value, empty when unset
     */
    public Optional<OffsetDateTime> expiresAt() {
        return Optional.ofNullable(expiresAt);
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
        CreditGrantUpdatedEventData that = (CreditGrantUpdatedEventData) o;
        return Objects.equals(creditGrant, that.creditGrant)
                && Objects.equals(customer, that.customer)
                && Objects.equals(effectiveAt, that.effectiveAt)
                && Objects.equals(expiresAt, that.expiresAt)
                && Objects.equals(wallet, that.wallet)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                creditGrant, customer, effectiveAt, expiresAt, wallet, additionalProperties);
    }

    @Override
    public String toString() {
        return "CreditGrantUpdatedEventData{"
                + "creditGrant="
                + creditGrant
                + ", customer="
                + customer
                + ", effectiveAt="
                + effectiveAt
                + ", expiresAt="
                + expiresAt
                + ", wallet="
                + wallet
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link CreditGrantUpdatedEventData}. */
    public static final class Builder {
        private CustomerCreditGrant creditGrant;
        private CustomerRef customer;
        private OffsetDateTime effectiveAt;
        private OffsetDateTime expiresAt;
        private Wallet wallet;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The grant, as <code>GET /customers/{id_or_external_id}/credit-grants/{id}</code> reads
         * it.
         *
         * @param creditGrant the value
         * @return this builder
         */
        public Builder creditGrant(CustomerCreditGrant creditGrant) {
            this.creditGrant = creditGrant;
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
         * When its credit becomes usable, as dated again.
         *
         * @param effectiveAt the value
         * @return this builder
         */
        public Builder effectiveAt(OffsetDateTime effectiveAt) {
            this.effectiveAt = effectiveAt;
            return this;
        }

        /**
         * When its credit expires, as dated again; absent when it never does.
         *
         * @param expiresAt the value
         * @return this builder
         */
        public Builder expiresAt(OffsetDateTime expiresAt) {
            this.expiresAt = expiresAt;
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
         * The {@code CreditGrantUpdatedEventData}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public CreditGrantUpdatedEventData build() {
            Utils.checkRequired(creditGrant, "credit_grant");
            Utils.checkRequired(customer, "customer");
            Utils.checkRequired(effectiveAt, "effective_at");
            Utils.checkRequired(wallet, "wallet");
            return new CreditGrantUpdatedEventData(this);
        }
    }

    /**
     * Parse {@code json} as {@code CreditGrantUpdatedEventData}.
     *
     * @param json the JSON text
     * @return the value
     * @throws com.meteroid.exceptions.InvalidDataException if it is not valid JSON of this shape
     */
    public static CreditGrantUpdatedEventData fromJson(String json) {
        return Utils.parse(json, CreditGrantUpdatedEventData.class);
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

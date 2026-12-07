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

/**
 * What was left of a grant lapsed: it expired, or the subscription it was for ended.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class CreditGrantExpiredEventData {
    @JsonProperty("credit_grant")
    private CustomerCreditGrant creditGrant;

    @JsonProperty("customer")
    private CustomerRef customer;

    @JsonProperty("expired_amount")
    private Long expiredAmount;

    @JsonProperty("expired_at")
    private OffsetDateTime expiredAt;

    @JsonProperty("ledger_entry")
    private LedgerEntry ledgerEntry;

    @JsonProperty("reason")
    private GrantLapseReason reason;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private CreditGrantExpiredEventData() {}

    private CreditGrantExpiredEventData(Builder builder) {
        this.creditGrant = builder.creditGrant;
        this.customer = builder.customer;
        this.expiredAmount = builder.expiredAmount;
        this.expiredAt = builder.expiredAt;
        this.ledgerEntry = builder.ledgerEntry;
        this.reason = builder.reason;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code CreditGrantExpiredEventData}.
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
        builder.expiredAmount = expiredAmount;
        builder.expiredAt = expiredAt;
        builder.ledgerEntry = ledgerEntry;
        builder.reason = reason;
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
     * In minor units of the wallet.
     *
     * @return the value, never null
     */
    public Long expiredAmount() {
        return Utils.required(expiredAmount, "expired_amount");
    }

    /**
     * The {@code expired_at} property.
     *
     * @return the value, never null
     */
    public OffsetDateTime expiredAt() {
        return Utils.required(expiredAt, "expired_at");
    }

    /**
     * The lapse, as <code>GET /customers/{id}/credit-ledger</code> lists it.
     *
     * @return the value, never null
     */
    public LedgerEntry ledgerEntry() {
        return Utils.required(ledgerEntry, "ledger_entry");
    }

    /**
     * The {@code reason} property.
     *
     * @return the value, never null
     */
    public GrantLapseReason reason() {
        return Utils.required(reason, "reason");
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
        CreditGrantExpiredEventData that = (CreditGrantExpiredEventData) o;
        return Objects.equals(creditGrant, that.creditGrant)
                && Objects.equals(customer, that.customer)
                && Objects.equals(expiredAmount, that.expiredAmount)
                && Objects.equals(expiredAt, that.expiredAt)
                && Objects.equals(ledgerEntry, that.ledgerEntry)
                && Objects.equals(reason, that.reason)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                creditGrant,
                customer,
                expiredAmount,
                expiredAt,
                ledgerEntry,
                reason,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "CreditGrantExpiredEventData{"
                + "creditGrant="
                + creditGrant
                + ", customer="
                + customer
                + ", expiredAmount="
                + expiredAmount
                + ", expiredAt="
                + expiredAt
                + ", ledgerEntry="
                + ledgerEntry
                + ", reason="
                + reason
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link CreditGrantExpiredEventData}. */
    public static final class Builder {
        private CustomerCreditGrant creditGrant;
        private CustomerRef customer;
        private Long expiredAmount;
        private OffsetDateTime expiredAt;
        private LedgerEntry ledgerEntry;
        private GrantLapseReason reason;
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
         * In minor units of the wallet.
         *
         * @param expiredAmount the value
         * @return this builder
         */
        public Builder expiredAmount(Long expiredAmount) {
            this.expiredAmount = expiredAmount;
            return this;
        }

        /**
         * The {@code expired_at} property.
         *
         * @param expiredAt the value
         * @return this builder
         */
        public Builder expiredAt(OffsetDateTime expiredAt) {
            this.expiredAt = expiredAt;
            return this;
        }

        /**
         * The lapse, as <code>GET /customers/{id}/credit-ledger</code> lists it.
         *
         * @param ledgerEntry the value
         * @return this builder
         */
        public Builder ledgerEntry(LedgerEntry ledgerEntry) {
            this.ledgerEntry = ledgerEntry;
            return this;
        }

        /**
         * The {@code reason} property.
         *
         * @param reason the value
         * @return this builder
         */
        public Builder reason(GrantLapseReason reason) {
            this.reason = reason;
            return this;
        }

        /**
         * The {@code reason} property.
         *
         * @param reason the value, known to this version of the SDK or not
         * @return this builder
         */
        public Builder reason(String reason) {
            return reason(GrantLapseReason.of(reason));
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
         * The {@code CreditGrantExpiredEventData}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public CreditGrantExpiredEventData build() {
            Utils.checkRequired(creditGrant, "credit_grant");
            Utils.checkRequired(customer, "customer");
            Utils.checkRequired(expiredAmount, "expired_amount");
            Utils.checkRequired(expiredAt, "expired_at");
            Utils.checkRequired(ledgerEntry, "ledger_entry");
            Utils.checkRequired(reason, "reason");
            return new CreditGrantExpiredEventData(this);
        }
    }

    /**
     * Parse {@code json} as {@code CreditGrantExpiredEventData}.
     *
     * @param json the JSON text
     * @return the value
     * @throws com.meteroid.exceptions.InvalidDataException if it is not valid JSON of this shape
     */
    public static CreditGrantExpiredEventData fromJson(String json) {
        return Utils.parse(json, CreditGrantExpiredEventData.class);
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

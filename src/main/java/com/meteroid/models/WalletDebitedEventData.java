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
 * Credit leaving a wallet: applied to an invoice, taken back by a credit note, or removed by hand.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class WalletDebitedEventData {
    @JsonProperty("actor")
    private EventActor actor;

    @JsonProperty("credit_grant")
    private CustomerCreditGrant creditGrant;

    @JsonProperty("customer")
    private CustomerRef customer;

    @JsonProperty("ledger_entry")
    private LedgerEntry ledgerEntry;

    @JsonProperty("reason")
    private String reason;

    @JsonProperty("wallet")
    private Wallet wallet;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private WalletDebitedEventData() {}

    private WalletDebitedEventData(Builder builder) {
        this.actor = builder.actor;
        this.creditGrant = builder.creditGrant;
        this.customer = builder.customer;
        this.ledgerEntry = builder.ledgerEntry;
        this.reason = builder.reason;
        this.wallet = builder.wallet;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code WalletDebitedEventData}.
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
        builder.actor = actor;
        builder.creditGrant = creditGrant;
        builder.customer = customer;
        builder.ledgerEntry = ledgerEntry;
        builder.reason = reason;
        builder.wallet = wallet;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * Who removed it by hand.
     *
     * @return the value, empty when unset
     */
    public Optional<EventActor> actor() {
        return Optional.ofNullable(actor);
    }

    /**
     * The grant the credit left, as <code>GET /customers/{id_or_external_id}/credit-grants/{id}
     * </code> reads it.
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
     * The movement, as <code>GET /customers/{id}/credit-ledger</code> lists it.
     *
     * @return the value, never null
     */
    public LedgerEntry ledgerEntry() {
        return Utils.required(ledgerEntry, "ledger_entry");
    }

    /**
     * Why the credit left, as it was recorded.
     *
     * @return the value, never null
     */
    public String reason() {
        return Utils.required(reason, "reason");
    }

    /**
     * The wallet after the movement, as <code>GET /customers/{id}/wallets/{wallet}</code> reads it.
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
        WalletDebitedEventData that = (WalletDebitedEventData) o;
        return Objects.equals(actor, that.actor)
                && Objects.equals(creditGrant, that.creditGrant)
                && Objects.equals(customer, that.customer)
                && Objects.equals(ledgerEntry, that.ledgerEntry)
                && Objects.equals(reason, that.reason)
                && Objects.equals(wallet, that.wallet)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                actor, creditGrant, customer, ledgerEntry, reason, wallet, additionalProperties);
    }

    @Override
    public String toString() {
        return "WalletDebitedEventData{"
                + "actor="
                + actor
                + ", creditGrant="
                + creditGrant
                + ", customer="
                + customer
                + ", ledgerEntry="
                + ledgerEntry
                + ", reason="
                + reason
                + ", wallet="
                + wallet
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link WalletDebitedEventData}. */
    public static final class Builder {
        private EventActor actor;
        private CustomerCreditGrant creditGrant;
        private CustomerRef customer;
        private LedgerEntry ledgerEntry;
        private String reason;
        private Wallet wallet;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * Who removed it by hand.
         *
         * @param actor the value
         * @return this builder
         */
        public Builder actor(EventActor actor) {
            this.actor = actor;
            return this;
        }

        /**
         * The grant the credit left, as <code>GET /customers/{id_or_external_id}/credit-grants/{id}
         * </code> reads it.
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
         * The movement, as <code>GET /customers/{id}/credit-ledger</code> lists it.
         *
         * @param ledgerEntry the value
         * @return this builder
         */
        public Builder ledgerEntry(LedgerEntry ledgerEntry) {
            this.ledgerEntry = ledgerEntry;
            return this;
        }

        /**
         * Why the credit left, as it was recorded.
         *
         * @param reason the value
         * @return this builder
         */
        public Builder reason(String reason) {
            this.reason = reason;
            return this;
        }

        /**
         * The wallet after the movement, as <code>GET /customers/{id}/wallets/{wallet}</code> reads
         * it.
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
         * The {@code WalletDebitedEventData}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public WalletDebitedEventData build() {
            Utils.checkRequired(creditGrant, "credit_grant");
            Utils.checkRequired(customer, "customer");
            Utils.checkRequired(ledgerEntry, "ledger_entry");
            Utils.checkRequired(reason, "reason");
            Utils.checkRequired(wallet, "wallet");
            return new WalletDebitedEventData(this);
        }
    }

    /**
     * Parse {@code json} as {@code WalletDebitedEventData}.
     *
     * @param json the JSON text
     * @return the value
     * @throws com.meteroid.exceptions.InvalidDataException if it is not valid JSON of this shape
     */
    public static WalletDebitedEventData fromJson(String json) {
        return Utils.parse(json, WalletDebitedEventData.class);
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

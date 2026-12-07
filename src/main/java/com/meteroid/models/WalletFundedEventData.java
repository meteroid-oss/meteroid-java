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

/**
 * Credit added to a wallet: a purchase, a top-up, a plan's credit, a coupon, a credit note, a grant
 * by hand, or what a voided invoice gave back.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class WalletFundedEventData {
    @JsonProperty("credit_grant")
    private CustomerCreditGrant creditGrant;

    @JsonProperty("customer")
    private CustomerRef customer;

    @JsonProperty("ledger_entry")
    private LedgerEntry ledgerEntry;

    @JsonProperty("source")
    private GrantSource source;

    @JsonProperty("wallet")
    private Wallet wallet;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private WalletFundedEventData() {}

    private WalletFundedEventData(Builder builder) {
        this.creditGrant = builder.creditGrant;
        this.customer = builder.customer;
        this.ledgerEntry = builder.ledgerEntry;
        this.source = builder.source;
        this.wallet = builder.wallet;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code WalletFundedEventData}.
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
        builder.ledgerEntry = ledgerEntry;
        builder.source = source;
        builder.wallet = wallet;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The grant credited, as <code>GET /customers/{id_or_external_id}/credit-grants/{id}</code>
     * reads it.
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
     * Why the credit came in: the grant's source, or what gave a draw back (<code>credit_note
     * </code>; <code>adjustment</code> for a voided invoice, or a usage settlement returning what
     * it drew).
     *
     * @return the value, never null
     */
    public GrantSource source() {
        return Utils.required(source, "source");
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
        WalletFundedEventData that = (WalletFundedEventData) o;
        return Objects.equals(creditGrant, that.creditGrant)
                && Objects.equals(customer, that.customer)
                && Objects.equals(ledgerEntry, that.ledgerEntry)
                && Objects.equals(source, that.source)
                && Objects.equals(wallet, that.wallet)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                creditGrant, customer, ledgerEntry, source, wallet, additionalProperties);
    }

    @Override
    public String toString() {
        return "WalletFundedEventData{"
                + "creditGrant="
                + creditGrant
                + ", customer="
                + customer
                + ", ledgerEntry="
                + ledgerEntry
                + ", source="
                + source
                + ", wallet="
                + wallet
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link WalletFundedEventData}. */
    public static final class Builder {
        private CustomerCreditGrant creditGrant;
        private CustomerRef customer;
        private LedgerEntry ledgerEntry;
        private GrantSource source;
        private Wallet wallet;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The grant credited, as <code>GET /customers/{id_or_external_id}/credit-grants/{id}</code>
         * reads it.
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
         * Why the credit came in: the grant's source, or what gave a draw back (<code>credit_note
         * </code>; <code>adjustment</code> for a voided invoice, or a usage settlement returning
         * what it drew).
         *
         * @param source the value
         * @return this builder
         */
        public Builder source(GrantSource source) {
            this.source = source;
            return this;
        }

        /**
         * Why the credit came in: the grant's source, or what gave a draw back (<code>credit_note
         * </code>; <code>adjustment</code> for a voided invoice, or a usage settlement returning
         * what it drew).
         *
         * @param source the value, known to this version of the SDK or not
         * @return this builder
         */
        public Builder source(String source) {
            return source(GrantSource.of(source));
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
         * The {@code WalletFundedEventData}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public WalletFundedEventData build() {
            Utils.checkRequired(creditGrant, "credit_grant");
            Utils.checkRequired(customer, "customer");
            Utils.checkRequired(ledgerEntry, "ledger_entry");
            Utils.checkRequired(source, "source");
            Utils.checkRequired(wallet, "wallet");
            return new WalletFundedEventData(this);
        }
    }

    /**
     * Parse {@code json} as {@code WalletFundedEventData}.
     *
     * @param json the JSON text
     * @return the value
     * @throws com.meteroid.exceptions.InvalidDataException if it is not valid JSON of this shape
     */
    public static WalletFundedEventData fromJson(String json) {
        return Utils.parse(json, WalletFundedEventData.class);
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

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
 * Credit bought was spent when its money came back (a reversed payment, a refund): part of it could
 * not be taken back. Amounts in minor units of the wallet.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class WalletCreditUnrecoveredEventData {
    @JsonProperty("cause")
    private String cause;

    @JsonProperty("credit_note")
    private CreditNoteRef creditNote;

    @JsonProperty("credit_taken_back")
    private Long creditTakenBack;

    @JsonProperty("credit_unrecovered")
    private Long creditUnrecovered;

    @JsonProperty("credit_unrecovered_total")
    private Long creditUnrecoveredTotal;

    @JsonProperty("customer")
    private CustomerRef customer;

    @JsonProperty("invoice")
    private InvoiceRef invoice;

    @JsonProperty("payment")
    private String payment;

    @JsonProperty("wallet")
    private Wallet wallet;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private WalletCreditUnrecoveredEventData() {}

    private WalletCreditUnrecoveredEventData(Builder builder) {
        this.cause = builder.cause;
        this.creditNote = builder.creditNote;
        this.creditTakenBack = builder.creditTakenBack;
        this.creditUnrecovered = builder.creditUnrecovered;
        this.creditUnrecoveredTotal = builder.creditUnrecoveredTotal;
        this.customer = builder.customer;
        this.invoice = builder.invoice;
        this.payment = builder.payment;
        this.wallet = builder.wallet;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code WalletCreditUnrecoveredEventData}.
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
        builder.cause = cause;
        builder.creditNote = creditNote;
        builder.creditTakenBack = creditTakenBack;
        builder.creditUnrecovered = creditUnrecovered;
        builder.creditUnrecoveredTotal = creditUnrecoveredTotal;
        builder.customer = customer;
        builder.invoice = invoice;
        builder.payment = payment;
        builder.wallet = wallet;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code cause} property.
     *
     * @return the value, never null
     */
    public String cause() {
        return Utils.required(cause, "cause");
    }

    /**
     * The {@code credit_note} property.
     *
     * @return the value, empty when unset
     */
    public Optional<CreditNoteRef> creditNote() {
        return Optional.ofNullable(creditNote);
    }

    /**
     * The {@code credit_taken_back} property.
     *
     * @return the value, never null
     */
    public Long creditTakenBack() {
        return Utils.required(creditTakenBack, "credit_taken_back");
    }

    /**
     * The {@code credit_unrecovered} property.
     *
     * @return the value, never null
     */
    public Long creditUnrecovered() {
        return Utils.required(creditUnrecovered, "credit_unrecovered");
    }

    /**
     * What stays unrecovered of this money, every notice of it counted.
     *
     * @return the value, never null
     */
    public Long creditUnrecoveredTotal() {
        return Utils.required(creditUnrecoveredTotal, "credit_unrecovered_total");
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
     * The {@code invoice} property.
     *
     * @return the value, empty when unset
     */
    public Optional<InvoiceRef> invoice() {
        return Optional.ofNullable(invoice);
    }

    /**
     * The {@code payment} property.
     *
     * @return the value, empty when unset
     */
    public Optional<String> payment() {
        return Optional.ofNullable(payment);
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
        WalletCreditUnrecoveredEventData that = (WalletCreditUnrecoveredEventData) o;
        return Objects.equals(cause, that.cause)
                && Objects.equals(creditNote, that.creditNote)
                && Objects.equals(creditTakenBack, that.creditTakenBack)
                && Objects.equals(creditUnrecovered, that.creditUnrecovered)
                && Objects.equals(creditUnrecoveredTotal, that.creditUnrecoveredTotal)
                && Objects.equals(customer, that.customer)
                && Objects.equals(invoice, that.invoice)
                && Objects.equals(payment, that.payment)
                && Objects.equals(wallet, that.wallet)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                cause,
                creditNote,
                creditTakenBack,
                creditUnrecovered,
                creditUnrecoveredTotal,
                customer,
                invoice,
                payment,
                wallet,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "WalletCreditUnrecoveredEventData{"
                + "cause="
                + cause
                + ", creditNote="
                + creditNote
                + ", creditTakenBack="
                + creditTakenBack
                + ", creditUnrecovered="
                + creditUnrecovered
                + ", creditUnrecoveredTotal="
                + creditUnrecoveredTotal
                + ", customer="
                + customer
                + ", invoice="
                + invoice
                + ", payment="
                + payment
                + ", wallet="
                + wallet
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link WalletCreditUnrecoveredEventData}. */
    public static final class Builder {
        private String cause;
        private CreditNoteRef creditNote;
        private Long creditTakenBack;
        private Long creditUnrecovered;
        private Long creditUnrecoveredTotal;
        private CustomerRef customer;
        private InvoiceRef invoice;
        private String payment;
        private Wallet wallet;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code cause} property.
         *
         * @param cause the value
         * @return this builder
         */
        public Builder cause(String cause) {
            this.cause = cause;
            return this;
        }

        /**
         * The {@code credit_note} property.
         *
         * @param creditNote the value
         * @return this builder
         */
        public Builder creditNote(CreditNoteRef creditNote) {
            this.creditNote = creditNote;
            return this;
        }

        /**
         * The {@code credit_taken_back} property.
         *
         * @param creditTakenBack the value
         * @return this builder
         */
        public Builder creditTakenBack(Long creditTakenBack) {
            this.creditTakenBack = creditTakenBack;
            return this;
        }

        /**
         * The {@code credit_unrecovered} property.
         *
         * @param creditUnrecovered the value
         * @return this builder
         */
        public Builder creditUnrecovered(Long creditUnrecovered) {
            this.creditUnrecovered = creditUnrecovered;
            return this;
        }

        /**
         * What stays unrecovered of this money, every notice of it counted.
         *
         * @param creditUnrecoveredTotal the value
         * @return this builder
         */
        public Builder creditUnrecoveredTotal(Long creditUnrecoveredTotal) {
            this.creditUnrecoveredTotal = creditUnrecoveredTotal;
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
         * The {@code invoice} property.
         *
         * @param invoice the value
         * @return this builder
         */
        public Builder invoice(InvoiceRef invoice) {
            this.invoice = invoice;
            return this;
        }

        /**
         * The {@code payment} property.
         *
         * @param payment the value
         * @return this builder
         */
        public Builder payment(String payment) {
            this.payment = payment;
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
         * The {@code WalletCreditUnrecoveredEventData}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public WalletCreditUnrecoveredEventData build() {
            Utils.checkRequired(cause, "cause");
            Utils.checkRequired(creditTakenBack, "credit_taken_back");
            Utils.checkRequired(creditUnrecovered, "credit_unrecovered");
            Utils.checkRequired(creditUnrecoveredTotal, "credit_unrecovered_total");
            Utils.checkRequired(customer, "customer");
            Utils.checkRequired(wallet, "wallet");
            return new WalletCreditUnrecoveredEventData(this);
        }
    }

    /**
     * Parse {@code json} as {@code WalletCreditUnrecoveredEventData}.
     *
     * @param json the JSON text
     * @return the value
     * @throws com.meteroid.exceptions.InvalidDataException if it is not valid JSON of this shape
     */
    public static WalletCreditUnrecoveredEventData fromJson(String json) {
        return Utils.parse(json, WalletCreditUnrecoveredEventData.class);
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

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

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;

/**
 * A change made.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class ChangeResult {
    @JsonProperty("awaiting_payment")
    private InvoiceRef awaitingPayment;

    @JsonProperty("checkout")
    private ChangeCheckout checkout;

    @JsonProperty("credit_notes")
    private List<CreditNoteRef> creditNotes;

    @JsonProperty("effective_date")
    private LocalDate effectiveDate;

    @JsonProperty("invoices")
    private List<InvoiceRef> invoices;

    @JsonProperty("scheduled_change")
    private String scheduledChange;

    @JsonProperty("status")
    private ChangeStatus status;

    @JsonProperty("subscription")
    private Subscription subscription;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private ChangeResult() {}

    private ChangeResult(Builder builder) {
        this.awaitingPayment = builder.awaitingPayment;
        this.checkout = builder.checkout;
        this.creditNotes = Utils.copyList(builder.creditNotes);
        this.effectiveDate = builder.effectiveDate;
        this.invoices = Utils.copyList(builder.invoices);
        this.scheduledChange = builder.scheduledChange;
        this.status = builder.status;
        this.subscription = builder.subscription;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code ChangeResult}.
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
        builder.awaitingPayment = awaitingPayment;
        builder.checkout = checkout;
        builder.creditNotes = Utils.mutableList(creditNotes);
        builder.effectiveDate = effectiveDate;
        builder.invoices = Utils.mutableList(invoices);
        builder.scheduledChange = scheduledChange;
        builder.status = status;
        builder.subscription = subscription;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The invoice whose payment applies a <code>pending_payment</code> change.
     *
     * @return the value, empty when unset
     */
    public Optional<InvoiceRef> awaitingPayment() {
        return Optional.ofNullable(awaitingPayment);
    }

    /**
     * The checkout selling a <code>checkout_required</code> change.
     *
     * @return the value, empty when unset
     */
    public Optional<ChangeCheckout> checkout() {
        return Optional.ofNullable(checkout);
    }

    /**
     * Credit notes the change issued.
     *
     * @return the value, never null
     */
    public List<CreditNoteRef> creditNotes() {
        return Utils.required(creditNotes, "credit_notes");
    }

    /**
     * The day it took or takes effect.
     *
     * @return the value, never null
     */
    public LocalDate effectiveDate() {
        return Utils.required(effectiveDate, "effective_date");
    }

    /**
     * Invoices the change issued.
     *
     * @return the value, never null
     */
    public List<InvoiceRef> invoices() {
        return Utils.required(invoices, "invoices");
    }

    /**
     * The scheduled change, revocable until its date.
     *
     * @return the value, empty when unset
     */
    public Optional<String> scheduledChange() {
        return Optional.ofNullable(scheduledChange);
    }

    /**
     * Where the change stands.
     *
     * @return the value, never null
     */
    public ChangeStatus status() {
        return Utils.required(status, "status");
    }

    /**
     * The subscription once changed; left out when it cannot be read back in v2 (data API v2 does
     * not express, read with API v1): the change is made all the same.
     *
     * @return the value, empty when unset
     */
    public Optional<Subscription> subscription() {
        return Optional.ofNullable(subscription);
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
        ChangeResult that = (ChangeResult) o;
        return Objects.equals(awaitingPayment, that.awaitingPayment)
                && Objects.equals(checkout, that.checkout)
                && Objects.equals(creditNotes, that.creditNotes)
                && Objects.equals(effectiveDate, that.effectiveDate)
                && Objects.equals(invoices, that.invoices)
                && Objects.equals(scheduledChange, that.scheduledChange)
                && Objects.equals(status, that.status)
                && Objects.equals(subscription, that.subscription)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                awaitingPayment,
                checkout,
                creditNotes,
                effectiveDate,
                invoices,
                scheduledChange,
                status,
                subscription,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "ChangeResult{"
                + "awaitingPayment="
                + awaitingPayment
                + ", checkout="
                + checkout
                + ", creditNotes="
                + creditNotes
                + ", effectiveDate="
                + effectiveDate
                + ", invoices="
                + invoices
                + ", scheduledChange="
                + scheduledChange
                + ", status="
                + status
                + ", subscription="
                + subscription
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link ChangeResult}. */
    public static final class Builder {
        private InvoiceRef awaitingPayment;
        private ChangeCheckout checkout;
        private List<CreditNoteRef> creditNotes;
        private LocalDate effectiveDate;
        private List<InvoiceRef> invoices;
        private String scheduledChange;
        private ChangeStatus status;
        private Subscription subscription;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The invoice whose payment applies a <code>pending_payment</code> change.
         *
         * @param awaitingPayment the value
         * @return this builder
         */
        public Builder awaitingPayment(InvoiceRef awaitingPayment) {
            this.awaitingPayment = awaitingPayment;
            return this;
        }

        /**
         * The checkout selling a <code>checkout_required</code> change.
         *
         * @param checkout the value
         * @return this builder
         */
        public Builder checkout(ChangeCheckout checkout) {
            this.checkout = checkout;
            return this;
        }

        /**
         * Credit notes the change issued.
         *
         * @param creditNotes the value
         * @return this builder
         */
        public Builder creditNotes(List<CreditNoteRef> creditNotes) {
            this.creditNotes = Utils.mutableList(creditNotes);
            return this;
        }

        /**
         * Adds an item to {@code credit_notes}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addCreditNotesItem(CreditNoteRef item) {
            if (this.creditNotes == null) {
                this.creditNotes = new ArrayList<>();
            }
            this.creditNotes.add(item);
            return this;
        }

        /**
         * The day it took or takes effect.
         *
         * @param effectiveDate the value
         * @return this builder
         */
        public Builder effectiveDate(LocalDate effectiveDate) {
            this.effectiveDate = effectiveDate;
            return this;
        }

        /**
         * Invoices the change issued.
         *
         * @param invoices the value
         * @return this builder
         */
        public Builder invoices(List<InvoiceRef> invoices) {
            this.invoices = Utils.mutableList(invoices);
            return this;
        }

        /**
         * Adds an item to {@code invoices}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addInvoicesItem(InvoiceRef item) {
            if (this.invoices == null) {
                this.invoices = new ArrayList<>();
            }
            this.invoices.add(item);
            return this;
        }

        /**
         * The scheduled change, revocable until its date.
         *
         * @param scheduledChange the value
         * @return this builder
         */
        public Builder scheduledChange(String scheduledChange) {
            this.scheduledChange = scheduledChange;
            return this;
        }

        /**
         * Where the change stands.
         *
         * @param status the value
         * @return this builder
         */
        public Builder status(ChangeStatus status) {
            this.status = status;
            return this;
        }

        /**
         * Where the change stands.
         *
         * @param status the value, known to this version of the SDK or not
         * @return this builder
         */
        public Builder status(String status) {
            return status(ChangeStatus.of(status));
        }

        /**
         * The subscription once changed; left out when it cannot be read back in v2 (data API v2
         * does not express, read with API v1): the change is made all the same.
         *
         * @param subscription the value
         * @return this builder
         */
        public Builder subscription(Subscription subscription) {
            this.subscription = subscription;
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
         * The {@code ChangeResult}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public ChangeResult build() {
            Utils.checkRequired(creditNotes, "credit_notes");
            Utils.checkRequired(effectiveDate, "effective_date");
            Utils.checkRequired(invoices, "invoices");
            Utils.checkRequired(status, "status");
            return new ChangeResult(this);
        }
    }

    /**
     * Parse {@code json} as {@code ChangeResult}.
     *
     * @param json the JSON text
     * @return the value
     * @throws com.meteroid.exceptions.InvalidDataException if it is not valid JSON of this shape
     */
    public static ChangeResult fromJson(String json) {
        return Utils.parse(json, ChangeResult.class);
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

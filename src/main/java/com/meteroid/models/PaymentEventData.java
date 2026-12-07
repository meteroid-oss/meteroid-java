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
 * A payment's outcome (refunded, reversed, reinstated, failed): the payment as its invoice lists
 * it, and the invoice when it pays one.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class PaymentEventData {
    @JsonProperty("invoice")
    private InvoiceRef invoice;

    @JsonProperty("payment")
    private InvoicePayment payment;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private PaymentEventData() {}

    private PaymentEventData(Builder builder) {
        this.invoice = builder.invoice;
        this.payment = builder.payment;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code PaymentEventData}.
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
        builder.invoice = invoice;
        builder.payment = payment;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * Absent for a payment of no invoice (a top-up, a checkout).
     *
     * @return the value, empty when unset
     */
    public Optional<InvoiceRef> invoice() {
        return Optional.ofNullable(invoice);
    }

    /**
     * The {@code payment} property.
     *
     * @return the value, never null
     */
    public InvoicePayment payment() {
        return Utils.required(payment, "payment");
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
        PaymentEventData that = (PaymentEventData) o;
        return Objects.equals(invoice, that.invoice)
                && Objects.equals(payment, that.payment)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(invoice, payment, additionalProperties);
    }

    @Override
    public String toString() {
        return "PaymentEventData{"
                + "invoice="
                + invoice
                + ", payment="
                + payment
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link PaymentEventData}. */
    public static final class Builder {
        private InvoiceRef invoice;
        private InvoicePayment payment;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * Absent for a payment of no invoice (a top-up, a checkout).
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
        public Builder payment(InvoicePayment payment) {
            this.payment = payment;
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
         * The {@code PaymentEventData}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public PaymentEventData build() {
            Utils.checkRequired(payment, "payment");
            return new PaymentEventData(this);
        }
    }

    /**
     * Parse {@code json} as {@code PaymentEventData}.
     *
     * @param json the JSON text
     * @return the value
     * @throws com.meteroid.exceptions.InvalidDataException if it is not valid JSON of this shape
     */
    public static PaymentEventData fromJson(String json) {
        return Utils.parse(json, PaymentEventData.class);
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

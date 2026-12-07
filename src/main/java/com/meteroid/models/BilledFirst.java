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
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;

/**
 * A pending invoice billed before this one that draws on the same customer-wide credit.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class BilledFirst {
    @JsonProperty("invoice")
    private InvoiceRef invoice;

    @JsonProperty("invoice_date")
    private LocalDate invoiceDate;

    @JsonProperty("subscription")
    private SubscriptionRef subscription;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private BilledFirst() {}

    private BilledFirst(Builder builder) {
        this.invoice = builder.invoice;
        this.invoiceDate = builder.invoiceDate;
        this.subscription = builder.subscription;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code BilledFirst}.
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
        builder.invoiceDate = invoiceDate;
        builder.subscription = subscription;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The invoice, once drafted.
     *
     * @return the value, empty when unset
     */
    public Optional<InvoiceRef> invoice() {
        return Optional.ofNullable(invoice);
    }

    /**
     * The {@code invoice_date} property.
     *
     * @return the value, never null
     */
    public LocalDate invoiceDate() {
        return Utils.required(invoiceDate, "invoice_date");
    }

    /**
     * The subscription it bills.
     *
     * @return the value, empty when unset
     */
    public Optional<SubscriptionRef> subscription() {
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
        BilledFirst that = (BilledFirst) o;
        return Objects.equals(invoice, that.invoice)
                && Objects.equals(invoiceDate, that.invoiceDate)
                && Objects.equals(subscription, that.subscription)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(invoice, invoiceDate, subscription, additionalProperties);
    }

    @Override
    public String toString() {
        return "BilledFirst{"
                + "invoice="
                + invoice
                + ", invoiceDate="
                + invoiceDate
                + ", subscription="
                + subscription
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link BilledFirst}. */
    public static final class Builder {
        private InvoiceRef invoice;
        private LocalDate invoiceDate;
        private SubscriptionRef subscription;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The invoice, once drafted.
         *
         * @param invoice the value
         * @return this builder
         */
        public Builder invoice(InvoiceRef invoice) {
            this.invoice = invoice;
            return this;
        }

        /**
         * The {@code invoice_date} property.
         *
         * @param invoiceDate the value
         * @return this builder
         */
        public Builder invoiceDate(LocalDate invoiceDate) {
            this.invoiceDate = invoiceDate;
            return this;
        }

        /**
         * The subscription it bills.
         *
         * @param subscription the value
         * @return this builder
         */
        public Builder subscription(SubscriptionRef subscription) {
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
         * The {@code BilledFirst}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public BilledFirst build() {
            Utils.checkRequired(invoiceDate, "invoice_date");
            return new BilledFirst(this);
        }
    }

    /**
     * Parse {@code json} as {@code BilledFirst}.
     *
     * @param json the JSON text
     * @return the value
     * @throws com.meteroid.exceptions.InvalidDataException if it is not valid JSON of this shape
     */
    public static BilledFirst fromJson(String json) {
        return Utils.parse(json, BilledFirst.class);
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

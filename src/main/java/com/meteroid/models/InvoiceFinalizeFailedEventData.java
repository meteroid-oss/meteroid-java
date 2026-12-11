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
 * A draft could not be issued automatically (<code>invoice.finalize_failed</code>), sent once as it
 * starts failing: it is retried, and issued once what failed it is fixed.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class InvoiceFinalizeFailedEventData {
    @JsonProperty("customer")
    private CustomerRef customer;

    @JsonProperty("error")
    private String error;

    @JsonProperty("failed_at")
    private OffsetDateTime failedAt;

    @JsonProperty("invoice")
    private InvoiceRef invoice;

    @JsonProperty("reason")
    private InvoiceFinalizeFailureReason reason;

    @JsonProperty("subscription")
    private SubscriptionRef subscription;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private InvoiceFinalizeFailedEventData() {}

    private InvoiceFinalizeFailedEventData(Builder builder) {
        this.customer = builder.customer;
        this.error = builder.error;
        this.failedAt = builder.failedAt;
        this.invoice = builder.invoice;
        this.reason = builder.reason;
        this.subscription = builder.subscription;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code InvoiceFinalizeFailedEventData}.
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
        builder.customer = customer;
        builder.error = error;
        builder.failedAt = failedAt;
        builder.invoice = invoice;
        builder.reason = reason;
        builder.subscription = subscription;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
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
     * What to fix, fit to show a user.
     *
     * @return the value, never null
     */
    public String error() {
        return Utils.required(error, "error");
    }

    /**
     * The {@code failed_at} property.
     *
     * @return the value, never null
     */
    public OffsetDateTime failedAt() {
        return Utils.required(failedAt, "failed_at");
    }

    /**
     * The {@code invoice} property.
     *
     * @return the value, never null
     */
    public InvoiceRef invoice() {
        return Utils.required(invoice, "invoice");
    }

    /**
     * The {@code reason} property.
     *
     * @return the value, never null
     */
    public InvoiceFinalizeFailureReason reason() {
        return Utils.required(reason, "reason");
    }

    /**
     * The {@code subscription} property.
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
        InvoiceFinalizeFailedEventData that = (InvoiceFinalizeFailedEventData) o;
        return Objects.equals(customer, that.customer)
                && Objects.equals(error, that.error)
                && Objects.equals(failedAt, that.failedAt)
                && Objects.equals(invoice, that.invoice)
                && Objects.equals(reason, that.reason)
                && Objects.equals(subscription, that.subscription)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                customer, error, failedAt, invoice, reason, subscription, additionalProperties);
    }

    @Override
    public String toString() {
        return "InvoiceFinalizeFailedEventData{"
                + "customer="
                + customer
                + ", error="
                + error
                + ", failedAt="
                + failedAt
                + ", invoice="
                + invoice
                + ", reason="
                + reason
                + ", subscription="
                + subscription
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link InvoiceFinalizeFailedEventData}. */
    public static final class Builder {
        private CustomerRef customer;
        private String error;
        private OffsetDateTime failedAt;
        private InvoiceRef invoice;
        private InvoiceFinalizeFailureReason reason;
        private SubscriptionRef subscription;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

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
         * What to fix, fit to show a user.
         *
         * @param error the value
         * @return this builder
         */
        public Builder error(String error) {
            this.error = error;
            return this;
        }

        /**
         * The {@code failed_at} property.
         *
         * @param failedAt the value
         * @return this builder
         */
        public Builder failedAt(OffsetDateTime failedAt) {
            this.failedAt = failedAt;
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
         * The {@code reason} property.
         *
         * @param reason the value
         * @return this builder
         */
        public Builder reason(InvoiceFinalizeFailureReason reason) {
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
            return reason(InvoiceFinalizeFailureReason.of(reason));
        }

        /**
         * The {@code subscription} property.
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
         * The {@code InvoiceFinalizeFailedEventData}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public InvoiceFinalizeFailedEventData build() {
            Utils.checkRequired(customer, "customer");
            Utils.checkRequired(error, "error");
            Utils.checkRequired(failedAt, "failed_at");
            Utils.checkRequired(invoice, "invoice");
            Utils.checkRequired(reason, "reason");
            return new InvoiceFinalizeFailedEventData(this);
        }
    }

    /**
     * Parse {@code json} as {@code InvoiceFinalizeFailedEventData}.
     *
     * @param json the JSON text
     * @return the value
     * @throws com.meteroid.exceptions.InvalidDataException if it is not valid JSON of this shape
     */
    public static InvoiceFinalizeFailedEventData fromJson(String json) {
        return Utils.parse(json, InvoiceFinalizeFailedEventData.class);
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

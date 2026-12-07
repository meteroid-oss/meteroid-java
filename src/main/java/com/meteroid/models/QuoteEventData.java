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
 * A quote's event: what it observed beside the quote as it reads when the event is processed. A
 * quote gone by then is named by its id and customer alone.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class QuoteEventData {
    @JsonProperty("custom_properties")
    private Map<String, Object> customProperties;

    @JsonProperty("customer")
    private CustomerRef customer;

    @JsonProperty("hubspot_deal_id")
    private String hubspotDealId;

    @JsonProperty("number")
    private String number;

    @JsonProperty("quote")
    private String quote;

    @JsonProperty("reason")
    private String reason;

    @JsonProperty("status")
    private QuoteStatus status;

    @JsonProperty("subscription")
    private SubscriptionRef subscription;

    @JsonProperty("totals")
    private QuoteTotals totals;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private QuoteEventData() {}

    private QuoteEventData(Builder builder) {
        this.customProperties = Utils.copyMap(builder.customProperties);
        this.customer = builder.customer;
        this.hubspotDealId = builder.hubspotDealId;
        this.number = builder.number;
        this.quote = builder.quote;
        this.reason = builder.reason;
        this.status = builder.status;
        this.subscription = builder.subscription;
        this.totals = builder.totals;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code QuoteEventData}.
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
        builder.customProperties = Utils.mutableMap(customProperties);
        builder.customer = customer;
        builder.hubspotDealId = hubspotDealId;
        builder.number = number;
        builder.quote = quote;
        builder.reason = reason;
        builder.status = status;
        builder.subscription = subscription;
        builder.totals = totals;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * Values of the tenant's quote properties, by key.
     *
     * @return the value, empty when unset
     */
    public Optional<Map<String, Object>> customProperties() {
        return Optional.ofNullable(customProperties);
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
     * The {@code hubspot_deal_id} property.
     *
     * @return the value, empty when unset
     */
    public Optional<String> hubspotDealId() {
        return Optional.ofNullable(hubspotDealId);
    }

    /**
     * The {@code number} property.
     *
     * @return the value, empty when unset
     */
    public Optional<String> number() {
        return Optional.ofNullable(number);
    }

    /**
     * The quote's id.
     *
     * @return the value, never null
     */
    public String quote() {
        return Utils.required(quote, "quote");
    }

    /**
     * The decline's or the cancellation's reason, or why the conversion failed.
     *
     * @return the value, empty when unset
     */
    public Optional<String> reason() {
        return Optional.ofNullable(reason);
    }

    /**
     * The {@code status} property.
     *
     * @return the value, empty when unset
     */
    public Optional<QuoteStatus> status() {
        return Optional.ofNullable(status);
    }

    /**
     * The subscription it created (<code>quote.converted</code>), or converted to.
     *
     * @return the value, empty when unset
     */
    public Optional<SubscriptionRef> subscription() {
        return Optional.ofNullable(subscription);
    }

    /**
     * The {@code totals} property.
     *
     * @return the value, empty when unset
     */
    public Optional<QuoteTotals> totals() {
        return Optional.ofNullable(totals);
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
        QuoteEventData that = (QuoteEventData) o;
        return Objects.equals(customProperties, that.customProperties)
                && Objects.equals(customer, that.customer)
                && Objects.equals(hubspotDealId, that.hubspotDealId)
                && Objects.equals(number, that.number)
                && Objects.equals(quote, that.quote)
                && Objects.equals(reason, that.reason)
                && Objects.equals(status, that.status)
                && Objects.equals(subscription, that.subscription)
                && Objects.equals(totals, that.totals)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                customProperties,
                customer,
                hubspotDealId,
                number,
                quote,
                reason,
                status,
                subscription,
                totals,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "QuoteEventData{"
                + "customProperties="
                + customProperties
                + ", customer="
                + customer
                + ", hubspotDealId="
                + hubspotDealId
                + ", number="
                + number
                + ", quote="
                + quote
                + ", reason="
                + reason
                + ", status="
                + status
                + ", subscription="
                + subscription
                + ", totals="
                + totals
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link QuoteEventData}. */
    public static final class Builder {
        private Map<String, Object> customProperties;
        private CustomerRef customer;
        private String hubspotDealId;
        private String number;
        private String quote;
        private String reason;
        private QuoteStatus status;
        private SubscriptionRef subscription;
        private QuoteTotals totals;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * Values of the tenant's quote properties, by key.
         *
         * @param customProperties the value
         * @return this builder
         */
        public Builder customProperties(Map<String, Object> customProperties) {
            this.customProperties = Utils.mutableMap(customProperties);
            return this;
        }

        /**
         * Puts an entry in {@code custom_properties}.
         *
         * @param key the key
         * @param item the item
         * @return this builder
         */
        public Builder putCustomPropertiesItem(String key, Object item) {
            if (this.customProperties == null) {
                this.customProperties = new LinkedHashMap<>();
            }
            this.customProperties.put(key, item);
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
         * The {@code hubspot_deal_id} property.
         *
         * @param hubspotDealId the value
         * @return this builder
         */
        public Builder hubspotDealId(String hubspotDealId) {
            this.hubspotDealId = hubspotDealId;
            return this;
        }

        /**
         * The {@code number} property.
         *
         * @param number the value
         * @return this builder
         */
        public Builder number(String number) {
            this.number = number;
            return this;
        }

        /**
         * The quote's id.
         *
         * @param quote the value
         * @return this builder
         */
        public Builder quote(String quote) {
            this.quote = quote;
            return this;
        }

        /**
         * The decline's or the cancellation's reason, or why the conversion failed.
         *
         * @param reason the value
         * @return this builder
         */
        public Builder reason(String reason) {
            this.reason = reason;
            return this;
        }

        /**
         * The {@code status} property.
         *
         * @param status the value
         * @return this builder
         */
        public Builder status(QuoteStatus status) {
            this.status = status;
            return this;
        }

        /**
         * The {@code status} property.
         *
         * @param status the value, known to this version of the SDK or not
         * @return this builder
         */
        public Builder status(String status) {
            return status(QuoteStatus.of(status));
        }

        /**
         * The subscription it created (<code>quote.converted</code>), or converted to.
         *
         * @param subscription the value
         * @return this builder
         */
        public Builder subscription(SubscriptionRef subscription) {
            this.subscription = subscription;
            return this;
        }

        /**
         * The {@code totals} property.
         *
         * @param totals the value
         * @return this builder
         */
        public Builder totals(QuoteTotals totals) {
            this.totals = totals;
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
         * The {@code QuoteEventData}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public QuoteEventData build() {
            Utils.checkRequired(customer, "customer");
            Utils.checkRequired(quote, "quote");
            return new QuoteEventData(this);
        }
    }

    /**
     * Parse {@code json} as {@code QuoteEventData}.
     *
     * @param json the JSON text
     * @return the value
     * @throws com.meteroid.exceptions.InvalidDataException if it is not valid JSON of this shape
     */
    public static QuoteEventData fromJson(String json) {
        return Utils.parse(json, QuoteEventData.class);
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

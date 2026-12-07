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
 * A rollout's price change on a subscription: written on it to apply on its date (<code>
 * subscription.price_change.scheduled</code>), in force (<code>.applied</code>), or withdrawn
 * before it (<code>.withdrawn</code>; a ramp withdrawn after its first step stays at that step's
 * prices).
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class PriceChangeEventData {
    @JsonProperty("customer")
    private CustomerRef customer;

    @JsonProperty("occurred_at")
    private OffsetDateTime occurredAt;

    @JsonProperty("price_change")
    private PriceChange priceChange;

    @JsonProperty("subscription")
    private Subscription subscription;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private PriceChangeEventData() {}

    private PriceChangeEventData(Builder builder) {
        this.customer = builder.customer;
        this.occurredAt = builder.occurredAt;
        this.priceChange = builder.priceChange;
        this.subscription = builder.subscription;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code PriceChangeEventData}.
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
        builder.occurredAt = occurredAt;
        builder.priceChange = priceChange;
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
     * The {@code occurred_at} property.
     *
     * @return the value, never null
     */
    public OffsetDateTime occurredAt() {
        return Utils.required(occurredAt, "occurred_at");
    }

    /**
     * The {@code price_change} property.
     *
     * @return the value, never null
     */
    public PriceChange priceChange() {
        return Utils.required(priceChange, "price_change");
    }

    /**
     * The subscription, as <code>GET /subscriptions/{id}</code> reads it.
     *
     * @return the value, never null
     */
    public Subscription subscription() {
        return Utils.required(subscription, "subscription");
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
        PriceChangeEventData that = (PriceChangeEventData) o;
        return Objects.equals(customer, that.customer)
                && Objects.equals(occurredAt, that.occurredAt)
                && Objects.equals(priceChange, that.priceChange)
                && Objects.equals(subscription, that.subscription)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(customer, occurredAt, priceChange, subscription, additionalProperties);
    }

    @Override
    public String toString() {
        return "PriceChangeEventData{"
                + "customer="
                + customer
                + ", occurredAt="
                + occurredAt
                + ", priceChange="
                + priceChange
                + ", subscription="
                + subscription
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link PriceChangeEventData}. */
    public static final class Builder {
        private CustomerRef customer;
        private OffsetDateTime occurredAt;
        private PriceChange priceChange;
        private Subscription subscription;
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
         * The {@code occurred_at} property.
         *
         * @param occurredAt the value
         * @return this builder
         */
        public Builder occurredAt(OffsetDateTime occurredAt) {
            this.occurredAt = occurredAt;
            return this;
        }

        /**
         * The {@code price_change} property.
         *
         * @param priceChange the value
         * @return this builder
         */
        public Builder priceChange(PriceChange priceChange) {
            this.priceChange = priceChange;
            return this;
        }

        /**
         * The subscription, as <code>GET /subscriptions/{id}</code> reads it.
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
         * The {@code PriceChangeEventData}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public PriceChangeEventData build() {
            Utils.checkRequired(customer, "customer");
            Utils.checkRequired(occurredAt, "occurred_at");
            Utils.checkRequired(priceChange, "price_change");
            Utils.checkRequired(subscription, "subscription");
            return new PriceChangeEventData(this);
        }
    }

    /**
     * Parse {@code json} as {@code PriceChangeEventData}.
     *
     * @param json the JSON text
     * @return the value
     * @throws com.meteroid.exceptions.InvalidDataException if it is not valid JSON of this shape
     */
    public static PriceChangeEventData fromJson(String json) {
        return Utils.parse(json, PriceChangeEventData.class);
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

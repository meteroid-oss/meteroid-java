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
 * A grant of an offer applied to a subscription ended: its window over, its subscription ended or
 * never started, or ended early on request.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class OfferGrantEndedEventData {
    @JsonProperty("customer")
    private CustomerRef customer;

    @JsonProperty("ended_at")
    private OffsetDateTime endedAt;

    @JsonProperty("grant")
    private SubscriptionGrant grant;

    @JsonProperty("offer")
    private OfferRef offer;

    @JsonProperty("reason")
    private OfferGrantEndReason reason;

    @JsonProperty("subscription")
    private Subscription subscription;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private OfferGrantEndedEventData() {}

    private OfferGrantEndedEventData(Builder builder) {
        this.customer = builder.customer;
        this.endedAt = builder.endedAt;
        this.grant = builder.grant;
        this.offer = builder.offer;
        this.reason = builder.reason;
        this.subscription = builder.subscription;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code OfferGrantEndedEventData}.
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
        builder.endedAt = endedAt;
        builder.grant = grant;
        builder.offer = offer;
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
     * When it ended.
     *
     * @return the value, never null
     */
    public OffsetDateTime endedAt() {
        return Utils.required(endedAt, "ended_at");
    }

    /**
     * The grant, as the subscription's <code>grants</code> read it.
     *
     * @return the value, never null
     */
    public SubscriptionGrant grant() {
        return Utils.required(grant, "grant");
    }

    /**
     * The offer that gave it.
     *
     * @return the value, never null
     */
    public OfferRef offer() {
        return Utils.required(offer, "offer");
    }

    /**
     * The {@code reason} property.
     *
     * @return the value, never null
     */
    public OfferGrantEndReason reason() {
        return Utils.required(reason, "reason");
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
        OfferGrantEndedEventData that = (OfferGrantEndedEventData) o;
        return Objects.equals(customer, that.customer)
                && Objects.equals(endedAt, that.endedAt)
                && Objects.equals(grant, that.grant)
                && Objects.equals(offer, that.offer)
                && Objects.equals(reason, that.reason)
                && Objects.equals(subscription, that.subscription)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                customer, endedAt, grant, offer, reason, subscription, additionalProperties);
    }

    @Override
    public String toString() {
        return "OfferGrantEndedEventData{"
                + "customer="
                + customer
                + ", endedAt="
                + endedAt
                + ", grant="
                + grant
                + ", offer="
                + offer
                + ", reason="
                + reason
                + ", subscription="
                + subscription
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link OfferGrantEndedEventData}. */
    public static final class Builder {
        private CustomerRef customer;
        private OffsetDateTime endedAt;
        private SubscriptionGrant grant;
        private OfferRef offer;
        private OfferGrantEndReason reason;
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
         * When it ended.
         *
         * @param endedAt the value
         * @return this builder
         */
        public Builder endedAt(OffsetDateTime endedAt) {
            this.endedAt = endedAt;
            return this;
        }

        /**
         * The grant, as the subscription's <code>grants</code> read it.
         *
         * @param grant the value
         * @return this builder
         */
        public Builder grant(SubscriptionGrant grant) {
            this.grant = grant;
            return this;
        }

        /**
         * The offer that gave it.
         *
         * @param offer the value
         * @return this builder
         */
        public Builder offer(OfferRef offer) {
            this.offer = offer;
            return this;
        }

        /**
         * The {@code reason} property.
         *
         * @param reason the value
         * @return this builder
         */
        public Builder reason(OfferGrantEndReason reason) {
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
            return reason(OfferGrantEndReason.of(reason));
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
         * The {@code OfferGrantEndedEventData}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public OfferGrantEndedEventData build() {
            Utils.checkRequired(customer, "customer");
            Utils.checkRequired(endedAt, "ended_at");
            Utils.checkRequired(grant, "grant");
            Utils.checkRequired(offer, "offer");
            Utils.checkRequired(reason, "reason");
            Utils.checkRequired(subscription, "subscription");
            return new OfferGrantEndedEventData(this);
        }
    }

    /**
     * Parse {@code json} as {@code OfferGrantEndedEventData}.
     *
     * @param json the JSON text
     * @return the value
     * @throws com.meteroid.exceptions.InvalidDataException if it is not valid JSON of this shape
     */
    public static OfferGrantEndedEventData fromJson(String json) {
        return Utils.parse(json, OfferGrantEndedEventData.class);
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
